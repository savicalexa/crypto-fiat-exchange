package api.proxies;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.WalletDetailsDTO;

@FeignClient("crypto-wallet-service")
public interface CryptoWalletProxy {
	
	@PostMapping(value = "/crypto-wallet/create-wallet")
	public ResponseEntity<?> createWallet(@RequestParam("emailAddress") String email);
	
	@GetMapping(value = "/crypto-wallet/delete-wallet")
	public ResponseEntity<?> deletWallet(@RequestParam(name = "emailAddress") String email);
	
	@PostMapping(value = "/crypto-wallet/update-wallet")
	public ResponseEntity<?> updateWallet(@RequestParam("emailAddress") String email, @RequestParam("currency") String currency, @RequestParam("amountToAdd") double amountToAdd);
	
	
	@GetMapping(value = "/crypto-wallet/wallet-details")
	public ResponseEntity<WalletDetailsDTO> walletDetails(@RequestParam(name = "emailAddress") String emailAddress);
}
