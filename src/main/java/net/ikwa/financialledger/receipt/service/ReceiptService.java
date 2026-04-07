package net.ikwa.financialledger.receipt.service;

import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.payment.Payment;
import net.ikwa.financialledger.payment.repository.PaymentRepository;
import net.ikwa.financialledger.receipt.dto.ReceiptViewResponse;
import org.springframework.stereotype.Service;

@Service
public class ReceiptService {

    private final PaymentRepository paymentRepository;

    public ReceiptService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public ReceiptViewResponse getReceiptData(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new BadRequestException("Payment not found"));

        if (!"CAPTURED".equalsIgnoreCase(payment.getStatus())) {
            throw new BadRequestException("Receipt can only be generated for captured payments");
        }

        return new ReceiptViewResponse(
                payment.getId(),
                payment.getPaymentReference(),
                payment.getInvoice().getInvoiceNumber(),
                payment.getInvoice().getStudentName(),
                payment.getInvoice().getFeeCategory(),
                payment.getAmount().toPlainString(),
                payment.getCurrency(),
                payment.getPaymentDate().toString(),
                payment.getStatus()
        );
    }
}