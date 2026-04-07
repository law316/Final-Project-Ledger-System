package net.ikwa.financialledger.reconcilliation.controller;

import jakarta.validation.Valid;
import net.ikwa.financialledger.reconcilliation.dto.ReconciliationImportRequest;
import net.ikwa.financialledger.reconciliation.entity.ReconciliationRecord;
import net.ikwa.financialledger.reconcilliation.service.ReconciliationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reconciliation")
public class ReconciliationController {

    private final ReconciliationService reconciliationService;

    public ReconciliationController(ReconciliationService reconciliationService) {
        this.reconciliationService = reconciliationService;
    }

    @PostMapping("/import")
    @ResponseStatus(HttpStatus.CREATED)
    public ReconciliationRecord importRecord(@Valid @RequestBody ReconciliationImportRequest request) {
        return reconciliationService.importRecord(request);
    }
}