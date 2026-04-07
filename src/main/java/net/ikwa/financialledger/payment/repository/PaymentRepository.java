package net.ikwa.financialledger.payment.repository;

import net.ikwa.financialledger.payment.Payment;
import net.ikwa.financialledger.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByPaymentReference(String paymentReference);
    Optional<Payment> findByGatewayReference(String gatewayReference);
}