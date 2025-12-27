package com.khas.lesson13;

import javax.swing.*;
import java.awt.*;

public class S3 {
    public static void main(String[] args) {
        S3 s3 = new S3();
        s3.go();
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
        frame.getContentPane().add(BorderLayout.EAST, panel);
        frame.setSize(300, 300);
        frame.setVisible(true);
    }
}
