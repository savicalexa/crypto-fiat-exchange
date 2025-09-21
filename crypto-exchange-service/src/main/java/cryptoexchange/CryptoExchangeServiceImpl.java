package cryptoexchange;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.CryptoExchangeRateDTO;
import api.services.CryptoExchangeService;
import api.utility.IConstants;
import jakarta.annotation.PostConstruct;

@RestController
public class CryptoExchangeServiceImpl implements CryptoExchangeService {

	@Autowired
	private CryptoExchangeRateRepository cryptoExchangeRateRepository;

	@Override
	public ResponseEntity<?> cryptoExchangeRate(String fromCurrency, String toCurrency) {
		Optional<CryptoExchangeRate> cryptoExchangeRateOptional = cryptoExchangeRateRepository
				.findByFromAndTo(fromCurrency, toCurrency);
		if (cryptoExchangeRateOptional.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(convertModelToDTO(cryptoExchangeRateOptional.get()));
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("No exchange rate found for provided currencies.");
		}
	}

	@PostConstruct
	public void populateCrypto() {
		// BTC, XRP, SOLANA
		CryptoExchangeRate btcToSolana = new CryptoExchangeRate(IConstants.CRYPTO_BTC, IConstants.CRYPTO_SOL, 10.0);
		CryptoExchangeRate btcToXrp = new CryptoExchangeRate(IConstants.CRYPTO_BTC, IConstants.CRYPTO_XRP, 20.0);

		CryptoExchangeRate solanaToBtc = new CryptoExchangeRate(IConstants.CRYPTO_SOL, IConstants.CRYPTO_BTC, 30.0);
		CryptoExchangeRate solanaToXrp = new CryptoExchangeRate(IConstants.CRYPTO_SOL, IConstants.CRYPTO_XRP, 40.0);

		CryptoExchangeRate xrpToBtc = new CryptoExchangeRate(IConstants.CRYPTO_XRP, IConstants.CRYPTO_BTC, 50.0);
		CryptoExchangeRate xrpToSolana = new CryptoExchangeRate(IConstants.CRYPTO_XRP, IConstants.CRYPTO_SOL, 60.0);

		cryptoExchangeRateRepository.save(btcToSolana);
		cryptoExchangeRateRepository.save(btcToXrp);

		cryptoExchangeRateRepository.save(solanaToBtc);
		cryptoExchangeRateRepository.save(solanaToXrp);

		cryptoExchangeRateRepository.save(xrpToBtc);
		cryptoExchangeRateRepository.save(xrpToSolana);
	}
	
	private CryptoExchangeRateDTO convertModelToDTO(CryptoExchangeRate exchangeRate) {
		return new CryptoExchangeRateDTO(exchangeRate.getFrom(), exchangeRate.getTo(), exchangeRate.getRate());
	}

}
