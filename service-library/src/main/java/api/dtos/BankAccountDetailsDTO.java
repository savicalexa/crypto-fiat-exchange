package api.dtos;

public class BankAccountDetailsDTO {
private String emailAddress;
	
	private double eurAmount;
	
	private double usdAmount;
	
	private double gbpAmount;
	
	private double chfAmount;
	
	private double rsdAmount;

	
	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public double getEurAmount() {
		return eurAmount;
	}

	public void setEurAmount(double eurAmount) {
		this.eurAmount = eurAmount;
	}

	public double getUsdAmount() {
		return usdAmount;
	}

	public void setUsdAmount(double usdAmount) {
		this.usdAmount = usdAmount;
	}

	public double getGbpAmount() {
		return gbpAmount;
	}

	public void setGbpAmount(double gbpAmount) {
		this.gbpAmount = gbpAmount;
	}

	public double getChfAmount() {
		return chfAmount;
	}

	public void setChfAmount(double chfAmount) {
		this.chfAmount = chfAmount;
	}

	public double getRsdAmount() {
		return rsdAmount;
	}

	public void setRsdAmount(double rsdAmount) {
		this.rsdAmount = rsdAmount;
	}
	
	
}
