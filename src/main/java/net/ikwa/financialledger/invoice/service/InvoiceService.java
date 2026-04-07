package net.ikwa.financialledger.invoice.service;

import net.ikwa.financialledger.audit.service.AuditLogService;
import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.invoice.dto.CreateInvoiceRequest;
import net.ikwa.financialledger.invoice.dto.response.InvoiceResponse;
import net.ikwa.financialledger.invoice.Invoice;
import net.ikwa.financialledger.invoice.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final AuditLogService auditLogService;

    public InvoiceService(InvoiceRepository invoiceRepository,
                          AuditLogService auditLogService) {
        this.invoiceRepository = invoiceRepository;
        this.auditLogService = auditLogService;
    }

    public InvoiceResponse createInvoice(CreateInvoiceRequest request) {
        String invoiceNumber = request.getInvoiceNumber().trim();

        if (invoiceRepository.findByInvoiceNumber(invoiceNumber).isPresent()) {
            throw new BadRequestException("Invoice number already exists");
        }

        if (request.getDueDate().isBefore(request.getInvoiceDate())) {
            throw new BadRequestException("Due date cannot be before invoice date");
        }

        Invoice invoice = new Invoice();
        invoice.setInvoiceNumber(invoiceNumber);
        invoice.setStudentId(request.getStudentId().trim());
        invoice.setStudentName(request.getStudentName().trim());
        invoice.setFeeCategory(request.getFeeCategory().trim());
        invoice.setInvoiceDate(request.getInvoiceDate());
        invoice.setDueDate(request.getDueDate());
        invoice.setTotalAmount(request.getTotalAmount().setScale(2, RoundingMode.HALF_UP));
        invoice.setPaidAmount(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        invoice.setStatus("ISSUED");

        Invoice savedInvoice = invoiceRepository.save(invoice);

        auditLogService.log(
                "CREATE_INVOICE",
                "INVOICE",
                savedInvoice.getId(),
                "SYSTEM",
                "Created invoice " + savedInvoice.getInvoiceNumber()
        );

        return mapToResponse(savedInvoice);
    }

    public List<InvoiceResponse> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public InvoiceResponse getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Invoice not found"));
        return mapToResponse(invoice);
    }

    private InvoiceResponse mapToResponse(Invoice invoice) {
        return InvoiceResponse.builder()
                .id(invoice.getId())
                .invoiceNumber(invoice.getInvoiceNumber())
                .studentId(invoice.getStudentId())
                .studentName(invoice.getStudentName())
                .feeCategory(invoice.getFeeCategory())
                .invoiceDate(invoice.getInvoiceDate().toString())
                .dueDate(invoice.getDueDate().toString())
                .totalAmount(invoice.getTotalAmount().toPlainString())
                .paidAmount(invoice.getPaidAmount().toPlainString())
                .status(invoice.getStatus())
                .build();
    }
}