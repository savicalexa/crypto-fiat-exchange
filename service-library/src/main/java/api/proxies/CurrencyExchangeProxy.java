package api.proxies;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.CurrencyExchangeDTO;

@FeignClient("currency-exchange-service")
public interface CurrencyExchangeProxy {
	@GetMapping("/currency-exchange/exchange-rate")
	ResponseEntity<CurrencyExchangeDTO> getExchangeFeign(@RequestParam(value = "from") 
	String from, @RequestParam(value = "to") String to);
}
