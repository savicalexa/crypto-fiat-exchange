package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import util.exceptions.LowBalanceException;

public interface CryptoConversionService {
	
	@GetMapping("/crypto-conversion")
	public ResponseEntity<?> cryptoConversion(@RequestParam(name = "from") String from, @RequestParam(name = "to") String to, @RequestParam(name = "quantity") double quantity, @RequestParam("emailAddress") String emailAddress) throws LowBalanceException;
}
