CREATE TABLE IF NOT EXISTS reconciliation_batch (
    id BIGSERIAL PRIMARY KEY,
    batch_name VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS transaction_record (
    id BIGSERIAL PRIMARY KEY,
    batch_id BIGINT NOT NULL REFERENCES reconciliation_batch(id) ON DELETE CASCADE,
    source_type VARCHAR(32) NOT NULL CHECK (source_type IN ('BANK', 'PAYMENT')),
    payload JSONB NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS reconciliation_rule (
    id BIGSERIAL PRIMARY KEY,
    batch_id BIGINT NOT NULL REFERENCES reconciliation_batch(id) ON DELETE CASCADE,
    rule_type VARCHAR(64) NOT NULL CHECK (rule_type IN ('AMOUNT_MATCH', 'REFERENCE_MATCH', 'TIMESTAMP_TOLERANCE', 'CUSTOM_FIELD_MAPPING')),
    rule_config JSONB NOT NULL
);

CREATE TABLE IF NOT EXISTS reconciliation_result (
    id BIGSERIAL PRIMARY KEY,
    batch_id BIGINT NOT NULL REFERENCES reconciliation_batch(id) ON DELETE CASCADE,
    bank_transaction_id BIGINT REFERENCES transaction_record(id) ON DELETE SET NULL,
    payment_transaction_id BIGINT REFERENCES transaction_record(id) ON DELETE SET NULL,
    status VARCHAR(32) NOT NULL CHECK (status IN ('MATCHED', 'UNMATCHED_BANK', 'UNMATCHED_PAYMENT')),
    reason TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS merchant_settlement (
    id BIGSERIAL PRIMARY KEY,
    merchant_id VARCHAR(128) NOT NULL,
    amount NUMERIC(18,2) NOT NULL,
    batch_id BIGINT NOT NULL REFERENCES reconciliation_batch(id) ON DELETE CASCADE,
    status VARCHAR(32) NOT NULL CHECK (status IN ('READY', 'PENDING', 'SETTLED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_tx_batch_source ON transaction_record(batch_id, source_type);
CREATE INDEX IF NOT EXISTS idx_rule_batch ON reconciliation_rule(batch_id);
CREATE INDEX IF NOT EXISTS idx_result_batch_status ON reconciliation_result(batch_id, status);
CREATE INDEX IF NOT EXISTS idx_settlement_batch ON merchant_settlement(batch_id);
