package net.ikwa.financialledger.invoice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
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