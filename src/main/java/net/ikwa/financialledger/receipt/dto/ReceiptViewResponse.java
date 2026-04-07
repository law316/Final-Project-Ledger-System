package net.ikwa.financialledger.receipt.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ReceiptViewResponse {
    private Long paymentId;
    private String paymentReference;
    private String invoiceNumber;
    private String studentName;
    private String feeCategory;
    private String amount;
    private String currency;
    private String paymentDate;
    private String status;
}