package net.ikwa.financialledger.payment.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PaymentResponse {

    private Long id;
    private String paymentReference;
    private String gatewayReference;
    private String gatewayName;
    private Long invoiceId;
    private String invoiceNumber;
    private String amount;
    private String currency;
    private String status;
    private String paymentDate;
}