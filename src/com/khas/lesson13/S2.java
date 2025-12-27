package com.khas.lesson13;

import javax.swing.*;
import java.awt.*;

public class S2 {
    public static void main(String[] args) {
        S2 s2 = new S2();
        s2.go();
    }
    public void go() {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        panel.setBackground(Color.darkGray);
        JButton button = new JButton("tesugi");
        JButton buttonTwo = new JButton("watari");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(BorderLayout.CENTER, button);
        panel.add(buttonTwo);
        frame.getContentPane().add(BorderLayout.NORTH, panel);
        frame.setSize(300, 300);
        frame.setVisible(true);
    }
}
