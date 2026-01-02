package smart.city.guide;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class destinations extends JFrame implements Runnable,ActionListener{
    JLabel[] label = new JLabel[5];
    Thread t1;
    JLabel caption;
    JButton back;

    public void run() {
        String[] text = new String[]{"MUMBAI", "DUBAI","PUNE", "SINGAPORE", "GOA"};

        try {
            for (int i = 0; i < 5; i++) {
                caption.setText(text[i]);
                label[i].setVisible(true);
                Thread.sleep(1000);
                label[i].setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    destinations() {
        setBounds(500, 200, 800, 600);

        caption = new JLabel();
        caption.setBounds(50, 500, 1000, 70);
        caption.setFont(new Font("Tahoma", Font.PLAIN, 40));
        caption.setForeground(Color.white);
        add(caption);
        
         back= new JButton("Back");
    back.setBackground(Color.lightGray);
    back.setForeground(Color.white);
    back.setBounds(700, 535, 100, 25);
    back.addActionListener(this);
    add(back);

        for (int i = 0; i < 5; i++) {
            ImageIcon imageIcon = new ImageIcon(getClass().getResource("/icons/destttt" + (i + 1) + ".jpg"));
            Image image = imageIcon.getImage().getScaledInstance(800, 600, Image.SCALE_DEFAULT);
            ImageIcon scaledIcon = new ImageIcon(image);
            label[i] = new JLabel(scaledIcon);
            label[i].setBounds(0, 0, 800, 600);
            label[i].setVisible(false); // Initially hide all labels
            add(label[i]);
        }

        t1 = new Thread(this);
        t1.start();
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae ){
        setVisible(false);
    }

    public static void main(String[] args) {
        new destinations();
    }
}
