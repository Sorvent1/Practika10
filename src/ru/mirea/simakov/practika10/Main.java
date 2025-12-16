package ru.mirea.simakov.practika10;

import java.awt.*;
import java.awt.event.*;


public class Main{
    public static void main(String[] args) {
        Frame f=new Frame("ActionListener Example");
        final TextField tf=new TextField();
        tf.setBounds(50,50, 150,20);
        class ActionListenerExample implements ActionListener{
            @Override
            public void actionPerformed(ActionEvent e){
                tf.setText("Добро пожаловать в мир Джава.");
            }}
            Button b=new Button("Click Here");
        b.setBounds(50,100,60,30);
        b.addActionListener(new ActionListenerExample());
        f.add(b);f.add(tf);
        f.setSize(400,400);
        f.setLayout(null);
        f.setVisible(true);
    }
}