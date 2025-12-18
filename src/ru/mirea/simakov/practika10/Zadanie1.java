package ru.mirea.simakov.practika10;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Zadanie1 {
    public static void main(String[] args) {
        JFrame f = new JFrame("Calc");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(420, 140);
        f.setLayout(new FlowLayout());
        JTextField a = new JTextField(8);
        JTextField b = new JTextField(8);
        JButton plus = new JButton("+");
        JButton minus = new JButton("-");
        JButton mul = new JButton("*");
        JButton div = new JButton("/");
        f.add(new JLabel("A:")); f.add(a);
        f.add(new JLabel("B:")); f.add(b);
        f.add(plus); f.add(minus); f.add(mul); f.add(div);

        ActionListener handler = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double x = Double.parseDouble(a.getText().trim());
                    double y = Double.parseDouble(b.getText().trim());
                    double r = 0;
                    String cmd = e.getActionCommand();
                    if (cmd.equals("+")) r = x + y;
                    if (cmd.equals("-")) r = x - y;
                    if (cmd.equals("*")) r = x * y;
                    if (cmd.equals("/")) r = x / y;
                    JOptionPane.showMessageDialog(f, "Result = " + r);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Error in Numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        plus.addActionListener(handler);
        minus.addActionListener(handler);
        mul.addActionListener(handler);
        div.addActionListener(handler);
        f.setVisible(true);
    }
}
