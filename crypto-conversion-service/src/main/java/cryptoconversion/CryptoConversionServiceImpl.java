package cryptoconversion;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import api.dtos.BankAccountDTO;
import api.dtos.BankAccountDetailsDTO;
import api.dtos.CryptoExchangeRateDTO;
import api.dtos.CurrencyExchangeDTO;
import api.dtos.UpdateWalletDTO;
import api.dtos.WalletDetailsDTO;
import api.proxies.BankAccountServiceProxy;
import api.proxies.CryptoExchangeServiceProxy;
import api.proxies.CryptoWalletProxy;
import api.proxies.CurrencyExchangeProxy;
import api.services.CryptoConversionService;
import api.utility.IConstants;
import jakarta.servlet.ServletRequest;
import util.exceptions.InvalidCurrencyException;
import util.exceptions.LowBalanceException;

@RestController
public class CryptoConversionServiceImpl implements CryptoConversionService {
	
	private static Logger logger = LogManager.getLogger(CryptoConversionServiceImpl.class);

	@Autowired
	private CryptoExchangeServiceProxy cryptoExchangeServiceProxy;
	
	@Autowired
	private CryptoWalletProxy cryptoWalletProxy;
	
	@Override
	public ResponseEntity<?> cryptoConversion(String from, String to, double quantity, String emailAddress) throws LowBalanceException {
		logger.info("cryptoConversion() -> Sending request to convert {}{} to {}", quantity, from, to);
		CryptoExchangeRateDTO response = cryptoExchangeServiceProxy.cryptoExchangeRate(from, to).getBody();
		
		logger.info("cryptoConversion() -> Response received exchangeRate:{}, checking user balance...", response.getRate());
		
		WalletDetailsDTO crytoWallet = cryptoWalletProxy.walletDetails(emailAddress).getBody();
		
		logger.info("cryptoConversion() -> User crypto wallet details recieved.");
		
		UpdateWalletDTO updateCryptoWallet = new UpdateWalletDTO();
		updateCryptoWallet.setCurrency(from);
		updateCryptoWallet.setEmail(emailAddress);
		updateCryptoWallet.setAmountToBeAdded(quantity);
		
		
		if (IConstants.CRYPTO_BTC.equals(from)) {
			if (quantity > crytoWallet.getBtcAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.CRYPTO_SOL.equals(from)) {
			if (quantity > crytoWallet.getSolAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}

		else if (IConstants.CRYPTO_XRP.equals(from)) {
			if (quantity > crytoWallet.getXrpAmount()) {
				throw new LowBalanceException("Quantity provide exceeds the available amount.");
			}
		}else {
			throw new InvalidCurrencyException("Invalid Crypto Currency", List.of(IConstants.CRYPTO_BTC, IConstants.CRYPTO_SOL, IConstants.CRYPTO_XRP));
		}
		
		updateCryptoWallet.setAmountToBeAdded(quantity);
		logger.info("cryptoConversion() -> Updating crypto wallet balance...");
		cryptoWalletProxy.updateWallet(emailAddress, from, -quantity); /*Deduct the 'from' currency balance*/
		cryptoWalletProxy.updateWallet(emailAddress, to, quantity * response.getRate()); /*Credit amount in 'to' currecny*/
		
		return ResponseEntity.status(HttpStatus.OK)
				.body("Successfully exchanged " + from + ":" + quantity + " for " + to + ":" + quantity * response.getRate());
	}
	
}
