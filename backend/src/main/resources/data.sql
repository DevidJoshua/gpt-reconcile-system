INSERT INTO reconciliation_batch (id, batch_name, created_at)
VALUES (1001, 'SEED_BATCH_MARCH_2026', NOW())
ON CONFLICT (id) DO NOTHING;

INSERT INTO transaction_record (id, batch_id, source_type, payload, created_at)
VALUES
    (2001, 1001, 'BANK', '{"bankReference":"BNK123","amount":100000,"timestamp":"2026-03-10T10:20:30Z","description":"QRIS PAYMENT","accountNumber":"123456"}'::jsonb, NOW()),
    (2002, 1001, 'BANK', '{"bankReference":"BNK124","amount":150000,"timestamp":"2026-03-10T10:21:00Z","description":"QRIS PAYMENT","accountNumber":"123456"}'::jsonb, NOW()),
    (2003, 1001, 'BANK', '{"bankReference":"BNK125","amount":80000,"timestamp":"2026-03-10T10:21:30Z","description":"TRANSFER","accountNumber":"654321"}'::jsonb, NOW()),
    (3001, 1001, 'PAYMENT', '{"transactionId":"BNK123","merchantId":"M001","amount":100000,"timestamp":"2026-03-10T10:20:31Z","status":"SUCCESS","destinationAccount":"123456"}'::jsonb, NOW()),
    (3002, 1001, 'PAYMENT', '{"transactionId":"BNK124","merchantId":"M002","amount":150000,"timestamp":"2026-03-10T10:21:05Z","status":"SUCCESS","destinationAccount":"123456"}'::jsonb, NOW()),
    (3003, 1001, 'PAYMENT', '{"transactionId":"PAY777","merchantId":"M003","amount":50000,"timestamp":"2026-03-10T10:22:00Z","status":"SUCCESS","destinationAccount":"999999"}'::jsonb, NOW())
ON CONFLICT (id) DO NOTHING;

INSERT INTO reconciliation_rule (id, batch_id, rule_type, rule_config)
VALUES
    (4001, 1001, 'AMOUNT_MATCH', '{"type":"AMOUNT_MATCH","bankField":"amount","paymentField":"amount"}'::jsonb),
    (4002, 1001, 'REFERENCE_MATCH', '{"type":"REFERENCE_MATCH","bankField":"bankReference","paymentField":"transactionId"}'::jsonb),
    (4003, 1001, 'TIMESTAMP_TOLERANCE', '{"type":"TIMESTAMP_TOLERANCE","bankField":"timestamp","paymentField":"timestamp","toleranceSeconds":30}'::jsonb),
    (4004, 1001, 'CUSTOM_FIELD_MAPPING', '{"type":"CUSTOM_FIELD_MAPPING","bankField":"accountNumber","paymentField":"destinationAccount"}'::jsonb)
ON CONFLICT (id) DO NOTHING;

SELECT setval('reconciliation_batch_id_seq', GREATEST((SELECT MAX(id) FROM reconciliation_batch), 1), true);
SELECT setval('transaction_record_id_seq', GREATEST((SELECT MAX(id) FROM transaction_record), 1), true);
SELECT setval('reconciliation_rule_id_seq', GREATEST((SELECT MAX(id) FROM reconciliation_rule), 1), true);
SELECT setval('reconciliation_result_id_seq', GREATEST((SELECT MAX(id) FROM reconciliation_result), 1), true);
SELECT setval('merchant_settlement_id_seq', GREATEST((SELECT MAX(id) FROM merchant_settlement), 1), true);
