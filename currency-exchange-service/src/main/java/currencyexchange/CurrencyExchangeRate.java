package currencyexchange;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "CURR_EXCHANGE_RATE", uniqueConstraints = {@UniqueConstraint(columnNames = {"FROM_CURR", "TO_CURR"})})
public class CurrencyExchangeRate {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, name = "FROM_CURR")
	private String from;
	
	@Column(nullable = false, name = "TO_CURR")
	private String to;
	
	@Column(nullable = false, name = "RATE")
	private double rate;
	
	public CurrencyExchangeRate() {
		
	}
	
	public CurrencyExchangeRate(String from, String to, double rate) {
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
