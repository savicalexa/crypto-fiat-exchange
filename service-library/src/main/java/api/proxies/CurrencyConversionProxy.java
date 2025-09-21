package api.proxies;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("currency-conversion-service")
public interface CurrencyConversionProxy {
	
	@GetMapping("/currency-conversion")
	public ResponseEntity<String> convertCurrency(@RequestParam("from") String from, @RequestParam("to") String to, @RequestParam("quantity") double quantity, @RequestParam("emailAddress") String emailAddress);
}
