package ui;

import db.DBConnection;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ViewFlightsForm extends JFrame {
    
    private JTable flightsTable;
    private DefaultTableModel tableModel;
    
    public ViewFlightsForm() {
        setTitle("View Flights");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 450);
        setLocationRelativeTo(null);
        
        String[] columns = {"ID", "Flight Number", "Source", "Destination", "Departure Time", "Available Seats", "Price Per Seat"};
        tableModel = new DefaultTableModel(columns, 0);
        flightsTable = new JTable(tableModel);
        
        loadFlights();
        
        JScrollPane scrollPane = new JScrollPane(flightsTable);
        
        // Create refresh button panel
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshFlights();
            }
        });
        buttonPanel.add(refreshButton);
        
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private void loadFlights() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM flights";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("flight_number"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getString("departure_time"),
                    rs.getInt("seats"),
                    rs.getDouble("price")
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
    
    private void refreshFlights() {
        tableModel.setRowCount(0); // Clear existing rows
        loadFlights(); // Reload from database
    }
}
