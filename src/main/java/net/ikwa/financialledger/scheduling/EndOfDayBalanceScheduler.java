package net.ikwa.financialledger.scheduling;

import net.ikwa.financialledger.ledger.journal.dto.TrialBalanceResponse;
import net.ikwa.financialledger.ledger.journal.entity.service.JournalPostingService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class EndOfDayBalanceScheduler {

    private final JournalPostingService journalPostingService;

    public EndOfDayBalanceScheduler(JournalPostingService journalPostingService) {
        this.journalPostingService = journalPostingService;
    }

    @Scheduled(cron = "0 0 23 * * *")
    public void runEndOfDayTrialBalance() {
        TrialBalanceResponse response = journalPostingService.getTrialBalance(LocalDate.now());
        System.out.println("End of day trial balance for " + response.getAsOfDate()
                + " | debit=" + response.getTotalDebit()
                + " | credit=" + response.getTotalCredit()
                + " | balanced=" + response.isBalanced());
    }
}