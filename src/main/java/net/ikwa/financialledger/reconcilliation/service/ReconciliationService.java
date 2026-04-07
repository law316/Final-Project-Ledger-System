package net.ikwa.financialledger.reconcilliation.service;

import net.ikwa.financialledger.common.exception.BadRequestException;
import net.ikwa.financialledger.payment.repository.PaymentRepository;
import net.ikwa.financialledger.reconcilliation.dto.ReconciliationImportRequest;
import net.ikwa.financialledger.reconciliation.entity.ReconciliationRecord;
import net.ikwa.financialledger.reconcilliation.repository.ReconciliationRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationService {

    private final ReconciliationRecordRepository reconciliationRecordRepository;
    private final PaymentRepository paymentRepository;

    public ReconciliationService(ReconciliationRecordRepository reconciliationRecordRepository,
                                 PaymentRepository paymentRepository) {
        this.reconciliationRecordRepository = reconciliationRecordRepository;
        this.paymentRepository = paymentRepository;
    }

    public ReconciliationRecord importRecord(ReconciliationImportRequest request) {
        if (reconciliationRecordRepository.findByExternalReference(request.getExternalReference().trim()).isPresent()) {
            throw new BadRequestException("External reference already imported");
        }

        ReconciliationRecord record = new ReconciliationRecord();
        record.setExternalReference(request.getExternalReference().trim());
        record.setAmount(request.getAmount());
        record.setTransactionDate(request.getTransactionDate());
        record.setSourceType(request.getSourceType().trim().toUpperCase());

        boolean matched = paymentRepository.findByGatewayReference(request.getExternalReference().trim()).isPresent()
                || paymentRepository.findByPaymentReference(request.getExternalReference().trim()).isPresent();

        if (matched) {
            record.setStatus("MATCHED");
            record.setRemark("Matched to payment");
        } else {
            record.setStatus("UNMATCHED");
            record.setRemark("No payment matched; move to suspense review");
        }

        return reconciliationRecordRepository.save(record);
    }
}