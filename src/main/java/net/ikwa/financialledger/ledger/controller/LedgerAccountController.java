package net.ikwa.financialledger.ledger.controller;

import jakarta.validation.Valid;
import net.ikwa.financialledger.ledger.dto.CreateLedgerAccountRequest;
import net.ikwa.financialledger.ledger.dto.response.LedgerAccountResponse;
import net.ikwa.financialledger.ledger.service.LedgerAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ledger-accounts")
public class LedgerAccountController {

    private final LedgerAccountService ledgerAccountService;

    public LedgerAccountController(LedgerAccountService ledgerAccountService) {
        this.ledgerAccountService = ledgerAccountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LedgerAccountResponse createLedgerAccount(@Valid @RequestBody CreateLedgerAccountRequest request) {
        return ledgerAccountService.createLedgerAccount(request);
    }

    @GetMapping
    public List<LedgerAccountResponse> getAllLedgerAccounts() {
        return ledgerAccountService.getAllLedgerAccounts();
    }
}