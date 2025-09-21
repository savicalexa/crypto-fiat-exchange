package util.exceptions;

public class AlreadyExists extends RuntimeException {
	private String recommedation;
	
	public AlreadyExists(String message) {
		super(message);
	}
	public AlreadyExists(String message, String recommendation) {
		super(message);
		this.recommedation = recommendation;
	}
	
	
	public String getRecommedation() {
		return recommedation;
	}
	public void setRecommedation(String recommedation) {
		this.recommedation = recommedation;
	}
	
	
}
