package api.dtos;

public class UpdateWalletDTO {
	private String email;
	private String currency;
	private double amountToBeAdded;
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getAmountToBeAdded() {
		return amountToBeAdded;
	}
	public void setAmountToBeAdded(double amountToBeAdded) {
		this.amountToBeAdded = amountToBeAdded;
	}
	
	
}
