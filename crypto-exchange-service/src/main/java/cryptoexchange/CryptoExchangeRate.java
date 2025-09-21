package cryptoexchange;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CRYPTO_EXCHANGE")
public class CryptoExchangeRate {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "FROM_CRYTPTO", nullable = false)
	private String from;
	
	@Column(name = "TO_CRYPTO")
	private String to;
	
	@Column(name = "RATE", nullable = false)
	private double rate;
	
	public CryptoExchangeRate() {
		
	}
	
	public CryptoExchangeRate(String from, String to, double rate) {
		this.from = from;
		this.to = to;
		this.rate = rate;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
	}
	
}
