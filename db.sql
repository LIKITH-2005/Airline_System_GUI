CREATE DATABASE airlinedb;
USE airlinedb;

CREATE TABLE flights (
    id INT PRIMARY KEY AUTO_INCREMENT,
    flight_number VARCHAR(50) UNIQUE NOT NULL,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL,
    departure_time VARCHAR(50) NOT NULL,
    seats INT NOT NULL,
    price DOUBLE DEFAULT 0
);

CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    passenger_name VARCHAR(50) NOT NULL,
    flight_id INT NOT NULL,
    seats_booked INT NOT NULL,
    total DOUBLE NOT NULL,
    FOREIGN KEY (flight_id) REFERENCES flights(id)
);
