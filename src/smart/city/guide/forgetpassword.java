package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class forgetpassword extends JFrame implements ActionListener {
    
    JTextField tfusername, tfquestion, tfname, tfanswer, tfpassword;
    JButton search, retrieve, back;
    
    forgetpassword() {
        setBounds(350, 200, 850, 380);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/forgotpassword.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(580, 70, 200, 200);
        add(image);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(60, 40, 100, 25);
        lblusername.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(220, 40, 150, 25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        add(tfusername);
        
        search = new JButton("Search");
        search.setBackground(Color.BLUE); // Corrected background color
        search.setBounds(380, 40, 100, 25);
        search.addActionListener(this);
        add(search);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 70, 100, 25);
        lblname.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(220, 70, 150, 25);
        tfname.setBorder(BorderFactory.createEmptyBorder());
        add(tfname);
        
        JLabel lblquestion = new JLabel("Security Question");
        lblquestion.setBounds(60, 100, 150, 25);
        lblquestion.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(lblquestion);
        
        tfquestion = new JTextField();
        tfquestion.setBounds(220, 100, 150, 25);
        tfquestion.setBorder(BorderFactory.createEmptyBorder());
        add(tfquestion);
        
        JLabel lblanswer = new JLabel("Your Answer");
        lblanswer.setBounds(60, 130, 100, 25);
        lblanswer.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(lblanswer);
        
        tfanswer = new JTextField();
        tfanswer.setBounds(220, 130, 150, 25);
        tfanswer.setBorder(BorderFactory.createEmptyBorder());
        add(tfanswer);
        
        retrieve = new JButton("Retrieve");
        retrieve.setBackground(Color.BLUE); // Corrected background color
        retrieve.setBounds(380, 130, 100, 25);
        retrieve.addActionListener(this);
        add(retrieve);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(60, 170, 100, 25);
        lblpassword.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        add(lblpassword);
        
        tfpassword = new JTextField();
        tfpassword.setBounds(220, 170, 150, 25);
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        add(tfpassword);
        
        back = new JButton("Back");
        back.setBackground(Color.GRAY);
        back.setBounds(150, 230, 150, 25);
        back.addActionListener(this);
        add(back);
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(30, 30, 500, 280);
        add(p1);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            try {
                String query = "select * from account where username ='"+tfusername.getText()+"'";
                conn c = new conn();
                
               ResultSet rs =c.s.executeQuery(query);
               while(rs.next()) {
                 tfname.setText  (rs.getString("name"));
                  tfquestion.setText  (rs.getString("security"));
                   
                           
               }
            }catch (Exception e){
                e.printStackTrace();
            }
            // Add logic to search for username
        } else if (ae.getSource() == retrieve) {
            // Add logic to retrieve password
             try {
                String query = "select * from account where username ='"+tfanswer.getText()+"'AND answer = '/"+tfusername.getText()+"'";
                conn c = new conn();
                
               ResultSet rs =c.s.executeQuery(query);
               while(rs.next()) {
                 tfpassword.setText  (rs.getString("password"));
                              
               }
            }catch (Exception e){
                e.printStackTrace();
            }
                   
        } else if (ae.getSource() == back) {
            setVisible(false);
            new  login(); // Assuming Login is the name of the login class
        }
    }
    
    public static void main(String[] args) {
        new forgetpassword();
    }
}

