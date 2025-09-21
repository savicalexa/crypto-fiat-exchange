package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.CurrencyConversionDTO;
import util.exceptions.LowBalanceException;

public interface CurrencyConversionService {
	
	@GetMapping("/currency-conversion")
	public ResponseEntity<?> convertCurrency(@RequestParam("from") String from, @RequestParam("to") String to, @RequestParam("quantity") double quantity, @RequestParam("emailAddress") String emailAddress) throws LowBalanceException;
}
