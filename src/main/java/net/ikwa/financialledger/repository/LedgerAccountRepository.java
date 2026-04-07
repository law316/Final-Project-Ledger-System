package net.ikwa.financialledger.repository;

import net.ikwa.financialledger.ledger.LedgerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LedgerAccountRepository extends JpaRepository<LedgerAccount, Long> {
    Optional<LedgerAccount> findByCode(String code);
    Optional<LedgerAccount> findByNameIgnoreCase(String name);
}