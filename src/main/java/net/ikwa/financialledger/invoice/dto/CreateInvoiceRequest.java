package net.ikwa.financialledger.invoice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class CreateInvoiceRequest {

    @NotBlank(message = "Invoice number is required")
    @Size(max = 50, message = "Invoice number must not be more than 50 characters")
    private String invoiceNumber;

    @NotBlank(message = "Student ID is required")
    @Size(max = 100, message = "Student ID must not be more than 100 characters")
    private String studentId;

    @NotBlank(message = "Student name is required")
    @Size(max = 150, message = "Student name must not be more than 150 characters")
    private String studentName;

    @NotBlank(message = "Fee category is required")
    @Size(max = 100, message = "Fee category must not be more than 100 characters")
    private String feeCategory;

    @NotNull(message = "Invoice date is required")
    private LocalDate invoiceDate;

    @NotNull(message = "Due date is required")
    @FutureOrPresent(message = "Due date must be today or later")
    private LocalDate dueDate;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.01", message = "Total amount must be greater than zero")
    private BigDecimal totalAmount;
}