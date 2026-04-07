package net.ikwa.financialledger.reconcilliation.repository;

import net.ikwa.financialledger.reconciliation.entity.ReconciliationRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReconciliationRecordRepository extends JpaRepository<ReconciliationRecord, Long> {
    Optional<ReconciliationRecord> findByExternalReference(String externalReference);
}