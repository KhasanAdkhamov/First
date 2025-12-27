package com.khas.lesson11.Gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui4TwoButtons {
    JFrame frame;
    JLabel label;

    public static void main(String[] args) {
        Gui4TwoButtons gui4TwoButtons = new Gui4TwoButtons();
        gui4TwoButtons.go();
    }

    public void go() {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JButton button = new JButton("change circle");
        button.addActionListener(new ColorListener());
        label = new JLabel("I'm label");
        MyDrawPanel395 myDrawPanel395 = new MyDrawPanel395();
        frame.getContentPane().add(BorderLayout.CENTER, myDrawPanel395);
        JButton labelButton = new JButton("change label");
        labelButton.addActionListener(new LabelListener());
        frame.getContentPane().add(BorderLayout.EAST, labelButton);
        frame.getContentPane().add(BorderLayout.SOUTH, button);
        frame.getContentPane().add(BorderLayout.WEST, label);
        frame.setVisible(true);
        frame.setSize(500,500);
    }

    class ColorListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            frame.repaint();
        }
    }

    class LabelListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            label.setText("ouch");
        }
    }

}
