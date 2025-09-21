package cryptowallet;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CryptoWalletRespository extends JpaRepository<CryptoWallet, Long> {
	Optional<CryptoWallet> findByEmail(String email);
}
