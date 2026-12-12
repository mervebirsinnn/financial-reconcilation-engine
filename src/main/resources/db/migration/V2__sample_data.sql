INSERT INTO bank_transaction
(transaction_id, amount, currency, transaction_time, status)
VALUES
('TX-1001', 1000.00, 'TRY', CURRENT_TIMESTAMP, 'COMPLETED'),
('TX-1002', 500.00, 'TRY', CURRENT_TIMESTAMP, 'COMPLETED'),
('TX-1003', 750.00, 'TRY', CURRENT_TIMESTAMP, 'COMPLETED'),
('TX-1004', 200.00, 'USD', CURRENT_TIMESTAMP, 'COMPLETED');

INSERT INTO external_transaction
(transaction_id, amount, currency)
VALUES
('TX-1001', 1000.00, 'TRY'),
('TX-1002', 450.00, 'TRY'),
('TX-1004', 200.00, 'EUR');