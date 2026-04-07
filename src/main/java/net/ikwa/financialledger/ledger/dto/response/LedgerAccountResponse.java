package net.ikwa.financialledger.ledger.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class LedgerAccountResponse {

    private Long id;
    private String code;
    private String name;
    private String accountType;
    private String normalBalance;
    private Boolean active;
    private String description;
}