package net.ikwa.financialledger.ledger.journal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class TrialBalanceResponse {

    private LocalDate asOfDate;
    private List<TrialBalanceRowResponse> rows;
    private BigDecimal totalDebit;
    private BigDecimal totalCredit;
    private boolean balanced;
}
