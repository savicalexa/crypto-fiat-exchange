package tradeservice;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CryptoFiatRateRepository extends JpaRepository<CryptoFiatRate, Long> {
	Optional<CryptoFiatRate> findByFromCurrencyAndToCurrency(String from, String to);
}
