package net.ikwa.financialledger.ledger;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import net.ikwa.financialledger.common.entity.BaseEntity;

@Getter
@Setter
@Entity
@Table(
        name = "ledger_accounts",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_ledger_account_code", columnNames = "code"),
                @UniqueConstraint(name = "uk_ledger_account_name", columnNames = "name")
        }
)
public class LedgerAccount extends BaseEntity {

    @Column(nullable = false, length = 30)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "account_type", nullable = false, length = 30)
    private String accountType;

    @Column(name = "normal_balance", nullable = false, length = 10)
    private String normalBalance;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(length = 255)
    private String description;
}