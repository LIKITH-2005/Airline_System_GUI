package ui;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import dao.FlightDAO;
import dao.BookingDAO;

public class BookTicketForm extends JFrame {
    
    private JTextField passengerNameField;
    private JComboBox<String> flightComboBox;
    private JTextField seatsField;
    private JLabel pricePreviewLabel;
    private FlightDAO flightDAO;
    private BookingDAO bookingDAO;
    
    public BookTicketForm() {
        setTitle("Book Ticket");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 280);
        setLocationRelativeTo(null);
        
        flightDAO = new FlightDAO();
        bookingDAO = new BookingDAO();
        
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        
        panel.add(new JLabel("Passenger Name:"));
        passengerNameField = new JTextField();
        panel.add(passengerNameField);
        
        panel.add(new JLabel("Select Flight:"));
        flightComboBox = new JComboBox<>();
        panel.add(flightComboBox);

        panel.add(new JLabel("Number of Seats:"));
        seatsField = new JTextField();
        panel.add(seatsField);

        panel.add(new JLabel("Price Details:"));
        pricePreviewLabel = new JLabel("", SwingConstants.LEFT);
        panel.add(pricePreviewLabel);

        loadFlights();
        flightComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updatePricePreview();
            }
        });
        
        JButton bookButton = new JButton("Book Ticket");
        JButton cancelButton = new JButton("Cancel");
        
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookTicketAction();
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        panel.add(bookButton);
        panel.add(cancelButton);
        
        add(panel);
        updatePricePreview();
        setVisible(true);
    }
    
    private void loadFlights() {
        flightComboBox.removeAllItems();
        for (String flight : flightDAO.getAllFlightDetails()) {
            flightComboBox.addItem(flight);
        }
        updatePricePreview();
    }
    
    private void bookTicketAction() {
        try {
            String passengerName = passengerNameField.getText().trim();
            String selectedFlight = (String) flightComboBox.getSelectedItem();
            int seatsToBook = Integer.parseInt(seatsField.getText().trim());
            
            if (passengerName.isEmpty() || selectedFlight == null) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (seatsToBook <= 0) {
                JOptionPane.showMessageDialog(this, "Seats must be greater than 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Extract flight ID from the selected item
            int flightId = Integer.parseInt(selectedFlight.split(" - ")[0]);
            
            bookingDAO.bookTicket(passengerName, flightId, seatsToBook);
            JOptionPane.showMessageDialog(this, "Ticket booked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadFlights(); // Refresh the flight list
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Seats must be a number", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        passengerNameField.setText("");
        seatsField.setText("");
    }

    private void updatePricePreview() {
        String selectedFlight = (String) flightComboBox.getSelectedItem();
        if (selectedFlight == null) {
            pricePreviewLabel.setText("No flights available");
            return;
        }

        int priceIndex = selectedFlight.lastIndexOf("Price: ");
        if (priceIndex >= 0) {
            pricePreviewLabel.setText(selectedFlight.substring(priceIndex));
        } else {
            pricePreviewLabel.setText("Price: N/A");
        }
    }
}
