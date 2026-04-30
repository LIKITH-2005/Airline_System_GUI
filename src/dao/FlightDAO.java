package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {
    
    public void addFlight(String flightNumber, String source, String destination, String departureTime, int seats, double price)
            throws SQLException {
        String query = "INSERT INTO flights (flight_number, source, destination, departure_time, seats, price) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, flightNumber);
            stmt.setString(2, source);
            stmt.setString(3, destination);
            stmt.setString(4, departureTime);
            stmt.setInt(5, seats);
            stmt.setDouble(6, price);
            stmt.executeUpdate();
        }
    }
    
    public List<String> getAllFlights() {
        List<String> flights = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM flights";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                String flight = "ID: " + rs.getInt("id") + ", Flight: " + rs.getString("flight_number") + 
                        ", From: " + rs.getString("source") + ", To: " + rs.getString("destination") + 
                        ", Time: " + rs.getString("departure_time") + ", Seats: " + rs.getInt("seats") +
                        ", Price: " + rs.getDouble("price");
                flights.add(flight);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }
    
    public List<String> getAllFlightDetails() {
        List<String> flights = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM flights WHERE seats > 0";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                String flight = rs.getInt("id") + " - " + rs.getString("flight_number") + 
                        " (" + rs.getString("source") + " to " + rs.getString("destination") + ") - " + 
                        rs.getInt("seats") + " seats available - Price: " + rs.getDouble("price");
                flights.add(flight);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }
    
    public void updateFlight(String flightNumber, int seats) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "UPDATE flights SET seats = " + seats + " WHERE flight_number = '" + flightNumber + "'";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteFlight(String flightNumber) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "DELETE FROM flights WHERE flight_number = '" + flightNumber + "'";
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
