INSERT INTO languages (language_name, language_code) VALUES ('English', 'EN');
INSERT INTO languages (language_name, language_code) VALUES ('Serbian', 'SRB');
INSERT INTO languages (language_name, language_code) VALUES ('German', 'DE');

INSERT INTO guides (first_name, last_name, bio, rating)
VALUES ('Marko', 'Markovic', 'Experienced mountain guide with 10 years in the field.', 4.9);

INSERT INTO certifications (guide_id, name, issuing_body, expiring_date)
VALUES (1, 'Rescue Diver', 'PADI', '2028-12-31');