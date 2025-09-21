package bankservice;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccountDetails, Long> {
	Optional<BankAccountDetails> findByEmailAddress(String emailAddress);
}
