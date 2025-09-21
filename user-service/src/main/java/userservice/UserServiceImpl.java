package userservice;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.UserDTO;
import api.proxies.BankAccountServiceProxy;
import api.proxies.CryptoWalletProxy;
import api.services.UserService;
import jakarta.annotation.PostConstruct;
import util.exceptions.AlreadyExists;
import util.exceptions.DataNotFoundException;

@RestController
public class UserServiceImpl implements UserService {
	
	private static final Logger logger = LogManager.getLogger(UserServiceImpl.class);

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BankAccountServiceProxy bankAccountProxy;
	
	@Autowired
	private CryptoWalletProxy cryptoWalletProxy;

	@Override
	public ResponseEntity<?> createUser(UserDTO userDTO) {
		Optional<User> userOptional = userRepository.findByEmailAddress(userDTO.getEmailAddress());
		if (!userOptional.isPresent()) {
			// As the system can only contain one OWNER user.
			if ("OWNER".equals(userDTO.getRole())) {
				return ResponseEntity.status(HttpStatus.CONFLICT)
						.body("The system can not create any other OWNER user!");
			}
			User user = userRepository.save(convertDTOToModel(userDTO));
			
			if ("USER".equals(user.getRole())) {
				logger.info("createUser() -> Creating bank account for user:{}", user.getEmailAddress());
				bankAccountProxy.createBankAccount(user.getEmailAddress());
				logger.info("createUser() -> Creating crypto wallet for user:{}", user.getEmailAddress());
				cryptoWalletProxy.createWallet(user.getEmailAddress());
			}
			return ResponseEntity.status(HttpStatus.CREATED).body(converModelToDTO(user));
		} else {
			throw new AlreadyExists("User with provided email already exists!", "Please try with another email");
		}
	}

	@Override
	public ResponseEntity<?> updateUser(UserDTO userDTO) {
		Optional<User> userOptional = userRepository.findByEmailAddress(userDTO.getEmailAddress());
		if (userOptional.isPresent()) {
			User existingUser = userOptional.get();
			existingUser.setEmailAddress(userDTO.getEmailAddress());
			existingUser.setPassword(userDTO.getPassword());
			existingUser.setRole(userDTO.getRole());

			User updateUser = userRepository.save(existingUser);

			return ResponseEntity.status(HttpStatus.OK).body(updateUser);
		} else {
			throw new DataNotFoundException("User with provided email not found");
		}
	}

	@Override
	public ResponseEntity<?> deleteUser(String email) {
		logger.info("deleteUser() -> Request received to delete user:{}", email);
		Optional<User> userOptional = userRepository.findByEmailAddress(email);
		if (userOptional.isPresent()) {
			logger.info("deleteUser() -> Deleting user bank account details...");
			bankAccountProxy.deleteBankAccount(email);
			logger.info("deleteUser() -> Deleting user crypto wallet details...");
			cryptoWalletProxy.deletWallet(email);
			logger.info("deleteUser() -> Deleting user from DB.");
			userRepository.deleteById(userOptional.get().getId());
			return ResponseEntity.status(HttpStatus.OK).body("User deleted succesfully!");
		} else {
			throw new DataNotFoundException("User with provided email not found");
		}
	}

	public User convertDTOToModel(UserDTO userDTO) {
		return new User(userDTO.getEmailAddress(), userDTO.getPassword(), userDTO.getRole());
	}
	
	public UserDTO converModelToDTO(User user) {
		return new UserDTO(user.getEmailAddress(), user.getPassword(), user.getRole());
	}

	@Override
	public ResponseEntity<?> userDetails(String email) {
		Optional<User> userOptional = userRepository.findByEmailAddress(email);
		if (userOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(converModelToDTO(userOptional.get()));
		} else {
			throw new DataNotFoundException("User with provided email not found");
		}
	}

	@PostConstruct
	public void populateSuUserInDb() {
		User user = new User();
		user.setEmailAddress("su@gmail.com");
		user.setPassword("su1234");
		user.setRole("OWNER");

		userRepository.save(user);
	}

}
