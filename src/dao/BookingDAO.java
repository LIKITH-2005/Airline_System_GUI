package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {
    
    public void bookTicket(String passengerName, int flightId, int seatsToBook) {
        String checkQuery = "SELECT seats, price FROM flights WHERE id = ?";
        String bookingQuery = "INSERT INTO bookings (passenger_name, flight_id, seats_booked, total) VALUES (?, ?, ?, ?)";
        String updateQuery = "UPDATE flights SET seats = seats - ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement bookingStmt = conn.prepareStatement(bookingQuery);
             PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {

            checkStmt.setInt(1, flightId);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                int availableSeats = rs.getInt("seats");
                double pricePerSeat = rs.getDouble("price");
                if (availableSeats < seatsToBook) {
                    throw new SQLException("Not enough seats available. Available: " + availableSeats);
                }

                double total = pricePerSeat * seatsToBook;

                bookingStmt.setString(1, passengerName);
                bookingStmt.setInt(2, flightId);
                bookingStmt.setInt(3, seatsToBook);
                bookingStmt.setDouble(4, total);
                bookingStmt.executeUpdate();

                updateStmt.setInt(1, seatsToBook);
                updateStmt.setInt(2, flightId);
                updateStmt.executeUpdate();
            } else {
                throw new SQLException("Selected flight was not found.");
            }

            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }
    }
    
    public List<String> getAllBookings() {
        List<String> bookings = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT b.booking_id, b.passenger_name, f.flight_number, b.seats_booked, b.total " +
                    "FROM bookings b JOIN flights f ON b.flight_id = f.id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                String booking = "Booking ID: " + rs.getInt("booking_id") + ", Passenger: " + rs.getString("passenger_name") + 
                        ", Flight: " + rs.getString("flight_number") + ", Seats: " + rs.getInt("seats_booked");
                bookings.add(booking);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
    
    public void cancelBooking(int bookingId) {
        try {
            Connection conn = DBConnection.getConnection();
            
            // Get booking details
            String selectQuery = "SELECT flight_id, seats_booked FROM bookings WHERE booking_id = " + bookingId;
            Statement selectStmt = conn.createStatement();
            ResultSet rs = selectStmt.executeQuery(selectQuery);
            
            if (rs.next()) {
                int flightId = rs.getInt("flight_id");
                int seatsBooked = rs.getInt("seats_booked");
                
                // Delete booking
                String deleteQuery = "DELETE FROM bookings WHERE booking_id = " + bookingId;
                Statement deleteStmt = conn.createStatement();
                deleteStmt.executeUpdate(deleteQuery);
                
                // Return seats to flight
                String updateQuery = "UPDATE flights SET seats = seats + " + seatsBooked + " WHERE id = " + flightId;
                Statement updateStmt = conn.createStatement();
                updateStmt.executeUpdate(updateQuery);
                
                deleteStmt.close();
                updateStmt.close();
            }
            
            rs.close();
            selectStmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void viewBookingDetails(int bookingId) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM bookings WHERE booking_id = " + bookingId;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                System.out.println("Booking ID: " + rs.getInt("booking_id"));
                System.out.println("Passenger: " + rs.getString("passenger_name"));
                System.out.println("Flight ID: " + rs.getInt("flight_id"));
                System.out.println("Seats Booked: " + rs.getInt("seats_booked"));
                System.out.println("Total: " + rs.getDouble("total"));
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
