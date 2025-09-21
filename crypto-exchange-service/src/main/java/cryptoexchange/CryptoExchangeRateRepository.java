package cryptoexchange;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CryptoExchangeRateRepository extends JpaRepository<CryptoExchangeRate, Long> {
	Optional<CryptoExchangeRate> findByFromAndTo(String from, String to);
}
