package airlinemanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener{
    
    public Home() {
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(
        ClassLoader.getSystemResource("airlinemanagementsystem/icons/flight2.jpg")
);

// screen size
int width = Toolkit.getDefaultToolkit().getScreenSize().width;
int height = Toolkit.getDefaultToolkit().getScreenSize().height;

// scale image
Image img = i1.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
ImageIcon i2 = new ImageIcon(img);

// label
JLabel image = new JLabel(i2);
image.setBounds(0, 0, width, height);
add(image);

        
 // screen size (PEHLE declare karo)
Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

// HEADING
JLabel heading = new JLabel("AIR INDIA – AIRLINE MANAGEMENT SYSTEM");
heading.setFont(new Font("Segoe UI", Font.BOLD, 44));
heading.setForeground(Color.WHITE);
heading.setHorizontalAlignment(JLabel.CENTER);
heading.setBounds(0, 40, screenSize.width, 60);

// SHADOW
JLabel shadow = new JLabel("AIR INDIA – AIRLINE MANAGEMENT SYSTEM");
shadow.setFont(new Font("Segoe UI", Font.BOLD, 44));
shadow.setForeground(Color.BLACK);
shadow.setHorizontalAlignment(JLabel.CENTER);
shadow.setBounds(2, 42, screenSize.width, 60);

// ADD ORDER (shadow pehle, text baad me)
image.add(shadow);
image.add(heading);



        
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);
        
        JMenu details = new JMenu("Details");
        menubar.add(details);
        
        JMenuItem flightDetails = new JMenuItem("Flight Details");
        flightDetails.addActionListener(this);
        details.add(flightDetails);
        
        JMenuItem customerDetails = new JMenuItem("Add Customer Details");
        customerDetails.addActionListener(this);
        details.add(customerDetails);
        
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        bookFlight.addActionListener(this);
        details.add(bookFlight);
        
        JMenuItem journeyDetails = new JMenuItem("Journey Details");
        journeyDetails.addActionListener(this);
        details.add(journeyDetails);
        
        JMenuItem ticketCancellation = new JMenuItem("Cancel Ticket");
        ticketCancellation.addActionListener(this);
        details.add(ticketCancellation);
        
        JMenu ticket = new JMenu("Ticket");
        menubar.add(ticket);
        
        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        ticket.add(boardingPass);
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        String text = ae.getActionCommand();
        
        if (text.equals("Add Customer Details")) {
            new AddCustomer();
        } else if (text.equals("Flight Details")) {
            new FlightInfo();
        } else if (text.equals("Book Flight")) {
            new BookFlight();
        } else if (text.equals("Journey Details")) {
            new JourneyDetails();
        } else if (text.equals("Cancel Ticket")) {
            new Cancel();
        }
    }
    
    public static void main(String[] args) {
        new Home();
    }
}
