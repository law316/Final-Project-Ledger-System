package net.ikwa.financialledger.ledger.journal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import net.ikwa.financialledger.common.entity.BaseEntity;
import net.ikwa.financialledger.ledger.LedgerAccount;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "journal_lines")
public class JournalLine extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "journal_entry_id", nullable = false)
    private JournalEntry journalEntry;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ledger_account_id", nullable = false)
    private LedgerAccount ledgerAccount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal debit = BigDecimal.ZERO;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal credit = BigDecimal.ZERO;

    @Column(name = "line_description", length = 255)
    private String lineDescription;
}