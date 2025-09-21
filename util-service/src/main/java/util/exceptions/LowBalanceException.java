package util.exceptions;

public class LowBalanceException extends Exception{

	public LowBalanceException() {
		
	}
	public LowBalanceException(String msg) {
		super(msg);
	}
}
