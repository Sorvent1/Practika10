package ru.mirea.simakov.practika10;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Zadanie4 {
    static JTextField display = new JTextField();
    static String left = "";
    static String right = "";
    static String op = "";

    public static void main(String[] args) {
        JFrame f = new JFrame("Simple Calculator");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(360, 300);
        f.setLayout(new BorderLayout());
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setText("");
        f.add(display, BorderLayout.NORTH);
        JPanel p = new JPanel(new GridLayout(4, 4, 6, 6));
        String[] keys = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0",".","=","+"
        };
        for (String k : keys) {
            JButton b = new JButton(k);
            b.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    press(k);
                }
            });
            p.add(b);
        }
        f.add(p, BorderLayout.CENTER);
        f.setVisible(true);
    }

    static void press(String k) {
        if ("+-*/".contains(k)) {
            op = k;
            display.setText(left + " " + op + " ");
            return;
        }
        if (k.equals("=")) {
            try {
                double a = Double.parseDouble(left);
                double b = Double.parseDouble(right);
                double r = 0;
                if (op.equals("+")) r = a + b;
                if (op.equals("-")) r = a - b;
                if (op.equals("*")) r = a * b;
                if (op.equals("/")) r = a / b;
                display.setText("" + r);
                left = "" + r;
                right = "";
                op = "";
            } catch (Exception ex) {
                display.setText("Error");
                left = ""; right = ""; op = "";
            }
            return;
        }
        if (op.isEmpty()) {
            left += k;
            display.setText(left);
        } else {
            right += k;
            display.setText(left + " " + op + " " + right);
        }
    }
}

