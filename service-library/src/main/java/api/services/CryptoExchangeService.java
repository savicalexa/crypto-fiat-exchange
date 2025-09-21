package api.services;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface CryptoExchangeService {

	@GetMapping("/crypto-exchange-service/exchange-rate")
	public ResponseEntity<?> cryptoExchangeRate(@RequestParam("from") String fromCurrency, @RequestParam("to") String toCurrency);
}
