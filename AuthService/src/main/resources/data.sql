INSERT IGNORE INTO roles (id, role) VALUES (1, 'ROLE_ADMIN');
INSERT IGNORE INTO roles (id, role) VALUES (2, 'ROLE_GUEST');
INSERT IGNORE INTO roles (id, role) VALUES (3, 'ROLE_GUIDE');
INSERT IGNORE INTO roles (id, role) VALUES (4, 'ROLE_HOST');
INSERT IGNORE INTO roles (id, role) VALUES (5, 'ROLE_SUPPORT');

INSERT IGNORE INTO users (id, username, api_key)
VALUES (1, 'admin', 'RAF-ADMIN-1744320000-abc123def456-admin');

INSERT IGNORE INTO users (id, username, api_key)
VALUES (2, 'guest1', 'RAF-GUEST-1744320000-ghi789jkl012-guest');

INSERT IGNORE INTO users (id, username, api_key)
VALUES (3, 'guide1', 'RAF-GUIDE-1744320000-mno345pqr678-guide');

INSERT IGNORE INTO user_roles (user_id, role_id) VALUES (1, 1);
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES (2, 2);
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES (3, 3);
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES (1, 4);
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES (1, 5);
