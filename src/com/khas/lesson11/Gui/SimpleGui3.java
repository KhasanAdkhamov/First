package com.khas.lesson11.Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleGui3 implements ActionListener {
   JFrame frame;
   JButton colorButton;
   JButton label;

    public static void main(String[] args) {
       SimpleGui3 gui3 = new SimpleGui3();
        gui3.go();
    }

    public void go() {
        frame = new JFrame();
        colorButton = new JButton("Change colors");
        label = new JButton("label click");
        colorButton.addActionListener(this);
        label.addActionListener(this);

        MyDrawPanel395 myDrawPanel395 = new MyDrawPanel395();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.getContentPane().add(BorderLayout.CENTER, myDrawPanel395);
        frame.getContentPane().add(BorderLayout.SOUTH, colorButton);
        frame.getContentPane().add(BorderLayout.WEST, label);

        frame.setSize(300, 300);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == colorButton) {
            frame.repaint();
        } else {
            label.setText("i have been clicked");
        }
    }
}
