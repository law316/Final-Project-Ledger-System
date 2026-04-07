package net.ikwa.financialledger.ledger.journal.controller;

import net.ikwa.financialledger.ledger.journal.dto.TrialBalanceResponse;
import net.ikwa.financialledger.ledger.journal.entity.service.JournalPostingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/journals")
public class JournalController {

    private final JournalPostingService journalPostingService;

    public JournalController(JournalPostingService journalPostingService) {
        this.journalPostingService = journalPostingService;
    }

    @GetMapping("/trial-balance")
    public TrialBalanceResponse getTrialBalance(@RequestParam LocalDate asOfDate) {
        return journalPostingService.getTrialBalance(asOfDate);
    }
}