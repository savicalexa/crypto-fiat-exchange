package util.exceptions;

import java.util.ArrayList;
import java.util.List;

public class InvalidCurrencyException extends RuntimeException{
	private final List<String> currencies;
	public InvalidCurrencyException(String message) {
		super(message);
		currencies = new ArrayList<String>();
	}
	
	public InvalidCurrencyException(String message, List<String> currencies) {
		super(message);
		this.currencies = currencies;
	}

	public List<String> getCurrencies() {
		return currencies;
	}
	
	
	
}
