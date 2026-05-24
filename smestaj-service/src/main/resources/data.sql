INSERT INTO addresses (id, city, zip_code, street_address) VALUES (1, 'Novi Sad', '21000', 'Fruska Gora bb') ON CONFLICT (id) DO NOTHING;
INSERT INTO addresses (id, city, zip_code, street_address) VALUES (2, 'Zlatibor', '31315', 'Jezero 12') ON CONFLICT (id) DO NOTHING;
INSERT INTO addresses (id, city, zip_code, street_address) VALUES (3, 'Tara', '31250', 'Kaludjerske bare 5') ON CONFLICT (id) DO NOTHING;

INSERT INTO facilities (id, name, extra_cost) VALUES (1, 'Wi-Fi', 0.0) ON CONFLICT (id) DO NOTHING;
INSERT INTO facilities (id, name, extra_cost) VALUES (2, 'Parking', 5.0) ON CONFLICT (id) DO NOTHING;
INSERT INTO facilities (id, name, extra_cost) VALUES (3, 'Bazen', 15.0) ON CONFLICT (id) DO NOTHING;
INSERT INTO facilities (id, name, extra_cost) VALUES (4, 'Kamin', 8.0) ON CONFLICT (id) DO NOTHING;
INSERT INTO facilities (id, name, extra_cost) VALUES (5, 'Punjac za EV', 10.0) ON CONFLICT (id) DO NOTHING;

INSERT INTO units (id, name, unit_type, base_price_per_night, address_id) VALUES (1, 'Eko-kuca Fruska Gora', 'CABIN', 45.0, 1) ON CONFLICT (id) DO NOTHING;
INSERT INTO units (id, name, unit_type, base_price_per_night, address_id) VALUES (2, 'Apartman Zlatibor Centar', 'APARTMENT', 60.0, 2) ON CONFLICT (id) DO NOTHING;
INSERT INTO units (id, name, unit_type, base_price_per_night, address_id) VALUES (3, 'Glamping sator Tara', 'TENT', 30.0, 3) ON CONFLICT (id) DO NOTHING;

INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 1) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 4) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (1, 5) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (2, 1) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (2, 2) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (2, 3) ON CONFLICT DO NOTHING;
INSERT INTO unit_facilities (unit_id, facility_id) VALUES (3, 1) ON CONFLICT DO NOTHING;

INSERT INTO price_tiers (id, unit_id, name, multiplier, start_date, end_date) VALUES (1, 1, 'Letnja sezona', 1.5, '2026-06-01', '2026-08-31') ON CONFLICT (id) DO NOTHING;
INSERT INTO price_tiers (id, unit_id, name, multiplier, start_date, end_date) VALUES (2, 1, 'Zimska sezona', 1.3, '2026-12-01', '2027-02-28') ON CONFLICT (id) DO NOTHING;
INSERT INTO price_tiers (id, unit_id, name, multiplier, start_date, end_date) VALUES (3, 2, 'Nova godina', 2.0, '2026-12-28', '2027-01-03') ON CONFLICT (id) DO NOTHING;

INSERT INTO availability_calendar (id, unit_id, start_date, end_date, reason) VALUES (1, 1, '2026-04-20', '2026-04-22', 'Odrzavanje') ON CONFLICT (id) DO NOTHING;
INSERT INTO availability_calendar (id, unit_id, start_date, end_date, reason) VALUES (2, 2, '2026-05-01', '2026-05-05', 'Rezervacija') ON CONFLICT (id) DO NOTHING;

ALTER TABLE addresses ALTER COLUMN id RESTART WITH 100;
ALTER TABLE facilities ALTER COLUMN id RESTART WITH 100;
ALTER TABLE units ALTER COLUMN id RESTART WITH 100;
ALTER TABLE price_tiers ALTER COLUMN id RESTART WITH 100;
ALTER TABLE availability_calendar ALTER COLUMN id RESTART WITH 100;
