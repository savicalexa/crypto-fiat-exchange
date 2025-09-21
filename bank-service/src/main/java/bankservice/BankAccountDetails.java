package bankservice;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "BANK_ACCOUNT")
public class BankAccountDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "EMAIL_ADDRESS", nullable = false)
	private String emailAddress;
	
	@Column(name = "EUR_AMOUNT")
	private double eurAmount;
	
	@Column(name = "USD_AMOUNT")
	private double usdAmount;
	
	@Column(name = "GBP_AMOUNT")
	private double gbpAmount;
	
	@Column(name = "CHF_AMOUNT")
	private double chfAmount;
	
	@Column(name = "RSD_AMOUNT")
	private double rsdAmount;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
