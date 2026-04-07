package net.ikwa.financialledger.payment.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CapturePaymentRequest {

    @NotBlank(message = "Payment reference is required")
    @Size(max = 80, message = "Payment reference must not be more than 80 characters")
    private String paymentReference;

    @Size(max = 120, message = "Gateway reference must not be more than 120 characters")
    private String gatewayReference;

    @NotBlank(message = "Gateway name is required")
    @Size(max = 50, message = "Gateway name must not be more than 50 characters")
    private String gatewayName;

    @NotNull(message = "Invoice ID is required")
    private Long invoiceId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotBlank(message = "Currency is required")
    @Size(max = 3, message = "Currency must not be more than 3 characters")
    private String currency;
}