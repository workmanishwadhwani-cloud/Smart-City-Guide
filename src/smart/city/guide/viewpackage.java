
package smart.city.guide;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class viewpackage extends JFrame  implements ActionListener{
    
    JButton back;

    public viewpackage(String username) {
        setBounds(450, 200, 900, 450);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text = new JLabel("View Package Details");
        text.setBounds(60, 0, 300, 30);
        text.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(text);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(30, 50, 150, 25);
        add(lblusername);

        JLabel labelusername = new JLabel(username);
        labelusername.setBounds(220, 50, 150, 25);
        add(labelusername);

        JLabel lblpackage = new JLabel("package ");
        lblpackage.setBounds(30, 90, 150, 25);
        add(lblpackage);

        JLabel labelpackage = new JLabel("");
        labelpackage.setBounds(220, 90, 150, 25);
        add(labelpackage);
        
         JLabel lblperson = new JLabel(" Total Persons ");
        lblperson.setBounds(30, 130, 150, 25);
        add(lblperson);

        JLabel labelperson = new JLabel("");
        labelperson.setBounds(220, 130, 150, 25);
        add(labelperson);
        
         JLabel lblid = new JLabel("ID ");
        lblid.setBounds(30, 170, 150, 25);
        add(lblid);

        JLabel labelid = new JLabel("");
        labelid.setBounds(220, 170, 150, 25);
        add(labelid);
        
        JLabel lblnumber = new JLabel("Number");
        lblnumber.setBounds(30, 210, 150, 25);
        add(lblnumber);

        JLabel labelnumber = new JLabel("");
        labelnumber.setBounds(220, 210, 150, 25);
        add(labelnumber);

       
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(30, 250, 150, 25);
        add(lblphone);

        JLabel labelphone = new JLabel("");
        labelphone.setBounds(220, 250, 150, 25);
        add(labelphone);

        JLabel lbltotal = new JLabel("Total");
        lbltotal.setBounds(30, 290, 150, 25);
        add(lbltotal);

        JLabel labeltotal = new JLabel("");
        labeltotal.setBounds(220, 290, 150, 25);
        add(labeltotal);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.setBounds(130,360,100,25);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/bookedDetails.jpg"));
           Image i2 = i1.getImage().getScaledInstance(500,400,Image.SCALE_DEFAULT);
           ImageIcon i3 = new ImageIcon(i2);
           JLabel image  = new JLabel(i3);
           image.setBounds(450,20,500,400);
          add(image);
        
        try {
            conn conn = new conn();
            String query= "select * from bookpackage where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            while(rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelpackage.setText(rs.getString("Package"));
                labeltotal.setText(rs.getString("total"));
                
                labelphone.setText(rs.getString("phone"));
                
            }
          
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae ){
        setVisible(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new viewpackage("manish"); // Replace "example_username" with actual username
        });
    }
}
