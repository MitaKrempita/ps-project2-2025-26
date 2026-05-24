INSERT INTO workers (id, first_name, last_name, phone, speciality) VALUES (1, 'Marko', 'Petrovic', '+381641234567', 'ELEKTRICAR') ON CONFLICT (id) DO NOTHING;
INSERT INTO workers (id, first_name, last_name, phone, speciality) VALUES (2, 'Jelena', 'Nikolic', '+381659876543', 'HIGIJENICAR') ON CONFLICT (id) DO NOTHING;
INSERT INTO workers (id, first_name, last_name, phone, speciality) VALUES (3, 'Stefan', 'Jovanovic', '+381621112233', 'VODOINSTALATER') ON CONFLICT (id) DO NOTHING;

INSERT INTO maintenance_tasks (id, name, description, estimated_duration) VALUES (1, 'Generalno ciscenje', 'Kompletno ciscenje smestajne jedinice', 120) ON CONFLICT (id) DO NOTHING;
INSERT INTO maintenance_tasks (id, name, description, estimated_duration) VALUES (2, 'Popravka klime', 'Servisiranje i popravka klima uredjaja', 90) ON CONFLICT (id) DO NOTHING;
INSERT INTO maintenance_tasks (id, name, description, estimated_duration) VALUES (3, 'Provera elektroinstalacija', 'Kontrola elektricnih instalacija i osiguraca', 60) ON CONFLICT (id) DO NOTHING;

INSERT INTO work_orders (id, unit_id, worker_id, task_id, status, scheduled_for, completion_date) VALUES (1, 1, 2, 1, 'COMPLETED', '2026-03-10 09:00:00', '2026-03-10') ON CONFLICT (id) DO NOTHING;
INSERT INTO work_orders (id, unit_id, worker_id, task_id, status, scheduled_for, completion_date) VALUES (2, 2, 1, 2, 'IN_PROGRESS', '2026-04-12 11:30:00', NULL) ON CONFLICT (id) DO NOTHING;
INSERT INTO work_orders (id, unit_id, worker_id, task_id, status, scheduled_for, completion_date) VALUES (3, 1, 3, 3, 'PENDING', '2026-04-20 08:00:00', NULL) ON CONFLICT (id) DO NOTHING;

INSERT INTO maintenance_logs (id, unit_id, work_order_id, description, completed_at) VALUES (1, 1, 1, 'Zavrsen zadatak: Generalno ciscenje', '2026-03-10 14:30:00') ON CONFLICT (id) DO NOTHING;

ALTER TABLE workers ALTER COLUMN id RESTART WITH 100;
ALTER TABLE maintenance_tasks ALTER COLUMN id RESTART WITH 100;
ALTER TABLE work_orders ALTER COLUMN id RESTART WITH 100;
ALTER TABLE maintenance_logs ALTER COLUMN id RESTART WITH 100;
