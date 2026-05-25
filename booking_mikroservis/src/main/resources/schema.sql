CREATE TABLE IF NOT EXISTS guests (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    email VARCHAR(255) UNIQUE,
    telefon VARCHAR(255) UNIQUE
);

CREATE TABLE IF NOT EXISTS cancellation_policies (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    policy_name VARCHAR(255),
    refund_percentage INTEGER
);

CREATE TABLE IF NOT EXISTS bookings (
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    unit_id INTEGER NOT NULL,
    guest_id INTEGER NOT NULL,
    policy_id INTEGER,
    start_date TIMESTAMP,
    end_date TIMESTAMP,
    total_price DOUBLE,
    status VARCHAR(255),
    CONSTRAINT fk_booking_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_booking_policy FOREIGN KEY (policy_id) REFERENCES cancellation_policies(id)
);
CREATE TABLE IF NOT EXISTS add_on_items(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    booking_id INTEGER NOT NULL,
    service_name VARCHAR(255),
    price DOUBLE,
    CONSTRAINT fk_add_booking FOREIGN KEY(booking_id) REFERENCES bookings(id)
);
CREATE TABLE IF NOT EXISTS booking_status_logs(
  id INTEGER AUTO_INCREMENT PRIMARY KEY,
  booking_id INTEGER NOT NULL,
  old_status VARCHAR(255),
  new_status VARCHAR(255),
  changed_at TIMESTAMP,
  CONSTRAINT fk_log_booking FOREIGN KEY(booking_id) REFERENCES bookings(id)
);
