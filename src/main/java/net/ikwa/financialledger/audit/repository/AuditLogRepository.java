package net.ikwa.financialledger.audit.repository;

import net.ikwa.financialledger.audit.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}