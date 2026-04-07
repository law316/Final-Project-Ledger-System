package net.ikwa.financialledger.payment;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import net.ikwa.financialledger.common.entity.BaseEntity;
import net.ikwa.financialledger.invoice.Invoice;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(
        name = "payments",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_payment_reference", columnNames = "payment_reference"),
                @UniqueConstraint(name = "uk_gateway_reference", columnNames = "gateway_reference")
        }
)
public class Payment extends BaseEntity {

    @Column(name = "payment_reference", nullable = false, length = 80)
    private String paymentReference;

    @Column(name = "gateway_reference", length = 120)
    private String gatewayReference;

    @Column(name = "gateway_name", nullable = false, length = 50)
    private String gatewayName;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount = BigDecimal.ZERO;

    @Column(nullable = false, length = 3)
    private String currency = "NGN";

    @Column(nullable = false, length = 30)
    private String status;

    @Column(name = "payment_date", nullable = false)
    private OffsetDateTime paymentDate;
}