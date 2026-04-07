package net.ikwa.financialledger.payment.service;

import net.ikwa.financialledger.audit.service.AuditLogService;
import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.invoice.Invoice;
import net.ikwa.financialledger.invoice.repository.InvoiceRepository;
import net.ikwa.financialledger.ledger.journal.entity.service.JournalPostingService;
import net.ikwa.financialledger.payment.dto.CapturePaymentRequest;
import net.ikwa.financialledger.payment.dto.response.PaymentResponse;
import net.ikwa.financialledger.payment.Payment;
import net.ikwa.financialledger.payment.idempotency.entity.IdempotencyRecord;
import net.ikwa.financialledger.payment.idempotency.repository.IdempotencyRecordRepository;
import net.ikwa.financialledger.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final JournalPostingService journalPostingService;
    private final AuditLogService auditLogService;
    private final IdempotencyRecordRepository idempotencyRecordRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          InvoiceRepository invoiceRepository,
                          JournalPostingService journalPostingService,
                          AuditLogService auditLogService,
                          IdempotencyRecordRepository idempotencyRecordRepository) {
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
        this.journalPostingService = journalPostingService;
        this.auditLogService = auditLogService;
        this.idempotencyRecordRepository = idempotencyRecordRepository;
    }

    @Transactional
    public PaymentResponse capturePayment(String idempotencyKey, CapturePaymentRequest request) {
        if (idempotencyKey != null && !idempotencyKey.isBlank()) {
            IdempotencyRecord existingRecord = idempotencyRecordRepository.findByIdempotencyKey(idempotencyKey.trim()).orElse(null);
            if (existingRecord != null) {
                Payment existingPayment = paymentRepository.findById(existingRecord.getResourceId())
                        .orElseThrow(() -> new BadRequestException("Stored idempotent payment not found"));
                return mapToResponse(existingPayment);
            }
        }

        String paymentReference = request.getPaymentReference().trim();
        String gatewayReference = request.getGatewayReference() != null ? request.getGatewayReference().trim() : null;
        BigDecimal amount = request.getAmount().setScale(2, RoundingMode.HALF_UP);

        if (paymentRepository.findByPaymentReference(paymentReference).isPresent()) {
            throw new BadRequestException("Payment reference already exists");
        }

        if (gatewayReference != null && !gatewayReference.isBlank()
                && paymentRepository.findByGatewayReference(gatewayReference).isPresent()) {
            throw new BadRequestException("Gateway reference already exists");
        }

        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() -> new BadRequestException("Invoice not found"));

        BigDecimal remaining = invoice.getTotalAmount().subtract(invoice.getPaidAmount());

        if (amount.compareTo(remaining) > 0) {
            throw new BadRequestException("Payment amount is greater than invoice balance");
        }

        Payment payment = new Payment();
        payment.setPaymentReference(paymentReference);
        payment.setGatewayReference((gatewayReference == null || gatewayReference.isBlank()) ? null : gatewayReference);
        payment.setGatewayName(request.getGatewayName().trim());
        payment.setInvoice(invoice);
        payment.setAmount(amount);
        payment.setCurrency(request.getCurrency().trim().toUpperCase());
        payment.setStatus("CAPTURED");
        payment.setPaymentDate(OffsetDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        BigDecimal newPaidAmount = invoice.getPaidAmount().add(amount).setScale(2, RoundingMode.HALF_UP);
        invoice.setPaidAmount(newPaidAmount);

        if (newPaidAmount.compareTo(invoice.getTotalAmount()) == 0) {
            invoice.setStatus("PAID");
        } else {
            invoice.setStatus("PARTIALLY_PAID");
        }

        invoiceRepository.save(invoice);

        journalPostingService.postPaymentEntry(savedPayment);

        auditLogService.log(
                "CAPTURE_PAYMENT",
                "PAYMENT",
                savedPayment.getId(),
                "SYSTEM",
                "Captured payment " + savedPayment.getPaymentReference() + " for invoice " + invoice.getInvoiceNumber()
        );

        if (idempotencyKey != null && !idempotencyKey.isBlank()) {
            IdempotencyRecord record = new IdempotencyRecord();
            record.setIdempotencyKey(idempotencyKey.trim());
            record.setStatus("COMPLETED");
            record.setResourceId(savedPayment.getId());
            record.setResourceType("PAYMENT");
            idempotencyRecordRepository.save(record);
        }

        return mapToResponse(savedPayment);
    }

    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Payment not found"));
        return mapToResponse(payment);
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .paymentReference(payment.getPaymentReference())
                .gatewayReference(payment.getGatewayReference())
                .gatewayName(payment.getGatewayName())
                .invoiceId(payment.getInvoice().getId())
                .invoiceNumber(payment.getInvoice().getInvoiceNumber())
                .amount(payment.getAmount().toPlainString())
                .currency(payment.getCurrency())
                .status(payment.getStatus())
                .paymentDate(payment.getPaymentDate().toString())
                .build();
    }
}