package util.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandlerController {
	
	public ExceptionHandlerController() {
		System.out.println("ExceptionHandlerController --> Instantiated...");
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<?> handleMissingRequestParam(MissingServletRequestParameterException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ExceptionModel(ex.getMessage(),
				"Make sure to enter all request parameters", HttpStatus.BAD_REQUEST));
	}

	@ExceptionHandler(InvalidCurrencyException.class)
	public ResponseEntity<?> handleInvalidCurrencyException(InvalidCurrencyException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
				new ExceptionModel(ex.getMessage(), "Valid currencies: " + ex.getCurrencies(), HttpStatus.NOT_FOUND));
	}
	
	@ExceptionHandler(LowBalanceException.class)
	public ResponseEntity<?> handleLowBalanceException(LowBalanceException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ExceptionModel(ex.getMessage(), "Amount should not exceed current balance of that currency.", HttpStatus.BAD_REQUEST));
	}
	
	@ExceptionHandler(DataNotFoundException.class)
	public ResponseEntity<?> handleDataNotFoundException(DataNotFoundException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ExceptionModel(ex.getMessage(), "Please enter valid data.", HttpStatus.NOT_FOUND));
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<?> handleIllegalArgumentException(IllegalArgumentException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ExceptionModel(ex.getMessage(), "Please enter valid data.", HttpStatus.BAD_REQUEST));
	}
	
	@ExceptionHandler(AlreadyExists.class)
	public ResponseEntity<?> handleAlreadyExistsException(AlreadyExists ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ExceptionModel(ex.getMessage(), ex.getRecommedation(), HttpStatus.BAD_REQUEST));
	}
}
