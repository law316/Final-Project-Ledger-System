package net.ikwa.financialledger.ledger.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class InvoiceResponse {

    private Long id;
    private String invoiceNumber;
    private String studentId;
    private String studentName;
    private String feeCategory;
    private String invoiceDate;
    private String dueDate;
    private String totalAmount;
    private String paidAmount;
    private String status;
}