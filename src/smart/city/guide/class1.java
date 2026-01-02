
package smart.city.guide;

import javax.swing.*;
import java.awt.*;

public class class1 extends JFrame implements Runnable {
    Thread thread;
    class1(){
//            setSize(1200,600);
//            setLocation(200,100);
           ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/travel-icon-free.png"));
           Image i2 = i1.getImage().getScaledInstance(1200,600,Image.SCALE_DEFAULT);
           ImageIcon i3 = new ImageIcon(i2);
           JLabel image  = new JLabel(i3);
           add(image);
           
           
           setVisible(true);
           thread =new Thread(this);
           thread.start(); 
    }
    
    public void run(){
        try{
            Thread.sleep(9000);
            // new login();
              setVisible(false);
              new login();
        } catch (Exception e) {};
            
        
    }
    public static void main(String[] args){
        class1 frame = new class1();
        int x =1;
        for(int i=1;i<=600;x+=2,i++){
            frame.setLocationRelativeTo(null);
            frame.setSize(x,i+1);
            try{
                Thread.sleep(2);
            }catch(Exception e){}
            
        }
        }
       
    }
    
    

