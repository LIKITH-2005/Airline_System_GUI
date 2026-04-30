package ui;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {
    
    public MainFrame() {
        setTitle("Flight Booking Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        createMenuBar();
        setVisible(true);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu flightMenu = new JMenu("Flights");
        JMenuItem addFlight = new JMenuItem("Add Flight");
        JMenuItem viewFlights = new JMenuItem("View Flights");
        
        addFlight.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddFlightForm();
            }
        });
        
        viewFlights.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewFlightsForm();
            }
        });
        
        flightMenu.add(addFlight);
        flightMenu.add(viewFlights);
        
        JMenu bookingMenu = new JMenu("Bookings");
        JMenuItem bookTicket = new JMenuItem("Book Ticket");
        JMenuItem viewBookings = new JMenuItem("View Bookings");
        
        bookTicket.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new BookTicketForm();
            }
        });
        
        viewBookings.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewBookingsForm();
            }
        });
        
        bookingMenu.add(bookTicket);
        bookingMenu.add(viewBookings);
        
        menuBar.add(flightMenu);
        menuBar.add(bookingMenu);
        
        setJMenuBar(menuBar);
    }
}
