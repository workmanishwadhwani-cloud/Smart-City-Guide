
package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class dashboard extends JFrame  implements ActionListener{
    String username;
    JButton addPersonalDetails, updatePersonalDetails, viewPersonalDetails,checkpackages,bookpackage, viewpackage, viewhotels,destinations, selectdestinations,lines,payment,viewbookedhotels,bookhotels,deletePersonalDetails;      
 
    dashboard(String username){
        this.username = username;
      //setBounds(0,0,1600,1000);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        
        
        
        
          
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0,0,102));
        p1.setBounds(0,0,1600,65);
        add(p1);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/dashboard.png"));
           Image i2 = i1.getImage().getScaledInstance(70,70,Image.SCALE_DEFAULT);
           ImageIcon i3 = new ImageIcon(i2);
           JLabel icon  = new JLabel(i3);
           icon.setBounds(5,0,70,70);
          p1.add(icon);
          
           JLabel heading = new JLabel("Dashboard");
         heading.setBounds(80, 10, 300, 40);
          heading.setForeground(Color.white);
         heading.setFont(new Font("Tahoma", Font.PLAIN, 30));
        p1.add(heading);
        
          JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0,0,102));
        p2.setBounds(0,65,300,900);
        add(p2);
        
 addPersonalDetails = new JButton("Add Personal Details");
        addPersonalDetails.setBackground( new Color(0,0,102)); // Corrected background color
        addPersonalDetails.setBounds(0, 0, 300, 50);
        addPersonalDetails.setForeground(Color.white);
        addPersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
        addPersonalDetails.setMargin(new Insets(0,0,0,60));
        addPersonalDetails.addActionListener(this);
        p2.add(addPersonalDetails);
        
          updatePersonalDetails = new JButton("Update Personal Details");
       updatePersonalDetails.setBackground( new Color(0,0,102)); // Corrected background color
       updatePersonalDetails.setBounds(0, 50, 300, 50);
       updatePersonalDetails.setForeground(Color.white);
       updatePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
       updatePersonalDetails.setMargin(new Insets(0,0,0,30));
        updatePersonalDetails.addActionListener(this);
        p2.add(updatePersonalDetails);
        
       viewPersonalDetails = new JButton("View Details");
          viewPersonalDetails.setBackground( new Color(0,0,102)); // Corrected background color
       viewPersonalDetails.setBounds(0, 100, 300, 50);
       viewPersonalDetails.setForeground(Color.white);
       viewPersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
       viewPersonalDetails.setMargin(new Insets(0,0,0,130));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);
       
   deletePersonalDetails = new JButton("Delete Personal Details");
     deletePersonalDetails.setBackground( new Color(0,0,102)); // Corrected background color
     deletePersonalDetails.setBounds(0, 150, 300, 50);
     deletePersonalDetails.setForeground(Color.white);
     deletePersonalDetails.setFont(new Font("Tahoma",Font.PLAIN,20));
     deletePersonalDetails.setMargin(new Insets(0,0,0,30));
     deletePersonalDetails.addActionListener(this);
     p2.add(deletePersonalDetails);
        
     checkpackages = new JButton("Check Packages");
     checkpackages.setBackground( new Color(0,0,102)); // Corrected background color
     checkpackages.setBounds(0, 200, 300, 50);
     checkpackages.setForeground(Color.white);
     checkpackages.setFont(new Font("Tahoma",Font.PLAIN,20));
     checkpackages.setMargin(new Insets(0,0,0,110));
     checkpackages.addActionListener(this);

        p2.add(checkpackages);
        
   bookpackage = new JButton(" Book Package");
      bookpackage.setBackground( new Color(0,0,102)); // Corrected background color
     bookpackage.setBounds(0, 250, 300, 50);
     bookpackage.setForeground(Color.white);
 bookpackage.setFont(new Font("Tahoma",Font.PLAIN,20));
     bookpackage.setMargin(new Insets(0,0,0,120));
     bookpackage.addActionListener(this);
        p2.add( bookpackage);
                
        
    viewpackage = new JButton("View Package");
      viewpackage.setBackground( new Color(0,0,102)); 
   viewpackage.setBounds(0, 300, 300, 50);
    viewpackage.setForeground(Color.white);
viewpackage.setFont(new Font("Tahoma",Font.PLAIN,20));
     viewpackage.setMargin(new Insets(0,0,0,120));
     viewpackage.addActionListener(this);
        p2.add( viewpackage);
        
       
     viewhotels = new JButton("View Hotels");
  viewhotels.setBackground( new Color(0,0,102)); // Corrected background color
 viewhotels.setBounds(0, 350, 300, 50);
   viewhotels.setForeground(Color.white);
viewhotels.setFont(new Font("Tahoma",Font.PLAIN,20));
viewhotels.setMargin(new Insets(0,0,0,120));
viewhotels.addActionListener(this);
        p2.add( viewhotels);
        
          bookhotels = new JButton("Book Hotels");
 bookhotels.setBackground( new Color(0,0,102)); // Corrected background color
bookhotels.setBounds(0, 400, 300, 50);
   bookhotels.setForeground(Color.white);
bookhotels.setFont(new Font("Tahoma",Font.PLAIN,20));
bookhotels.setMargin(new Insets(0,0,0,120));
bookhotels.addActionListener(this);
        p2.add( bookhotels);
        
          viewbookedhotels = new JButton("View Booked Hotels");
  viewbookedhotels.setBackground( new Color(0,0,102)); // Corrected background color
viewbookedhotels.setBounds(0, 450, 300, 50);
  viewbookedhotels.setForeground(Color.white);
viewbookedhotels.setFont(new Font("Tahoma",Font.PLAIN,20));
viewbookedhotels.setMargin(new Insets(0,0,0,100));
viewbookedhotels.addActionListener(this);
        p2.add( viewbookedhotels);
        
       destinations = new JButton("Destinations");
 destinations.setBackground( new Color(0,0,102)); // Corrected background color
  destinations.setBounds(0, 500, 300, 50);
   destinations.setForeground(Color.white);
 destinations.setFont(new Font("Tahoma",Font.PLAIN,20));
 destinations.setMargin(new Insets(0,0,0,120));
destinations.addActionListener(this);
 p2.add( destinations);
        
        selectdestinations = new JButton(" Select Destinations");
  selectdestinations.setBackground( new Color(0,0,102)); // Corrected background color
   selectdestinations.setBounds(0, 550, 300, 50);
    selectdestinations.setForeground(Color.white);
  selectdestinations.setFont(new Font("Tahoma",Font.PLAIN,20));
  selectdestinations.setMargin(new Insets(0,0,0,120));
 selectdestinations.addActionListener(this);
 p2.add(  selectdestinations);

        
         payment = new JButton(" Payment");
payment.setBackground( new Color(0,0,102)); // Corrected background color
payment.setBounds(0, 600, 300, 50);
  payment.setForeground(Color.white);
 payment.setFont(new Font("Tahoma",Font.PLAIN,20));
payment.setMargin(new Insets(0,0,0,150));
payment.addActionListener(this);
        p2.add( payment);
        
      JButton about = new JButton("About");
about.setBackground( new Color(0,0,102)); // Corrected background color
about.setBounds(0, 650, 300, 50);
  about.setForeground(Color.white);
 about.setFont(new Font("Tahoma",Font.PLAIN,20));
about.setMargin(new Insets(0,0,0,170));
        p2.add(about);   
        
        lines = new JButton(":::");
  lines.setBackground( new Color(0,0,102)); // Corrected background color
   lines.setBounds(1450, 10, 100, 40);
    lines.setForeground(Color.white);
    lines .setBorder(BorderFactory.createEmptyBorder());
  lines.setFont(new Font("Tahoma",Font.PLAIN,20));
 lines.addActionListener(this);
 p1.add(lines);


           
                
       ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
           Image i5 = i4.getImage().getScaledInstance(1650,1000,Image.SCALE_DEFAULT);
           ImageIcon i6 = new ImageIcon(i5);
           JLabel image = new JLabel(i6);
           image.setBounds(0,0,1650,1000);
          add(image);  
          
           JLabel text = new JLabel("Travel & Tourism Management");
       text.setBounds(650,00, 300, 50);
       text.setForeground(Color.white);
       text.setFont(new Font("raleway",Font.PLAIN,35));
        p1.add(text);
        

        
        
       
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==addPersonalDetails){
            new addcustomer(username);
            
        }else if (ae.getSource()== viewPersonalDetails){
            new  viewcustomer(username);
            
        }else if (ae.getSource()== updatePersonalDetails){
            new updatecustomer(username);
            
        }else if (ae.getSource()== checkpackages){
            new checkpackage();
        }else if (ae.getSource()== bookpackage){
            new bookpackage(username);
            
       }else if (ae.getSource()== viewpackage){
            new viewpackage(username);
       }else if (ae.getSource()== viewhotels){
            new checkhotel();
       }else if (ae.getSource()==destinations ){
            new destinations();
    }else if (ae.getSource()==selectdestinations ){
            new selectdestination();
    }else if (ae.getSource()==lines ){
            new lines();
    }else if (ae.getSource()==payment ){
            new payment();
    } else if (ae.getSource() == lines ) {
        JOptionPane.showMessageDialog(null, "Logout successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }else if (ae.getSource()==bookhotels ){
            new bookHotel(username);
    }else if (ae.getSource()==viewbookedhotels ){
            new viewbookedhotel(username);
    }else if (ae.getSource()==deletePersonalDetails ){
            new DeleteDetails(username);
    }}
    public static void main (String[]args){
        new dashboard("");
    }
    
}
