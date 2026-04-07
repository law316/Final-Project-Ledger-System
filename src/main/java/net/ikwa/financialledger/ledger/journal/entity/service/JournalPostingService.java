package net.ikwa.financialledger.ledger.journal.entity.service;

import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.ledger.LedgerAccount;
import net.ikwa.financialledger.ledger.journal.dto.TrialBalanceResponse;
import net.ikwa.financialledger.ledger.journal.dto.TrialBalanceRowResponse;
import net.ikwa.financialledger.ledger.journal.entity.JournalEntry;
import net.ikwa.financialledger.ledger.journal.entity.JournalLine;
import net.ikwa.financialledger.ledger.journal.entity.repository.JournalEntryRepository;
import net.ikwa.financialledger.ledger.journal.entity.repository.JournalLineRepository;
import net.ikwa.financialledger.repository.LedgerAccountRepository;
import net.ikwa.financialledger.payment.Payment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
public class JournalPostingService {

    private final JournalEntryRepository journalEntryRepository;
    private final JournalLineRepository journalLineRepository;
    private final LedgerAccountRepository ledgerAccountRepository;

    public JournalPostingService(JournalEntryRepository journalEntryRepository,
                                 JournalLineRepository journalLineRepository,
                                 LedgerAccountRepository ledgerAccountRepository) {
        this.journalEntryRepository = journalEntryRepository;
        this.journalLineRepository = journalLineRepository;
        this.ledgerAccountRepository = ledgerAccountRepository;
    }

    @Transactional
    public void postPaymentEntry(Payment payment) {
        LedgerAccount cashAccount = ledgerAccountRepository.findByCode("1001")
                .orElseThrow(() -> new BadRequestException("Cash account with code 1001 not found"));

        LedgerAccount receivableAccount = ledgerAccountRepository.findByCode("1100")
                .orElseThrow(() -> new BadRequestException("Receivable account with code 1100 not found"));

        JournalEntry entry = new JournalEntry();
        entry.setPostingDate(LocalDate.now());
        entry.setReference("JRN-" + payment.getPaymentReference());
        entry.setDescription("Payment received for invoice " + payment.getInvoice().getInvoiceNumber());
        entry.setSourceType("PAYMENT");
        entry.setSourceId(payment.getId());

        JournalEntry savedEntry = journalEntryRepository.save(entry);

        JournalLine debitLine = new JournalLine();
        debitLine.setJournalEntry(savedEntry);
        debitLine.setLedgerAccount(cashAccount);
        debitLine.setDebit(payment.getAmount());
        debitLine.setCredit(BigDecimal.ZERO);
        debitLine.setLineDescription("Debit cash/bank");

        JournalLine creditLine = new JournalLine();
        creditLine.setJournalEntry(savedEntry);
        creditLine.setLedgerAccount(receivableAccount);
        creditLine.setDebit(BigDecimal.ZERO);
        creditLine.setCredit(payment.getAmount());
        creditLine.setLineDescription("Credit accounts receivable");

        journalLineRepository.save(debitLine);
        journalLineRepository.save(creditLine);
    }

    @Transactional(readOnly = true)
    public TrialBalanceResponse getTrialBalance(LocalDate asOfDate) {
        List<JournalLine> journalLines =
                journalLineRepository.findByJournalEntryPostingDateLessThanEqual(asOfDate);

        Map<String, TrialBalanceRowResponse> grouped = new LinkedHashMap<>();

        for (JournalLine line : journalLines) {
            String key = line.getLedgerAccount().getCode();

            TrialBalanceRowResponse row = grouped.get(key);
            if (row == null) {
                row = new TrialBalanceRowResponse(
                        line.getLedgerAccount().getCode(),
                        line.getLedgerAccount().getName(),
                        BigDecimal.ZERO,
                        BigDecimal.ZERO
                );
                grouped.put(key, row);
            }

            row.setDebit(row.getDebit().add(line.getDebit()));
            row.setCredit(row.getCredit().add(line.getCredit()));
        }

        List<TrialBalanceRowResponse> rows = new ArrayList<>(grouped.values());

        BigDecimal totalDebit = rows.stream()
                .map(TrialBalanceRowResponse::getDebit)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCredit = rows.stream()
                .map(TrialBalanceRowResponse::getCredit)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        boolean balanced = totalDebit.compareTo(totalCredit) == 0;

        return new TrialBalanceResponse(
                asOfDate,
                rows,
                totalDebit,
                totalCredit,
                balanced
        );
    }
}