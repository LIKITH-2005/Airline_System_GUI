package ui;

import db.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ViewBookingsForm extends JFrame {
    
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    
    public ViewBookingsForm() {
        setTitle("View Bookings");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);
        
        String[] columns = {"Booking ID", "Passenger Name", "Flight Number", "Number of Seats", "Price Per Seat", "Total"};
        tableModel = new DefaultTableModel(columns, 0);
        bookingsTable = new JTable(tableModel);
        
        loadBookings();
        
        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        add(scrollPane);
        
        setVisible(true);
    }
    
    private void loadBookings() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT b.booking_id, b.passenger_name, f.flight_number, b.seats_booked, f.price, b.total " +
                    "FROM bookings b JOIN flights f ON b.flight_id = f.id";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("booking_id"),
                    rs.getString("passenger_name"),
                    rs.getString("flight_number"),
                    rs.getInt("seats_booked"),
                    rs.getDouble("price"),
                    rs.getDouble("total")
                };
                tableModel.addRow(row);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
