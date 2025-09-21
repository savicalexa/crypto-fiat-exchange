package api.proxies;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.BankAccountDetailsDTO;

@FeignClient("bank-service")
public interface BankAccountServiceProxy {
	
	@GetMapping(value = "/bank-service/account-details")
	public ResponseEntity<BankAccountDetailsDTO> getBankAccountDetails(@RequestParam String emailAddress);
	
	@PostMapping(value = "/bank-service/update-account")
	public ResponseEntity<BankAccountDetailsDTO> updateBankAccountDetails(@RequestParam("emailAddress") String emailAddress, @RequestParam("currency") String currency, @RequestParam("amountToAdd") double amountToAdd);
	
	@PostMapping(value = "/bank-service/create-account")
	public ResponseEntity<?> createBankAccount(@RequestParam("emailAddress") String email);
	
	@GetMapping("/bank-service/delete-account")
	public ResponseEntity<String> deleteBankAccount(@RequestParam("emailAddress") String email);
}
