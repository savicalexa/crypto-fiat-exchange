package currencyexchange;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchangeRate, Long> {

	Optional<CurrencyExchangeRate> findByFromAndTo(String from, String to);
}
