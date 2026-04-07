package net.ikwa.financialledger.ledger.journal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import net.ikwa.financialledger.common.entity.BaseEntity;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(
        name = "journal_entries",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_journal_entry_reference", columnNames = "reference")
        }
)
public class JournalEntry extends BaseEntity {

    @Column(name = "posting_date", nullable = false)
    private LocalDate postingDate;

    @Column(nullable = false, length = 100)
    private String reference;

    @Column(nullable = false, length = 255)
    private String description;

    @Column(name = "source_type", nullable = false, length = 50)
    private String sourceType;

    @Column(name = "source_id", nullable = false)
    private Long sourceId;
}