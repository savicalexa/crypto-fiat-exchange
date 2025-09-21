package api.dtos;

public class WalletDetailsDTO {
	private String emailAddress;
	private double btcAmount;
	private double solAmount;
	private double xrpAmount;
	
	public WalletDetailsDTO() {
		
	}
	
	public WalletDetailsDTO(String emailAddress, double btcAmount, double solAmount, double xrpAmount) {
		this.emailAddress = emailAddress;
		this.btcAmount = btcAmount;
		this.solAmount = solAmount;
		this.xrpAmount = xrpAmount;
	}
	
	public String getEmailAddress() {
		return emailAddress;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	public double getBtcAmount() {
		return btcAmount;
	}
	public void setBtcAmount(double btcAmount) {
		this.btcAmount = btcAmount;
	}
	public double getSolAmount() {
		return solAmount;
	}
	public void setSolAmount(double solAmount) {
		this.solAmount = solAmount;
	}
	public double getXrpAmount() {
		return xrpAmount;
	}
	public void setXrpAmount(double xrpAmount) {
		this.xrpAmount = xrpAmount;
	}
	
	
}
