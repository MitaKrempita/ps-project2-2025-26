INSERT INTO adventure_categories (name, description) VALUES ('Hiking', 'Walking in nature');
INSERT INTO adventure_categories (name, description) VALUES ('Water Sports', 'Activities on rivers and lakes');

INSERT INTO adventures (category_id, title, description, difficulty_level, base_price, guide_id)
VALUES (1, 'Tara Mountain Trek', 'Beautiful 3-day hiking tour', 'Medium', 150.0, 1);

INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (1, 'Hiking Boots', true);
INSERT INTO gear_requirements (adventure_id, item_name, is_mandatory) VALUES (1, 'Backpack 30L', true);

INSERT INTO time_slots (adventure_id, start_time, end_time, max_participants, current_occupancy)
VALUES (1, '2026-06-01 08:00:00', '2026-06-03 18:00:00', 12, 0);

INSERT INTO adventure_reviews (adventure_id, rating, comment, created_at)
VALUES (1, 5, 'Amazing experience!', CURRENT_TIMESTAMP);