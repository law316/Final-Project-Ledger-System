CREATE TABLE IF NOT EXISTS ledger_accounts (
                                               id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                               created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    code VARCHAR(30) NOT NULL,
    name VARCHAR(120) NOT NULL,
    account_type VARCHAR(30) NOT NULL,
    normal_balance VARCHAR(10) NOT NULL,
    active BIT NOT NULL,
    description VARCHAR(255),
    CONSTRAINT uk_ledger_account_code UNIQUE (code),
    CONSTRAINT uk_ledger_account_name UNIQUE (name)
    );

CREATE TABLE IF NOT EXISTS invoices (
                                        id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                        created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    invoice_number VARCHAR(50) NOT NULL,
    student_id VARCHAR(100) NOT NULL,
    student_name VARCHAR(150) NOT NULL,
    fee_category VARCHAR(100) NOT NULL,
    invoice_date DATE NOT NULL,
    due_date DATE NOT NULL,
    total_amount DECIMAL(19,2) NOT NULL,
    paid_amount DECIMAL(19,2) NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT uk_invoice_number UNIQUE (invoice_number)
    );

CREATE TABLE IF NOT EXISTS payments (
                                        id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                        created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    payment_reference VARCHAR(80) NOT NULL,
    gateway_reference VARCHAR(120),
    gateway_name VARCHAR(50) NOT NULL,
    invoice_id BIGINT NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    status VARCHAR(30) NOT NULL,
    payment_date DATETIME(6) NOT NULL,
    CONSTRAINT uk_payment_reference UNIQUE (payment_reference),
    CONSTRAINT uk_gateway_reference UNIQUE (gateway_reference),
    CONSTRAINT fk_payment_invoice FOREIGN KEY (invoice_id) REFERENCES invoices(id)
    );

CREATE TABLE IF NOT EXISTS journal_entries (
                                               id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                               created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    posting_date DATE NOT NULL,
    reference VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    source_type VARCHAR(50) NOT NULL,
    source_id BIGINT NOT NULL,
    CONSTRAINT uk_journal_entry_reference UNIQUE (reference)
    );

CREATE TABLE IF NOT EXISTS journal_lines (
                                             id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                             created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    journal_entry_id BIGINT NOT NULL,
    ledger_account_id BIGINT NOT NULL,
    debit DECIMAL(19,2) NOT NULL,
    credit DECIMAL(19,2) NOT NULL,
    line_description VARCHAR(255),
    CONSTRAINT fk_journal_line_entry FOREIGN KEY (journal_entry_id) REFERENCES journal_entries(id),
    CONSTRAINT fk_journal_line_account FOREIGN KEY (ledger_account_id) REFERENCES ledger_accounts(id)
    );

CREATE TABLE IF NOT EXISTS audit_logs (
                                          id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                          created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(100) NOT NULL,
    entity_id BIGINT NOT NULL,
    actor VARCHAR(150) NOT NULL,
    details VARCHAR(255)
    );

CREATE TABLE IF NOT EXISTS idempotency_records (
                                                   id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                                   created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    idempotency_key VARCHAR(150) NOT NULL,
    status VARCHAR(20) NOT NULL,
    resource_id BIGINT NOT NULL,
    resource_type VARCHAR(50) NOT NULL,
    CONSTRAINT uk_idempotency_key UNIQUE (idempotency_key)
    );

CREATE TABLE IF NOT EXISTS reconciliation_records (
                                                      id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                                      created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    external_reference VARCHAR(100) NOT NULL,
    amount DECIMAL(19,2) NOT NULL,
    transaction_date DATE NOT NULL,
    source_type VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL,
    remark VARCHAR(255)
    );