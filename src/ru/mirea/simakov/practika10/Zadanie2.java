package ru.mirea.simakov.practika10;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Zadanie2 {
    public static void main(String[] args) {
        JFrame f = new JFrame("Hello Swing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(360, 200);
        f.setLayout(new FlowLayout());
        String[] countries = {"Australia", "China", "England", "Russia"};
        JComboBox<String> box = new JComboBox<>(countries);
        JLabel info = new JLabel(" ");
        f.add(box);
        f.add(info);

        box.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = (String) box.getSelectedItem();
                if (c.equals("Australia")) info.setText("Australia: Canberra");
                if (c.equals("China"))     info.setText("China: Beijing");
                if (c.equals("England"))   info.setText("England: London");
                if (c.equals("Russia"))    info.setText("Russia: Moscow");
            }
        });
        box.setSelectedIndex(0);
        f.setVisible(true);
    }
}
