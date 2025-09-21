package cryptowallet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CRYPT_WALLET")
public class CryptoWallet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "EMAIL", nullable = false, unique = true)
	private String email;
	@Column(name = "BTC_AMOUNT")
	private double btcAmount;
	@Column(name = "SOL_AMOUNT")
	private double solAmount;
	@Column(name = "XRP_AMOUNT")
	private double xrpAmount;
	
	public CryptoWallet() {
		
	}
	
	public CryptoWallet(String email, double btcAmount, double solAmount, double xrpAmount) {
		this.email = email;
		this.btcAmount = btcAmount;
		this.solAmount = solAmount;
		this.xrpAmount = xrpAmount;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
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
