
package smart.city.guide;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;


public class payment extends JFrame implements ActionListener{
    JButton pay,back;
    payment(){
        setBounds(500,200,800,600);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/paytm.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,800,600);
        add(image);
        
        pay = new JButton("Pay");
        pay.setBounds(720,500,80,40);
        pay.addActionListener(this);
        image.add(pay);
        
        back = new JButton("Back");
        back.setBounds(0,500,80,40);
        back.addActionListener(this);
        image.add(back);
        
        
        String paymentLink = "payment   \"https://paytm.com/payment-link\"> payment";
    JLabel paymentLabel = new JLabel(paymentLink);
        paymentLabel.setBackground(Color.BLACK);

    paymentLabel.setBounds(720, 500, 230, 55);
    paymentLabel.setForeground(Color.black);
    paymentLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
    paymentLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
    paymentLabel.addMouseListener(new MouseAdapter() {
        
        public void mouseClicked(MouseEvent e) {
            try {
                // Open the Google Maps link in the default web browser
                Desktop.getDesktop().browse(new URI("https://paytm.com/payment-link"));
            } catch (IOException | URISyntaxException ex) {
                ex.printStackTrace();
            }
        }
    });
    add(paymentLabel);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
            setVisible(false);
            
        
            
    }
    public static void main(String[] args){
        new payment();
    }
}
    

