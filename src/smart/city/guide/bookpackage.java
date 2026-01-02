
package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;


public class bookpackage  extends JFrame implements ActionListener{
    
    Choice cpackage;
    JTextField tfperson;
    String username;
    JLabel labelusername,labelid,labelnumber,labelphone,labeltotal;
    JButton checkprice,bookpackage,back;
    
    
    bookpackage(String username){
        this.username = username;
        setBounds(350,200,1100,500);
        setLayout(null);
        getContentPane().setBackground(Color.white);
        
        JLabel text = new JLabel("BOOK PACKAGE");
        text.setBounds(100,10,200,30);
        text.setFont(new Font ("Tahoma",Font.BOLD,20));
        add(text);
        
          JLabel lblUsername = new JLabel("Username");
           text.setFont(new Font ("Tahoma",Font.PLAIN,20));
        lblUsername.setBounds(40, 70, 100, 20);
        add(lblUsername);

        labelusername = new JLabel("manish");
           text.setFont(new Font ("Tahoma",Font.PLAIN,20));
        labelusername.setBounds(250, 70, 100, 20);
        add(labelusername);
        
        JLabel lblpackage = new JLabel("Select Package");
        text.setFont(new Font ("Tahoma",Font.PLAIN,20));
        lblpackage.setBounds(40, 110, 100, 20);
        add(lblpackage);

        cpackage = new Choice();
        cpackage.add("Gold package");
         cpackage . add("Silver package");
          cpackage.add("Bronze package");
          cpackage.setBounds(250,110,200,20);
          add(cpackage);
        

        JLabel lblperson = new JLabel("Total Persons");
        text.setFont(new Font ("Tahoma",Font.PLAIN,21));
        lblperson.setBounds(40, 150, 150, 25);
        add(lblperson);

        tfperson = new JTextField("1");
        tfperson.setBounds(250, 150, 200, 25);
        add(tfperson);

        JLabel lblid = new JLabel("id");
        lblid.setFont(new Font ("Tahoma",Font.PLAIN,16));
        lblid.setBounds(40, 190, 150, 20);
        add(lblid);

       labelid = new JLabel("");
        labelid.setBounds(250, 190, 150, 25);
        add(labelid);

        JLabel lblnumber = new JLabel("Number");
       lblnumber.setFont(new Font ("Tahoma",Font.PLAIN,16));
        lblnumber.setBounds(40, 230, 150, 25);
        add(lblnumber);

         labelnumber = new JLabel("");
        labelnumber.setBounds(250, 230, 150, 25);
        add(labelnumber);
        
         JLabel lblphone = new JLabel("phone");
        lblphone.setFont(new Font ("Tahoma",Font.PLAIN,16));
        lblphone.setBounds(40, 270, 150, 20);
        add(lblphone);

     labelphone = new JLabel("");
        labelphone.setBounds(250, 270, 150, 25);
        add(labelphone);

        JLabel lbltotal = new JLabel("Total Price");
       lbltotal.setFont(new Font ("Tahoma",Font.PLAIN,16));
        lbltotal.setBounds(40, 310, 150, 25);
        add(lbltotal);

 labeltotal = new JLabel("");
        labeltotal.setBounds(250, 310, 150, 25);
        add(labeltotal);
        
        try {
            conn conn = new conn();
            String query= "select * from customer where username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            while(rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelnumber.setText(rs.getString("number"));
                labelphone.setText(rs.getString("phone"));
               
            }
          
        } catch (Exception e) {
            e.printStackTrace();
           
        }
        
        checkprice = new JButton("Check Package");
        checkprice .setBackground(Color.black);
        checkprice.setForeground(Color.white);
        checkprice.setBounds(60,380,120,25);
        checkprice.addActionListener(this);
        add(checkprice);

        bookpackage = new JButton("Book Package");
        bookpackage  .setBackground(Color.black);
        bookpackage .setForeground(Color.white);
        bookpackage .setBounds(200,380,120,25);
         bookpackage.addActionListener(this);
        add(bookpackage );
        
        back = new JButton("Back");
        back .setBackground(Color.black);
        back.setForeground(Color.white);
        back.setBounds(340,380,120,25);
            back.addActionListener(this);
        add(back);
        
          ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bookpackage.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550, 50, 500, 300);
        add(image);
        
        
        setVisible(true);
        
    }
   public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == checkprice) {
        String pack = cpackage.getSelectedItem();
        int cost = 0;
        if (pack.equals("Gold package")) {
            cost += 12000;
        } else if (pack.equals("Silver package")) {
            cost += 25000;
        } else {
            cost += 32000;
        }

        int persons = Integer.parseInt(tfperson.getText());
        cost *= persons;
        labeltotal.setText("Rs" + cost);

    } else if (ae.getSource() == bookpackage) {
        try {
            conn c = new conn();
            c.s.executeUpdate("insert into bookpackage values('" + labelusername.getText() + "','" + cpackage.getSelectedItem() + "','" + tfperson.getText() + "','" + labelid.getText() + "','" + labelnumber.getText() + "','" + labelphone.getText() + "','" + labeltotal.getText() + "')");
            JOptionPane.showMessageDialog(null, "Package Booked Successfully");
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    } else {

    }
}

    
    public static void main(String[]args){
        new bookpackage("manish");
    }
    
}
