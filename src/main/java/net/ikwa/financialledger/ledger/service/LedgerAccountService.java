package net.ikwa.financialledger.ledger.service;

import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.ledger.dto.CreateLedgerAccountRequest;
import net.ikwa.financialledger.ledger.dto.response.LedgerAccountResponse;
import net.ikwa.financialledger.ledger.LedgerAccount;
import net.ikwa.financialledger.repository.LedgerAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LedgerAccountService {

    private final LedgerAccountRepository ledgerAccountRepository;

    public LedgerAccountService(LedgerAccountRepository ledgerAccountRepository) {
        this.ledgerAccountRepository = ledgerAccountRepository;
    }

    public LedgerAccountResponse createLedgerAccount(CreateLedgerAccountRequest request) {
        if (ledgerAccountRepository.findByCode(request.getCode().trim()).isPresent()) {
            throw new BadRequestException("Ledger account code already exists");
        }

        if (ledgerAccountRepository.findByNameIgnoreCase(request.getName().trim()).isPresent()) {
            throw new BadRequestException("Ledger account name already exists");
        }

        LedgerAccount account = new LedgerAccount();
        account.setCode(request.getCode().trim());
        account.setName(request.getName().trim());
        account.setAccountType(request.getAccountType().trim().toUpperCase());
        account.setNormalBalance(request.getNormalBalance().trim().toUpperCase());
        account.setActive(request.getActive() != null ? request.getActive() : true);
        account.setDescription(request.getDescription() != null ? request.getDescription().trim() : null);

        LedgerAccount saved = ledgerAccountRepository.save(account);
        return mapToResponse(saved);
    }

    public List<LedgerAccountResponse> getAllLedgerAccounts() {
        return ledgerAccountRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private LedgerAccountResponse mapToResponse(LedgerAccount account) {
        return LedgerAccountResponse.builder()
                .id(account.getId())
                .code(account.getCode())
                .name(account.getName())
                .accountType(account.getAccountType())
                .normalBalance(account.getNormalBalance())
                .active(account.getActive())
                .description(account.getDescription())
                .build();
    }
}