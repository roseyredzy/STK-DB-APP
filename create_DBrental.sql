CREATE DATABASE IF NOT EXISTS `dbrental`;
USE `dbrental`;

-- VEHICLE TABLE
DROP TABLE IF EXISTS `vehicle`;
CREATE TABLE IF NOT EXISTS vehicle (
    vehicle_id INT(11) AUTO_INCREMENT PRIMARY KEY NOT NULL,
    vehicle_type ENUM('Four-Seater', 'Six-Seater', 'Van') NOT NULL,
    capacity INT(11) NOT NULL,
    license_plate CHAR(7) UNIQUE NOT NULL,
    vehicle_status ENUM('Booked', 'Available', 'Decommissioned', 'Under Maintenance') NOT NULL,
    rate DECIMAL(10,2) NOT NULL
);

-- BOOKING TABLE
DROP TABLE IF EXISTS `booking`;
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
DROP TABLE IF EXISTS `maintenance`;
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