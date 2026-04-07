package net.ikwa.financialledger.ledger.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateLedgerAccountRequest {

    @NotBlank(message = "Code is required")
    @Size(max = 30, message = "Code must not be more than 30 characters")
    private String code;

    @NotBlank(message = "Name is required")
    @Size(max = 120, message = "Name must not be more than 120 characters")
    private String name;

    @NotBlank(message = "Account type is required")
    @Size(max = 30, message = "Account type must not be more than 30 characters")
    private String accountType;

    @NotBlank(message = "Normal balance is required")
    @Size(max = 10, message = "Normal balance must not be more than 10 characters")
    private String normalBalance;

    private Boolean active = true;

    @Size(max = 255, message = "Description must not be more than 255 characters")
    private String description;
}