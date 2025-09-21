package currencyconversion;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.BankAccountDTO;
import api.dtos.BankAccountDetailsDTO;
import api.dtos.CurrencyExchangeDTO;
import api.proxies.BankAccountServiceProxy;
import api.proxies.CurrencyExchangeProxy;
import api.services.CurrencyConversionService;
import api.utility.IConstants;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryRegistry;
import util.exceptions.InvalidCurrencyException;
import util.exceptions.LowBalanceException;

@RestController
public class CurrencyConversionServiceImpl implements CurrencyConversionService {

	private static Logger logger = LogManager.getLogger(CurrencyConversionServiceImpl.class);

	@Autowired
	private CurrencyExchangeProxy currencyExchangeProxy;

	@Autowired
	private BankAccountServiceProxy bankAccountProxy;

	private Retry retry;

	private CurrencyExchangeDTO response;

	
	public CurrencyConversionServiceImpl(RetryRegistry retryRegistyr) {
		this.retry = retryRegistyr.retry("default");
	}

	@Override
	@CircuitBreaker(name = "circuitbreaker", fallbackMethod = "fallback")
	public ResponseEntity<?> convertCurrency(String from, String to, double quantity, String emailAddress)
			throws LowBalanceException {
		logger.info("cryptoConversion() -> Sending request to exchange service...");
		//CurrencyExchangeDTO response = currencyExchangeProxy.getExchangeFeign(from, to).getBody();

		 retry.executeSupplier(()-> response =
		 currencyExchangeProxy.getExchangeFeign(from, to).getBody());

		logger.info("cryptoConversion() -> Response received exchangeRate:{}, checking user balance...",
				response.getExchangeRate());

		BankAccountDetailsDTO bankAccount = bankAccountProxy.getBankAccountDetails(emailAddress).getBody();

		logger.info("cryptoConversion() -> User bank account details recieved.");

		BankAccountDTO updateBankAccountDTO = new BankAccountDTO();
		updateBankAccountDTO.setCurrency(from);
		updateBankAccountDTO.setEmailAddress(emailAddress);

		if (IConstants.FIAT_EUR.equals(from)) {
			if (quantity > bankAccount.getEurAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.FIAT_USD.equals(from)) {
			if (quantity > bankAccount.getUsdAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.FIAT_CHF.equals(from)) {
			if (quantity > bankAccount.getChfAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.FIAT_GBP.equals(from)) {
			if (quantity > bankAccount.getGbpAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.FIAT_RSD.equals(from)) {
			if (quantity > bankAccount.getRsdAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		} else {
			throw new InvalidCurrencyException("Invalid Currency", List.of(IConstants.FIAT_CHF, IConstants.FIAT_EUR,
					IConstants.FIAT_GBP, IConstants.FIAT_RSD, IConstants.FIAT_USD));
		}

		updateBankAccountDTO.setAmountToAdd(quantity);

		bankAccountProxy.updateBankAccountDetails(emailAddress, from,
				-quantity); /* Deduct the 'from' currency balance */
		bankAccountProxy.updateBankAccountDetails(emailAddress, to,
				quantity * response.getExchangeRate()); /* Credit amount in 'to' currecny */

		return ResponseEntity.status(HttpStatus.OK).body("Successfully exchanged " + from + ": " + quantity + " for "
				+ to + ": " + quantity * response.getExchangeRate());
	}

	
	public ResponseEntity<?> fallback(CallNotPermittedException ex) {
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body("Currency conversion service is currently unavailbale, Circuit breaker is in OPEN state!");
	}
	 

}
