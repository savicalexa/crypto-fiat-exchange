package currencyexchange;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.CurrencyExchangeDTO;
import api.services.CurrencyExchangeService;
import jakarta.annotation.PostConstruct;
import util.exceptions.DataNotFoundException;

@RestController
public class CurrencyExchangeRateService implements CurrencyExchangeService{
	
	@Autowired
	private CurrencyExchangeRepository currencyExchangeRepository;

	@Override
	public ResponseEntity<?> exchangeRate(String to, String from) {
		Optional<CurrencyExchangeRate> currencyExchange = currencyExchangeRepository.findByFromAndTo(from, to);
		if (currencyExchange.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(convertModelToDTO(currencyExchange.get()));
		}else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("No exchange rate found!");
		}
	}
	
	@PostConstruct
	public void insertAllPairWiseCurrencies() {
		CurrencyExchangeRate eurToUsd = new CurrencyExchangeRate("EUR", "USD", 1.0);
		CurrencyExchangeRate eurToGbp = new CurrencyExchangeRate("EUR", "GBP", 1.1);
		CurrencyExchangeRate eurToChf = new CurrencyExchangeRate("EUR", "CHF", 1.2);
		CurrencyExchangeRate eurToRsd = new CurrencyExchangeRate("EUR", "RSD", 1.3);
		
		CurrencyExchangeRate usdToEur = new CurrencyExchangeRate("USD", "EUR", 1.4);
		CurrencyExchangeRate usdToGbp = new CurrencyExchangeRate("USD", "GBP", 1.5);
		CurrencyExchangeRate usdToChf = new CurrencyExchangeRate("USD", "CHF", 1.6);
		CurrencyExchangeRate usdToRsd = new CurrencyExchangeRate("USD", "RSD", 1.7);
		
		CurrencyExchangeRate gbpToEur = new CurrencyExchangeRate("GBP", "EUR", 1.8);
		CurrencyExchangeRate gbpToUsd = new CurrencyExchangeRate("GBP", "USD", 1.9);
		CurrencyExchangeRate gbpToChf = new CurrencyExchangeRate("GBP", "CHF", 2.0);
		CurrencyExchangeRate gbpToRsd = new CurrencyExchangeRate("GBP", "RSD", 2.1);
		
		CurrencyExchangeRate chfToGbp = new CurrencyExchangeRate("CHF", "GBP", 2.2);
		CurrencyExchangeRate chfToUsd = new CurrencyExchangeRate("CHF", "USD", 2.3);
		CurrencyExchangeRate chfToEur = new CurrencyExchangeRate("CHF", "EUR", 2.4);
		CurrencyExchangeRate chfToRsd = new CurrencyExchangeRate("CHF", "RSD", 2.5);
		
		CurrencyExchangeRate rsdToChf = new CurrencyExchangeRate("RSD", "CHF", 2.6);
		CurrencyExchangeRate rsdToGbp = new CurrencyExchangeRate("RSD", "GBP", 2.7);
		CurrencyExchangeRate rsdToUsd = new CurrencyExchangeRate("RSD", "USD", 2.8);
		CurrencyExchangeRate rsdToEur = new CurrencyExchangeRate("RSD", "EUR", 2.9);
		
		currencyExchangeRepository.save(eurToUsd);
		currencyExchangeRepository.save(eurToGbp);
		currencyExchangeRepository.save(eurToChf);
		currencyExchangeRepository.save(eurToRsd);
		
		currencyExchangeRepository.save(usdToEur);
		currencyExchangeRepository.save(usdToGbp);
		currencyExchangeRepository.save(usdToChf);
		currencyExchangeRepository.save(usdToRsd);
		
		currencyExchangeRepository.save(gbpToEur);
		currencyExchangeRepository.save(gbpToUsd);
		currencyExchangeRepository.save(gbpToChf);
		currencyExchangeRepository.save(gbpToRsd);
		
		currencyExchangeRepository.save(chfToGbp);
		currencyExchangeRepository.save(chfToUsd);
		currencyExchangeRepository.save(chfToEur);
		currencyExchangeRepository.save(chfToRsd);
		
		currencyExchangeRepository.save(rsdToChf);
		currencyExchangeRepository.save(rsdToGbp);
		currencyExchangeRepository.save(rsdToUsd);
		currencyExchangeRepository.save(rsdToEur);
	}
	
	
	private CurrencyExchangeDTO convertModelToDTO(CurrencyExchangeRate rate) {
		CurrencyExchangeDTO dto = new CurrencyExchangeDTO();
		dto.setToCurrency(rate.getTo());
		dto.setFromCurrency(rate.getFrom());
		dto.setExchangeRate(rate.getRate());
		
		return dto;
	}

}
