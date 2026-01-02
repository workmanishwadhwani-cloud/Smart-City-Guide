package smart.city.guide;

import javax.swing.*;
import java.awt.*;

public class loading extends JFrame implements Runnable {
    Thread t;
    JProgressBar bar;
    String username;

    public void run() {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = bar.getMaximum();//100
                int value = bar.getValue();

                if (value < max) { //101 < 100
                    bar.setValue(bar.getValue() + 1);
                } else {
                    setVisible(false);
                    new dashboard(username);
                }
                Thread.sleep(10);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    loading(String username) {
        this.username = username;
        t = new Thread(this);

        setBounds(500, 200, 650, 400);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel text = new JLabel("Travel & Tourism Management");
        text.setBounds(100, 20, 600, 40);
        text.setForeground(Color.black);
        text.setFont(new Font("Raleway", Font.BOLD, 34));
        add(text);

        bar = new JProgressBar(); // Remove the type declaration here
        bar.setBounds(190, 100, 300, 35);
        bar.setStringPainted(true);
        add(bar);

        JLabel loading = new JLabel("Loading please wait...");
        loading.setBounds(190, 140, 150, 30);
        loading.setForeground(Color.red);
        loading.setFont(new Font("Raleway", Font.BOLD, 16));
        add(loading);

        JLabel lblusername = new JLabel("welcome"  +   username);
        lblusername.setBounds(20, 310, 400, 40);
        lblusername.setForeground(Color.blue);
        lblusername.setFont(new Font("Raleway", Font.BOLD, 16));
        add(lblusername);

        t.start();
        setVisible(true);
    }

    public static void main(String[] agrs) {
        new loading("");
    }
}

