package api.utility;

import java.text.DecimalFormat;
import java.util.List;

import org.springframework.stereotype.Service;

import api.dtos.BankAccountDetailsDTO;
import api.dtos.WalletDetailsDTO;
import util.exceptions.InvalidCurrencyException;
import util.exceptions.LowBalanceException;

@Service
public class UtilityService {
	
	public boolean isFiatCurrency(String currency) {
		return IConstants.FIAT_CHF.equals(currency) || IConstants.FIAT_EUR.equals(currency)
				|| IConstants.FIAT_GBP.equals(currency) || IConstants.FIAT_RSD.equals(currency)
				|| IConstants.FIAT_RSD.equals(currency) || IConstants.FIAT_USD.equals(currency);
	}

	public boolean isCryptoCurrency(String currency) {
		return IConstants.CRYPTO_BTC.equals(currency) || IConstants.CRYPTO_SOL.contains(currency)
				|| IConstants.CRYPTO_XRP.equals(currency);
	}
	
	public boolean isEmpty(String str) {
		return str == null || str.isBlank();
	}
	
	public boolean isValidFiatQuantity(double quantity, String from, BankAccountDetailsDTO bankAccount) throws LowBalanceException {
		if (IConstants.FIAT_EUR.equals(from)) {
			if(quantity > bankAccount.getEurAmount()) {
				throw new LowBalanceException("Quantity provided exceeds the available amount.");
			}
			return true;
		}

		else if (IConstants.FIAT_USD.equals(from)) {
			if (quantity > bankAccount.getUsdAmount()) {
				throw new LowBalanceException("Quantity provided exceeds the available amount.");
			}
			
			return true;
		}

		else if (IConstants.FIAT_CHF.equals(from)) {
			if (quantity > bankAccount.getChfAmount()) {
				throw new LowBalanceException("Quantity provided exceeds the available amount.");
			}
			return true;
		}

		else if (IConstants.FIAT_GBP.equals(from)) {
			if (quantity > bankAccount.getGbpAmount()) {
				throw new LowBalanceException("Quantity provided exceeds the available amount.");
			}
			return true;
		}

		else if (IConstants.FIAT_RSD.equals(from)) {
			if (quantity > bankAccount.getRsdAmount()) {
				throw new LowBalanceException("Quantity provided exceeds the available amount.");
			}
			
			return true;
		} else {
			throw new InvalidCurrencyException("Invalid Currency", List.of(IConstants.FIAT_CHF, IConstants.FIAT_EUR,
					IConstants.FIAT_GBP, IConstants.FIAT_RSD, IConstants.FIAT_USD));
		}
	}
	
	public boolean isValidCryptoQuantity(double quantity, String currency, WalletDetailsDTO walletDetails) throws LowBalanceException {
		if (IConstants.CRYPTO_BTC.equals(currency)) {
			if (quantity > walletDetails.getBtcAmount()) {
				throw new LowBalanceException("Quantity exceeds the available amount.");
			}
			return true;
		}else if (IConstants.CRYPTO_SOL.equals(currency)) {
			if (quantity > walletDetails.getSolAmount()) {
				throw new LowBalanceException("Quantity exceeds the available amount.");
			}
			return true;
		}else if (IConstants.CRYPTO_XRP.equals(currency)) {
			if (quantity > walletDetails.getXrpAmount()) {
				throw new LowBalanceException("Quantity exceeds the available amount.");
			}
			
			return true;
		}
		
		return false;
	}
	
	public double formatAmount(double amount) {
		DecimalFormat df = new DecimalFormat("#.##");
		return Double.parseDouble(df.format(amount));
	}
	
	public List<String> getValidFiatCurrencies() {
		return List.of(IConstants.FIAT_EUR, IConstants.FIAT_USD, IConstants.FIAT_RSD, IConstants.FIAT_GBP,
				IConstants.FIAT_CHF);
	}
	
	public List<String> getValidCryptoCurrencies(){
		return List.of(IConstants.CRYPTO_BTC, IConstants.CRYPTO_SOL, IConstants.CRYPTO_XRP);
	}
}
