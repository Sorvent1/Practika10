package ru.mirea.simakov.practika10;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Zadanie3 {
    public static void main(String[] args) {
        JFrame f = new JFrame("Hello Swing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(520, 260);
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");
        file.add(save);
        file.add(exit);
        JMenu edit = new JMenu("Edit");
        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem paste = new JMenuItem("Paste");
        edit.add(copy);
        edit.add(cut);
        edit.add(paste);
        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");
        help.add(about);
        bar.add(file);
        bar.add(edit);
        bar.add(help);
        f.setJMenuBar(bar);
        JPanel top = new JPanel(new FlowLayout());
        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");
        top.add(b1);
        top.add(b2);
        JTextArea area = new JTextArea("This is the area you can write text.", 5, 40);
        JScrollPane sp = new JScrollPane(area);
        f.add(top, BorderLayout.NORTH);
        f.add(sp, BorderLayout.CENTER);
        exit.addActionListener(e -> System.exit(0));

        save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(f, "Save clicked");
            }
        });

        copy.addActionListener(e -> area.copy());
        cut.addActionListener(e -> area.cut());
        paste.addActionListener(e -> area.paste());
        about.addActionListener(e ->
                JOptionPane.showMessageDialog(f, "Menu + buttons + text area"));
        b1.addActionListener(e -> area.append("\nButton 1 clicked"));
        b2.addActionListener(e -> area.append("\nButton 2 clicked"));
        f.setVisible(true);
    }
}

