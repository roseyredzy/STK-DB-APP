CREATE DATABASE IF NOT EXISTS `dbrental`;
USE `dbrental`;

DROP TABLE IF EXISTS `booking`;
DROP TABLE IF EXISTS `maintenance`;
DROP TABLE IF EXISTS `renter`;
DROP TABLE IF EXISTS `vehicle`;

-- VEHICLE TABLE
CREATE TABLE IF NOT EXISTS vehicle (
    vehicle_id INT(11) AUTO_INCREMENT PRIMARY KEY NOT NULL,
    vehicle_type ENUM('Four-Seater', 'Six-Seater', 'Van') NOT NULL,
    capacity INT(11) NOT NULL,
    license_plate CHAR(7) UNIQUE NOT NULL,
    vehicle_status ENUM('Booked', 'Available', 'Decommissioned', 'Under Maintenance') NOT NULL,
    rate DECIMAL(10,2) NOT NULL
);

-- RENTER TABLE
CREATE TABLE IF NOT EXISTS renter (
    renter_id INT(11) AUTO_INCREMENT PRIMARY KEY NOT NULL,
    renter_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    payment_type ENUM('Cash', 'Credit Card', 'Debit Card', 'GCash', 'Bank Transfer') NOT NULL,
    license_number VARCHAR(20) UNIQUE NOT NULL,
    license_type ENUM('Student Permit', 'Non-Professional', 'Professional') NOT NULL
);

-- BOOKING TABLE
CREATE TABLE IF NOT EXISTS booking (
    booking_id INT(11) AUTO_INCREMENT PRIMARY KEY NOT NULL,
    vehicle_id INT(11) NOT NULL,
    renter_id INT(11) NOT NULL,
    rental_start_date DATE NOT NULL,
    rental_end_date DATE,
    purpose ENUM('Business', 'Travel', 'Moving', 'Chauffeuring', 'Learning') NOT NULL,
    rental_cost DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id),
    FOREIGN KEY (renter_id) REFERENCES renter(renter_id)
);

-- MAINTENANCE TABLE
CREATE TABLE IF NOT EXISTS maintenance (
    log_id INT(11) AUTO_INCREMENT PRIMARY KEY NOT NULL,
    vehicle_id INT(11) NOT NULL,
    maintenance_date DATE NOT NULL,
    next_maintenance DATE,
    maintenance_type ENUM('Preventative', 'Corrective', 'Predictive') NOT NULL,
    cost DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicle(vehicle_id)
);

/*
CREATE VIEW Business AS
SELECT *
FROM booking
WHERE purpose = 'Business';

CREATE VIEW Travel AS
SELECT *
FROM booking
WHERE purpose = 'Travel';

CREATE VIEW Moving AS
SELECT *
FROM booking
WHERE purpose = 'Moving';

CREATE VIEW Chauffering AS
SELECT *
FROM booking
WHERE purpose = 'Chauffering';

CREATE VIEW Learning AS
SELECT *
FROM booking
WHERE purpose = 'Learning';
*/

INSERT INTO renter
    (renter_name, email, contact_number, payment_type, license_number, license_type)
VALUES
    ('Juan Dela Cruz', 'juan@email.com',  '09171234567', 'Cash',        'N01-23-456789', 'Professional'),
    ('Maria Santos',   'maria@email.com', '09181234567', 'GCash',       'N02-34-567890', 'Non-Professional'),
    ('Pedro Reyes',    'pedro@email.com', '09191234567', 'Credit Card', 'N03-45-678901', 'Non-Professional');
