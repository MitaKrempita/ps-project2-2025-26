CREATE DATABASE IF NOT EXISTS authdb;
CREATE DATABASE IF NOT EXISTS bookingsdb;
CREATE DATABASE IF NOT EXISTS financesdb;
CREATE DATABASE IF NOT EXISTS travel_db;

CREATE USER IF NOT EXISTS 'auth_user'@'%' IDENTIFIED BY 'auth_pass';
CREATE USER IF NOT EXISTS 'bookings_user'@'%' IDENTIFIED BY 'bookings_pass';
CREATE USER IF NOT EXISTS 'finances_user'@'%' IDENTIFIED BY 'finances_pass';

GRANT ALL PRIVILEGES ON authdb.* TO 'auth_user'@'%';
GRANT ALL PRIVILEGES ON bookingsdb.* TO 'bookings_user'@'%';
GRANT ALL PRIVILEGES ON financesdb.* TO 'finances_user'@'%';

FLUSH PRIVILEGES;
