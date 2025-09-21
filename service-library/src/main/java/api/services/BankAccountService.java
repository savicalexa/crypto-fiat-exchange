package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.BankAccountDTO;

public interface BankAccountService {
	
	@GetMapping("/bank-service/account-details")
	public ResponseEntity<?> accountDetails(@RequestParam String emailAddress);
	
	@PostMapping("/bank-service/create-account")
	public ResponseEntity<?> createAccount(@RequestParam String emailAddress);
	
	@PostMapping("/bank-service/update-account")
	public ResponseEntity<?> updateAccount(@RequestParam("emailAddress") String email, @RequestParam("currency") String currency, @RequestParam("amountToAdd") double amountToAdd);
	
	@GetMapping("/bank-service/delete-account")
	public ResponseEntity<?> deleteAccount(@RequestParam String emailAddress);
}
