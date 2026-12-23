
CREATE DATABASE IF NOT EXISTS airline_reservation_advanced;

USE airline_reservation_advanced;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS flights (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    flight_number VARCHAR(50) NOT NULL UNIQUE,
    airline_name VARCHAR(100) NOT NULL,
    source VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    departure_time DATETIME NOT NULL,
    arrival_time DATETIME NOT NULL,
    price DOUBLE NOT NULL,
    total_seats INT NOT NULL,
    available_seats INT NOT NULL
);

CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_reference VARCHAR(50) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    flight_id BIGINT NOT NULL,
    passenger_name VARCHAR(100) NOT NULL,
    passenger_age INT,
    passenger_gender VARCHAR(20),
    booking_date DATETIME,
    number_of_seats INT NOT NULL,
    total_amount DOUBLE NOT NULL,
    status VARCHAR(30),

    CONSTRAINT fk_booking_user
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT fk_booking_flight
        FOREIGN KEY (flight_id) REFERENCES flights(id)
);

-- Sample flights
-- Run these INSERT statements only once.

INSERT INTO flights
(
    flight_number,
    airline_name,
    source,
    destination,
    departure_time,
    arrival_time,
    price,
    total_seats,
    available_seats
)
VALUES
(
    'AI101',
    'Air India',
    'Hyderabad',
    'Delhi',
    '2027-01-15 08:00:00',
    '2027-01-15 10:30:00',
    5500,
    120,
    120
),
(
    '6E202',
    'IndiGo',
    'Hyderabad',
    'Mumbai',
    '2027-01-16 09:00:00',
    '2027-01-16 10:45:00',
    4200,
    150,
    150
),
(
    'UK303',
    'Vistara',
    'Delhi',
    'Bangalore',
    '2027-01-17 11:00:00',
    '2027-01-17 13:45:00',
    6200,
    100,
    100
),
(
    'AI404',
    'Air India',
    'Mumbai',
    'Hyderabad',
    '2027-01-18 15:00:00',
    '2027-01-18 16:30:00',
    3900,
    130,
    130
);


UPDATE users
SET role = 'ADMIN'
WHERE email = 'admin@gmail.com';

SELECT * FROM users;
SHOW TABLES;

SELECT * FROM flights;
