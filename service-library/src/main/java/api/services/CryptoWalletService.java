package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.UpdateWalletDTO;

public interface CryptoWalletService {

	@GetMapping(value = "/crypto-wallet/wallet-details")
	public ResponseEntity<?> walletDetails(@RequestParam(name = "emailAddress") String emailAddress);

	@PostMapping(value = "/crypto-wallet/create-wallet")
	public ResponseEntity<?> createWallet(@RequestParam(name = "emailAddress") String emailAddress);

	@PostMapping(value = "/crypto-wallet/update-wallet")
	public ResponseEntity<?> updateWallet(@RequestParam("emailAddress") String email, @RequestParam("currency") String currency, @RequestParam("amountToAdd") double amountToAdd);

	@GetMapping(value = "/crypto-wallet/delete-wallet")
	public ResponseEntity<?> deletWallet(@RequestParam(name = "emailAddress") String email);
}
