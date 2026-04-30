# Flight Booking Management System

A Java-based desktop application for managing flight bookings with a MySQL database backend. This system provides a user-friendly interface to add flights, view available flights, book tickets, and manage bookings.

## Project Structure

```
likith/
├── src/
│   ├── db/
│   │   └── DBConnection.java          # Database connection management
│   ├── dao/
│   │   ├── FlightDAO.java             # Flight data access operations
│   │   └── BookingDAO.java            # Booking data access operations
│   ├── ui/
│   │   ├── MainFrame.java             # Main application window
│   │   ├── AddFlightForm.java          # Form to add new flights
│   │   ├── ViewFlightsForm.java        # Display all available flights
│   │   ├── BookTicketForm.java         # Form to book tickets
│   │   └── ViewBookingsForm.java       # Display all bookings
│   └── Main.java                      # Application entry point
├── db.sql                             # Database schema and tables
├── mysql-connector-j-9.6.0.jar        # MySQL JDBC driver
└── README.md                          # Project documentation
```

## Features

- **Flight Management**
  - Add new flights with flight number, source, destination, departure time, and seat capacity
  - View all available flights
  - Update flight information
  - Delete flights from the system

- **Booking Management**
  - Book tickets for available flights
  - View all booking records
  - Cancel existing bookings
  - View booking details

- **Database Integration**
  - MySQL database for persistent data storage
  - JDBC connection management
  - DAO (Data Access Object) pattern for database operations

- **User Interface**
  - Swing-based GUI for easy interaction
  - Menu-driven navigation
  - Forms for data entry
  - Table views for data display

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server
- MySQL Connector/J (included: mysql-connector-j-9.6.0.jar)

## Database Setup

### 1. Create Database and Tables

Run the provided `db.sql` file to set up the database:

```sql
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
```

### 2. Update Database Credentials

Edit the `src/db/DBConnection.java` file with your MySQL credentials:

```java
private static final String URL = "jdbc:mysql://localhost:3306/airlinedb";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

## Setup Instructions

### 1. Compile the Project

```bash
cd likith
javac -cp mysql-connector-j-9.6.0.jar -d bin src/**/*.java src/*.java
```

### 2. Run the Application

```bash
java -cp bin:mysql-connector-j-9.6.0.jar Main
```

Or on Windows:
```bash
java -cp "bin;mysql-connector-j-9.6.0.jar" Main
```

## Usage

1. **Launch the Application**
   - Run the Main class to open the application

2. **Add a Flight**
   - Go to `Flights → Add Flight`
   - Enter flight details (number, source, destination, departure time, seats)
   - Click "Add Flight"

3. **View Flights**
   - Go to `Flights → View Flights`
   - See all available flights in a table format

4. **Book a Ticket**
   - Go to `Bookings → Book Ticket`
   - Enter passenger name, select flight, and number of seats
   - Click "Book Ticket"

5. **View Bookings**
   - Go to `Bookings → View Bookings`
   - See all booking records in a table format

## Package Descriptions

### `db` Package
- **DBConnection.java**: Manages MySQL database connections using JDBC

### `dao` Package
- **FlightDAO.java**: Provides CRUD operations for flights
- **BookingDAO.java**: Provides CRUD operations for bookings

### `ui` Package
- **MainFrame.java**: Main application window with menu bar
- **AddFlightForm.java**: GUI form for adding flights
- **ViewFlightsForm.java**: Table view for displaying flights
- **BookTicketForm.java**: GUI form for booking tickets
- **ViewBookingsForm.java**: Table view for displaying bookings

### Root Package
- **Main.java**: Application entry point that initializes MainFrame

## Future Enhancements

- Implement database query methods in DAO classes
- Add data validation
- Implement search and filter functionality
- Add user authentication
- Implement payment processing
- Add seat selection UI
- Generate booking receipts
- Add customer ratings and reviews

## Dependencies

- **MySQL Server**: Database management system
- **MySQL Connector/J 9.6.0**: JDBC driver for MySQL connectivity
- **Java Swing**: Built-in GUI toolkit for UI components

## Troubleshooting

### Connection Error
- Ensure MySQL Server is running
- Verify database credentials in DBConnection.java
- Check that the airlinedb database exists

### ClassNotFoundException
- Ensure mysql-connector-j-9.6.0.jar is in the classpath
- Use `-cp` flag when compiling and running

### Table Not Found
- Execute the db.sql script to create tables
- Verify you're connecting to the correct database

## Author

Created as a flight booking management system demonstration project.

## License

This project is provided as-is for educational purposes.
