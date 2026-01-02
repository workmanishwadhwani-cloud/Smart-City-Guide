
package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarRental extends JFrame {
    private JTextField nameField;
    private JTextField ageField;
    private JButton rentButton;

    public CarRental() {
        setTitle("Car Rental System");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();
        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField();

        rentButton = new JButton("Rent Car");
        rentButton.addActionListener(new RentButtonListener());

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(ageLabel);
        panel.add(ageField);
        panel.add(rentButton);

        add(panel);
        setVisible(true);
    }

    private class RentButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();
            String ageStr = ageField.getText();
            try {
                int age = Integer.parseInt(ageStr);
                if (age >= 18) {
                    JOptionPane.showMessageDialog(null, name + ", you have rented a car.");
                } else {
                    JOptionPane.showMessageDialog(null, "Sorry, you must be at least 18 years old to rent a car.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid age.");
            }
        }
    }

    public static void main(String[] args) {
        new CarRental();
    }
}