package api.dtos;

public class BankAccountDTO {
	private String emailAddress;
	private String currency;
	private double amountToAdd;
	
	
	public String getEmailAddress() {
		return emailAddress;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getAmountToAdd() {
		return amountToAdd;
	}
	public void setAmountToAdd(double amountToAdd) {
		this.amountToAdd = amountToAdd;
	}
	
	
}
