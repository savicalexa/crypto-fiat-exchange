package bankservice;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.BankAccountDTO;
import api.services.BankAccountService;
import util.exceptions.AlreadyExists;
import util.exceptions.DataNotFoundException;

@RestController
public class BankAccountServiceImpl implements BankAccountService {
	
	@Autowired
	private BankAccountRepository bankAccountRepository;
	

	@Override
	public ResponseEntity<?> accountDetails(String emailAddress) {
		Optional<BankAccountDetails> bankAccountOptional = bankAccountRepository.findByEmailAddress(emailAddress);
		if (bankAccountOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(bankAccountOptional.get());
		} else {
			throw new DataNotFoundException("Bank account not found against provided email");
		}
	}

	@Override
	public ResponseEntity<?> createAccount(String emailAddress) {
		Optional<BankAccountDetails> accountOptional = bankAccountRepository.findByEmailAddress(emailAddress);
		if (!accountOptional.isPresent()) {
			BankAccountDetails bankAccountDetails = new BankAccountDetails();
			bankAccountDetails.setEmailAddress(emailAddress);

			BankAccountDetails createdBank = bankAccountRepository.save(bankAccountDetails);

			return ResponseEntity.status(HttpStatus.OK).body(createdBank);
		} else {
			throw new AlreadyExists("Bank account already exists agains provided email", "Please try with another email");
		}
	}

	@Override
	public ResponseEntity<?> updateAccount(String emailAddress, String currency, double amountToAdd) {
		Optional<BankAccountDetails> bankAccountOptional = bankAccountRepository.findByEmailAddress(emailAddress);
		if (bankAccountOptional.isPresent()) {
			if ("EUR".equals(currency)) {
				double currentEurAmount = bankAccountOptional.get().getEurAmount();
				bankAccountOptional.get().setEurAmount(currentEurAmount + amountToAdd);
			}else if ("USD".equals(currency)) {
				double currentUsdAmount = bankAccountOptional.get().getUsdAmount();
				bankAccountOptional.get().setUsdAmount(currentUsdAmount + amountToAdd);
			}else if ("GBP".equals(currency)) {
				double currentGbpAmount = bankAccountOptional.get().getGbpAmount();
				bankAccountOptional.get().setGbpAmount(currentGbpAmount + amountToAdd);
			}else if ("CHF".equals(currency)) {
				double currentChfAmount = bankAccountOptional.get().getChfAmount();
				bankAccountOptional.get().setChfAmount(currentChfAmount + amountToAdd);
			}else if ("RSD".equals(currency)) {
				double currentRsdAmount = bankAccountOptional.get().getRsdAmount();
				bankAccountOptional.get().setRsdAmount(currentRsdAmount + amountToAdd);
			}
			bankAccountRepository.save(bankAccountOptional.get());
			return ResponseEntity.status(HttpStatus.OK).body(bankAccountOptional.get());
		}else {
			throw new DataNotFoundException("Bank account not found against provided email");
		}
	}

	@Override
	public ResponseEntity<?> deleteAccount(String emailAddress) {
		Optional<BankAccountDetails> bankAccountOptional = bankAccountRepository.findByEmailAddress(emailAddress);
		if (bankAccountOptional.isPresent()) {
			bankAccountRepository.deleteById(bankAccountOptional.get().getId());
			
			return ResponseEntity.status(HttpStatus.OK).body("Bank account deleted successfully!");
		}else {
			throw new DataNotFoundException("Bank account not found against provided email");
		}
	}

}
