package net.ikwa.financialledger.ledger.journal.entity.repository;

import net.ikwa.financialledger.ledger.journal.entity.JournalLine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JournalLineRepository extends JpaRepository<JournalLine, Long> {
    List<JournalLine> findByJournalEntryId(Long journalEntryId);
    List<JournalLine> findByJournalEntryPostingDateLessThanEqual(LocalDate asOfDate);

}