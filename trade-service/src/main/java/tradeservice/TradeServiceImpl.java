package tradeservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.BankAccountDetailsDTO;
import api.dtos.CurrencyExchangeDTO;
import api.dtos.WalletDetailsDTO;
import api.proxies.BankAccountServiceProxy;
import api.proxies.CryptoWalletProxy;
import api.proxies.CurrencyConversionProxy;
import api.proxies.CurrencyExchangeProxy;
import api.services.TradeService;
import api.utility.IConstants;
import api.utility.UtilityService;
import jakarta.annotation.PostConstruct;
import util.exceptions.InvalidCurrencyException;
import util.exceptions.LowBalanceException;

@RestController
public class TradeServiceImpl implements TradeService {
	
	private static final Logger logger = LogManager.getLogger(TradeServiceImpl.class);

	@Autowired
	private UtilityService utilityService;
	
	@Autowired
	private BankAccountServiceProxy bankAccountProxy;
	
	@Autowired
	private CryptoWalletProxy cryptoWalletProxy;
	
	@Autowired
	private CurrencyConversionProxy currencyConversionProxy;
	
	@Autowired
	private CurrencyExchangeProxy currencyExchangeProxy;
	
	@Autowired
	private CryptoFiatRateRepository cryptoFiatRateRepository;

	@Override
	public ResponseEntity<?> trade(String from, String to, double quantity, String emailAddress) throws LowBalanceException {

		// Crypto --> Fiat
		if (utilityService.isCryptoCurrency(from)) {
			if (!isValidCurrencyForTrade(to)) {
				logger.info("trade() -> to: {} is not valid, exchanging it into USD");
				currencyConversionProxy.convertCurrency(to, IConstants.FIAT_USD, quantity, emailAddress);

				CurrencyExchangeDTO response = currencyExchangeProxy.getExchangeFeign(to, IConstants.FIAT_USD)
						.getBody();

				logger.info("trade() -> Currency exchanged, now updating the quantity as well.");
				quantity = quantity * response.getExchangeRate();
				to = "USD";
			}
			
			WalletDetailsDTO walletDetailsDTO = cryptoWalletProxy.walletDetails(emailAddress).getBody();
			
			boolean isValidQuantity = utilityService.isValidCryptoQuantity(quantity, to, walletDetailsDTO);
			if (isValidQuantity) {
				
				double fiatCreditAmount = 0;
				Optional<CryptoFiatRate> cryptoFiatRateOptional = cryptoFiatRateRepository
						.findByFromCurrencyAndToCurrency(from, to);
				if (cryptoFiatRateOptional.isPresent()) {
					logger.info("ExchangeRate:{}", cryptoFiatRateOptional.get().getExchangeRate());
					fiatCreditAmount = quantity * cryptoFiatRateOptional.get().getExchangeRate();
				} else {
					throw new InvalidCurrencyException("Invalid currencies", List.of());
				}
				
				cryptoWalletProxy.updateWallet(emailAddress, from, -quantity);
				bankAccountProxy.updateBankAccountDetails(emailAddress, to, fiatCreditAmount);
				
				return ResponseEntity.status(HttpStatus.OK).body(utilityService.formatAmount(fiatCreditAmount) + " transaction successful!");
			}else {
				throw new LowBalanceException("Low balance in crypto wallet.");
			}

		} else if (utilityService.isFiatCurrency(from)) {
			// Fiat --> Crypto
			if (!isValidCurrencyForTrade(from)) {
				logger.info("trade() -> from: {} is not valid, exchanging it into USD");
				currencyConversionProxy.convertCurrency(from, IConstants.FIAT_USD, quantity, emailAddress);

				CurrencyExchangeDTO response = currencyExchangeProxy.getExchangeFeign(from, IConstants.FIAT_USD)
						.getBody();

				logger.info("trade() -> Currency exchanged, now updating the quantity as well.");
				quantity = quantity * response.getExchangeRate();
				from = "USD";
			}

			BankAccountDetailsDTO bankAccountDetailsDTO = bankAccountProxy.getBankAccountDetails(emailAddress)
					.getBody();

			boolean isQuantityValid = utilityService.isValidFiatQuantity(quantity, from, bankAccountDetailsDTO);
			if (isQuantityValid) {
				double cryptoCreditAmount = 0;
				Optional<CryptoFiatRate> cryptoFiatRateOptional = cryptoFiatRateRepository
						.findByFromCurrencyAndToCurrency(from, to);
				logger.info("trade() -> Fiat:{}, Crypto:{}", from, to);
				if (cryptoFiatRateOptional.isPresent()) {
					logger.info("ExchangeRate:{}", cryptoFiatRateOptional.get().getExchangeRate());
					cryptoCreditAmount = quantity * cryptoFiatRateOptional.get().getExchangeRate();
				} else {
					throw new InvalidCurrencyException("Invalid currencies", List.of());
				}

				logger.info("trade() -> cryptoCreditAmount:{}", cryptoCreditAmount);
				
				bankAccountProxy.updateBankAccountDetails(emailAddress, from, -quantity);

				cryptoWalletProxy.updateWallet(emailAddress, to, cryptoCreditAmount);

				logger.info("trade() -> Crypto amount credited successfully");

				return ResponseEntity.status(HttpStatus.OK).body(utilityService.formatAmount(cryptoCreditAmount) + " transaction successfull!");
			} else {
				throw new LowBalanceException("Low balance in bank account");
			}

		}else {
			List<String> validCurrencies = new ArrayList<String>(utilityService.getValidFiatCurrencies());
			validCurrencies.addAll(utilityService.getValidCryptoCurrencies());
			throw new InvalidCurrencyException("Invalid Currencies", validCurrencies);
		}
	}
	
	private boolean isValidCurrencyForTrade(String currency) {
		return IConstants.FIAT_USD.equals(currency) || IConstants.FIAT_EUR.equals(currency);
	}
	
	@PostConstruct
	public void populateFiatCryptoRates() {
		List<String> cryptos = List.of(IConstants.CRYPTO_BTC, IConstants.CRYPTO_SOL, IConstants.CRYPTO_XRP);
        List<String> fiats = List.of(IConstants.FIAT_EUR, IConstants.FIAT_USD, IConstants.FIAT_RSD, IConstants.FIAT_CHF, IConstants.FIAT_GBP);

        List<CryptoFiatRate> rates = new ArrayList<>();

        for (String crypto : cryptos) {
            for (String fiat : fiats) {
                // Crypto --> Fiat
                rates.add(new CryptoFiatRate(crypto, fiat, ThreadLocalRandom.current().nextDouble(30.5, 50.5)));

                // Fiat --> Crypto
                rates.add(new CryptoFiatRate(fiat, crypto, ThreadLocalRandom.current().nextDouble(30.5, 50.5)));
            }
        }
        
        cryptoFiatRateRepository.saveAll(rates);
	}

}
