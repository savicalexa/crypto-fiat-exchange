package api.proxies;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import api.dtos.CryptoExchangeRateDTO;

@FeignClient("crypto-exchange-service")
public interface CryptoExchangeServiceProxy {
	@GetMapping("/crypto-exchange-service/exchange-rate")
	public ResponseEntity<CryptoExchangeRateDTO> cryptoExchangeRate(@RequestParam("from") String fromCurrency, @RequestParam("to") String toCurrency);
}
