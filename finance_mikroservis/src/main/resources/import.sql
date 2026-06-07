INSERT INTO invoices(booking_id,tax_rate_id,subtotal,total_amount,status) VALUES
       (1,1,200.0,500.0,'AVAILABLE'),
       (2,2,100.5,200.6,'PENDING');
INSERT INTO transactions(invoice_id,payment_method_id,amount,transaction_date) VALUES
        (1, 1, 200.0, '2026-04-02 14:00:00'),
        (2, 2, 150.5, '2026-04-03 09:30:00');
INSERT INTO tax_rates(tax_name,percentage) VALUES
        ('Mastercard',3),
        ('Evropska Unija',10);
INSERT INTO payment_methods(method_name,is_active) VALUES
    ('cash', TRUE),
    ('card', TRUE),
    ('wire', TRUE),
    ('crypto', TRUE);