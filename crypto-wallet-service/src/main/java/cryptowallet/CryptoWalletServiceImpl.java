package cryptowallet;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.UpdateWalletDTO;
import api.dtos.WalletDetailsDTO;
import api.services.CryptoWalletService;
import api.utility.IConstants;

@RestController
public class CryptoWalletServiceImpl implements CryptoWalletService {

	@Autowired
	private CryptoWalletRespository cryptoWalletRespository;

	@Override
	public ResponseEntity<?> walletDetails(String emailAddress) {
		Optional<CryptoWallet> cryptoWalletOptional = cryptoWalletRespository.findByEmail(emailAddress);
		if (cryptoWalletOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(convertModelToDTO(cryptoWalletOptional.get()));
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Wallet not found with provided email");
		}
	}

	@Override
	public ResponseEntity<?> createWallet(String emailAddress) {
		Optional<CryptoWallet> cryptoWalletOptional = cryptoWalletRespository.findByEmail(emailAddress);
		if (!cryptoWalletOptional.isPresent()) {
			CryptoWallet cryptoWallet = new CryptoWallet();
			cryptoWallet.setEmail(emailAddress);
			cryptoWalletRespository.save(cryptoWallet);

			return ResponseEntity.status(HttpStatus.OK).body(cryptoWallet);
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Wallet with provided email already exists!");
		}
	}

	@Override
	public ResponseEntity<?> updateWallet(String emailAddress, String currency, double amounToAdd) {
		Optional<CryptoWallet> cryptoWalletOptional = cryptoWalletRespository.findByEmail(emailAddress);
		if (cryptoWalletOptional.isPresent()) {
			if (IConstants.CRYPTO_BTC.equals(currency)) {
				double btcCurrentAmount = cryptoWalletOptional.get().getBtcAmount();
				cryptoWalletOptional.get().setBtcAmount(btcCurrentAmount + amounToAdd);
			} else if (IConstants.CRYPTO_SOL.equals(currency)) {
				double solCurrentAmount = cryptoWalletOptional.get().getSolAmount();
				cryptoWalletOptional.get().setSolAmount(solCurrentAmount + amounToAdd);
			} else if (IConstants.CRYPTO_XRP.equals(currency)) {
				double xrpCurrentAmount = cryptoWalletOptional.get().getXrpAmount();
				cryptoWalletOptional.get().setXrpAmount(xrpCurrentAmount + amounToAdd);
			}

			CryptoWallet updateWallet = cryptoWalletRespository.save(cryptoWalletOptional.get());

			return ResponseEntity.status(HttpStatus.OK).body(updateWallet);
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Wallet with provided email not found.");
		}
	}

	@Override
	public ResponseEntity<?> deletWallet(String email) {
		Optional<CryptoWallet> cryptoWalletOptional = cryptoWalletRespository.findByEmail(email);
		if (cryptoWalletOptional.isPresent()) {
			cryptoWalletRespository.deleteById(cryptoWalletOptional.get().getId());
			return ResponseEntity.ok(cryptoWalletOptional.get());
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Wallet with provided email not found.");
		}
	}
	
	private WalletDetailsDTO convertModelToDTO(CryptoWallet cryptoWallet) {
		return new WalletDetailsDTO(cryptoWallet.getEmail(), cryptoWallet.getBtcAmount(), cryptoWallet.getSolAmount(), cryptoWallet.getXrpAmount());
	}

}
