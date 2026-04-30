package ui;

import java.sql.SQLException;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import dao.FlightDAO;

public class AddFlightForm extends JFrame {
    
    private JTextField flightNumberField;
    private JTextField sourceField;
    private JTextField destinationField;
    private JTextField departureTimeField;
    private JTextField seatsField;
    private JTextField priceField;
    private FlightDAO flightDAO;
    
    public AddFlightForm() {
        setTitle("Add Flight");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 360);
        setLocationRelativeTo(null);
        
        flightDAO = new FlightDAO();
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        
        panel.add(new JLabel("Flight Number:"));
        flightNumberField = new JTextField();
        panel.add(flightNumberField);
        
        panel.add(new JLabel("Source:"));
        sourceField = new JTextField();
        panel.add(sourceField);
        
        panel.add(new JLabel("Destination:"));
        destinationField = new JTextField();
        panel.add(destinationField);
        
        panel.add(new JLabel("Departure Time:"));
        departureTimeField = new JTextField();
        panel.add(departureTimeField);
        
        panel.add(new JLabel("Number of Seats:"));
        seatsField = new JTextField();
        panel.add(seatsField);

        panel.add(new JLabel("Price Per Seat:"));
        priceField = new JTextField();
        panel.add(priceField);
        
        JButton addButton = new JButton("Add Flight");
        JButton cancelButton = new JButton("Cancel");
        
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addFlightAction();
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        panel.add(addButton);
        panel.add(cancelButton);
        
        add(panel);
        setVisible(true);
    }
    
    private void addFlightAction() {
        try {
            String flightNumber = flightNumberField.getText().trim();
            String source = sourceField.getText().trim();
            String destination = destinationField.getText().trim();
            String departureTime = departureTimeField.getText().trim();
            int seats = Integer.parseInt(seatsField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            
            if (flightNumber.isEmpty() || source.isEmpty() || destination.isEmpty() || departureTime.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (seats <= 0) {
                JOptionPane.showMessageDialog(this, "Seats must be greater than 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (price < 0) {
                JOptionPane.showMessageDialog(this, "Price cannot be negative", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            flightDAO.addFlight(flightNumber, source, destination, departureTime, seats, price);
            JOptionPane.showMessageDialog(this, "Flight added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Seats must be a whole number and price must be numeric", "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            String message = ex.getMessage();
            if (message != null && message.contains("Duplicate entry")) {
                message = "This flight number already exists.";
            }
            JOptionPane.showMessageDialog(this, message, "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        flightNumberField.setText("");
        sourceField.setText("");
        destinationField.setText("");
        departureTimeField.setText("");
        seatsField.setText("");
        priceField.setText("");
    }
}
