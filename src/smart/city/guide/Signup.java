
package smart.city.guide;
import java.sql.SQLException;
import java.awt.*; 
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class Signup extends JFrame implements ActionListener{
    
    JButton create, back;
    JTextField tfname, tfusername, tfpassword, tfanswer;
    Choice security;
    
    Signup(){
        setBounds(350, 200, 900, 360);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JPanel pl = new JPanel();
        pl.setBackground(new Color(133, 193, 233));
        pl.setBounds(0, 0, 500, 400);
        pl.setLayout(null);
        add(pl);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(50, 20, 100, 25);
        lblusername.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        pl.add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(190, 20, 180, 25);
        tfusername.setBorder(BorderFactory.createEmptyBorder());
        pl.add(tfusername);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 60, 125, 25);
        lblname.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        pl.add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(190, 60, 180, 25);
        tfname.setBorder(BorderFactory.createEmptyBorder());
        pl.add(tfname);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(50, 100, 100, 25);
        lblpassword.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        pl.add(lblpassword);
        
        tfpassword = new JTextField();
        tfpassword.setBounds(190, 100, 180, 25);
        tfpassword.setBorder(BorderFactory.createEmptyBorder());
        pl.add(tfpassword);
        
        JLabel lblsecurity = new JLabel("Security");
        lblsecurity.setBounds(50, 140, 125, 25);
        lblsecurity.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        pl.add(lblsecurity);
        
        security = new Choice();
        security.add("Your fav character from marvels");
        security.add("Your fav character from The Boys");
        security.add("Your fav character from Cartoons");
        security.add("Your fav character from DC");
        security.setBounds(190, 140, 180, 25);
        pl.add(security);
        
        JLabel lblanswer = new JLabel("Answer");
        lblanswer.setBounds(50, 180, 125, 25);
        lblanswer.setFont(new Font("SAN SERIF", Font.PLAIN, 20));
        pl.add(lblanswer);
        
        tfanswer = new JTextField();
        tfanswer.setBounds(190, 180, 180, 25);
        tfanswer.setBorder(BorderFactory.createEmptyBorder());
        pl.add(tfanswer);

        create = new JButton("Create");
        create.setBackground(Color.red);
        create.setForeground(Color.PINK);
        create.setBounds(80, 250, 100, 30);
        create.addActionListener(this);
        pl.add(create);
        
        back = new JButton("Back");
        back.setBackground(Color.red);
        back.setForeground(Color.PINK);
        back.setBounds(250, 250, 100, 30);
        back.addActionListener(this);
        pl.add(back);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(580, 50, 250, 250);
        add(image);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == create ){
            String username = tfusername.getText();
            String name = tfname.getText();
            String password = tfpassword.getText();
            String question = security.getSelectedItem();
            String answer = tfanswer.getText();
            
            // Assuming conn class handles database connection
             
            
            // Example query execution (replace with your own database handling)
            String query = "insert into account values('" + username + "','" + name + "','" + password + "','" + question + "','" + answer + "')";
            try{
                  
                 conn c = new conn();
                 c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account created Successfully");
                }catch(Exception e){
                      e.printStackTrace();
                      
            }
            setVisible(false);
            // Assuming login class represents the login window
             new login();
              
            
             
        } else if (ae.getSource() == back){
            setVisible(false);
            // Assuming login class represents the login window
             new login();
        }
    } 
    
    public static void main(String[] args) {
        new Signup();
    }
}





