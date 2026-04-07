package net.ikwa.financialledger.ledger.journal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class TrialBalanceRowResponse {

    private String accountCode;
    private String accountName;
    private BigDecimal debit;
    private BigDecimal credit;
}