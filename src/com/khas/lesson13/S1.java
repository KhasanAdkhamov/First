package com.khas.lesson13;

import javax.swing.*;
import java.awt.*;

public class S1 {
    public static void main(String[] args) {
        S1 s1 = new S1();
        s1.go();
    }

    public void go() {
        JFrame frame = new JFrame();
        JPanel jPanel = new JPanel();
        jPanel.setBackground(Color.darkGray);
        JButton button = new JButton("tesuji");
        JButton buttonTwo = new JButton("watari");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(BorderLayout.NORTH, button);
        jPanel.add(buttonTwo);
        frame.getContentPane().add(BorderLayout.SOUTH, jPanel);
        frame.setSize(300, 300);
        frame.setVisible(true);
    }
    //3E
}
