-- Brisanje podataka (redosled je bitan zbog stranih ključeva)
DELETE FROM user_roles;
DELETE FROM users;
DELETE FROM roles;

-- Resetovanje auto-increment brojača za MySQL
ALTER TABLE roles AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;

-- Insertovanje rolova
INSERT INTO roles (id, role) VALUES (1, 'ROLE_ADMIN');
INSERT INTO roles (id, role) VALUES (2, 'ROLE_GUEST');
INSERT INTO roles (id, role) VALUES (3, 'ROLE_GUIDE');
INSERT INTO roles (id, role) VALUES (4, 'ROLE_HOST');
INSERT INTO roles (id, role) VALUES (5, 'ROLE_SUPPORT');

-- Insertovanje test korisnika
INSERT INTO users (id, username, api_key)
VALUES (1, 'admin', 'RAF-ADMIN-1744320000-abc123def456-admin');

INSERT INTO users (id, username, api_key)
VALUES (2, 'guest1', 'RAF-GUEST-1744320000-ghi789jkl012-guest');

INSERT INTO users (id, username, api_key)
VALUES (3, 'guide1', 'RAF-GUIDE-1744320000-mno345pqr678-guide');

-- Dodela uloga korisnicima
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);
INSERT INTO user_roles (user_id, role_id) VALUES (3, 3);
INSERT INTO user_roles (user_id, role_id) VALUES (1, 4);
INSERT INTO user_roles (user_id, role_id) VALUES (1, 5);

-- Postavljanje sledeće vrednosti za auto_increment (da ne krene od 1 i baci Duplicate Key)
ALTER TABLE roles AUTO_INCREMENT = 6;
ALTER TABLE users AUTO_INCREMENT = 4;