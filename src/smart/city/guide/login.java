package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class login extends JFrame implements ActionListener {

    JButton login, signup, forget;
    JTextField tfusername, tfpassword;

    login() {
        setSize(900, 400);
        setLocation(350, 200);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        JPanel pl = new JPanel();
        pl.setBackground(Color.red);
        pl.setBounds(0, 0, 400, 400);
        pl.setLayout(null);
        add(pl);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100, 120, 200, 200);
        pl.add(image);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(400, 30, 450, 300);
        add(p2);

        JLabel username = new JLabel("username");
        username.setBounds(60, 20, 100, 25);
        username.setFont(new Font("SAN_SERIF", Font.PLAIN, 20));
        p2.add(username);

        tfusername = new JTextField();
        tfusername.setBounds(60, 60, 300, 30);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tfusername);

        JLabel password = new JLabel("Password");
        password.setBounds(60, 100, 110, 25);
        password.setFont(new Font("SAN_SERIF", Font.PLAIN, 20));
        p2.add(password);

        tfpassword = new JPasswordField(); // Use JPasswordField for password input
        tfpassword.setBounds(60, 150, 300, 30);
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        p2.add(tfpassword);

        login = new JButton("Login");
        login.setBounds(60, 200, 130, 30);
        login.addActionListener(this);
        p2.add(login);

        signup = new JButton("Signup");
        signup.setBounds(230, 200, 130, 30);
        signup.addActionListener(this);
        p2.add(signup);

        forget = new JButton("Forget Password");
        forget.setBounds(130, 250, 150, 30);
        forget.addActionListener(this);
        p2.add(forget);

        JLabel text = new JLabel("Trouble in login...");
        text.setBounds(300, 250, 150, 20);
        p2.add(text);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            try {
                String username = tfusername.getText();
                String password = tfpassword.getText();

                  String query ="select * from account where username ='"+username+"' AND password = '"+password+"'";
                conn c = new conn();
                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()){
                    setVisible(false);
                    new loading(username);
                    
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect username or password");
                }

                // Close resources
                rs.close();
               
            
            } catch (Exception e) { // Removed semicolon after catch
                e.printStackTrace();
            }

        } else if (ae.getSource() == signup) {
            setVisible(false);
            new Signup();
        } else if (ae.getSource() == forget) {
            setVisible(false);
            new forgetpassword();
        }
    }

    public static void main(String[] args) {
        new login();
    }
}

