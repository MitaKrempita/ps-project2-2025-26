INSERT INTO guests (first_name, last_name, email, telefon) VALUES
    ('Marko', 'Markovic', 'marko@example.com', '+38160123456'),
    ('Ana', 'Anjkovic', 'ana@example.com', '+38160654321');

INSERT INTO cancellation_policies (policy_name, refund_percentage) VALUES
    ('Free 48h', 99),
    ('Standard 24h', 50);

INSERT INTO bookings (unit_id, guest_id, policy_id, start_date, end_date, total_price, status) VALUES
    (101, 1, 1, '2026-03-20 14:00:00', '2026-03-23 11:00:00', 180.00, 'CONFIRMED'),
    (102, 2, 2, '2026-04-02 14:00:00', '2026-04-05 11:00:00', 240.00, 'PENDING');
INSERT INTO add_on_items (booking_id,service_name,price) VALUES
    (1,'Dodatan Krevet',250.00),
    (2,'Opremljen Frizider',150.50);
INSERT INTO booking_status_logs (booking_id,old_status,new_status,changed_at) VALUES
    (1,'PENDING','CONFIRMED','2026-03-20 14:00:00'),
    (2,'PENDING','DENIED','2026-03-21 12:00:00');
