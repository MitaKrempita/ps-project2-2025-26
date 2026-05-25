CREATE TABLE IF NOT EXISTS invoices(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    booking_id INTEGER,
    tax_rate_id INTEGER,
    subtotal DOUBLE,
    total_amount DOUBLE,
    status VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS transactions(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    invoice_id INTEGER,
    payment_method_id INTEGER,
    amount DOUBLE,
    transaction_date TIMESTAMP
);
CREATE TABLE IF NOT EXISTS tax_rates(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    tax_name VARCHAR(255),
    percentage DOUBLE
);
CREATE TABLE IF NOT EXISTS payment_methods(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    method_name VARCHAR(255),
    is_active BOOLEAN NOT NULL
);
