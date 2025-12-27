package com.khas.lesson13;

import javax.swing.*;
import java.awt.*;

public class TestComp {
    public static void main(String[] args) {
       TestComp testComp = new TestComp();
       testComp.go();
    }

    public void go() {
        JFrame frame = new JFrame();
        JPanel jPanel = new JPanel();
        jPanel.setBackground(Color.darkGray);
        frame.getContentPane().add(BorderLayout.EAST, jPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton jButton = new JButton("click me");
        jPanel.add(jButton);
        JTextField jTextField = new JTextField("enter name", 20);
        System.out.println(jTextField.getText());
        jTextField.setText("");
        jTextField.selectAll();
        jTextField.requestFocus();
        jPanel.add(jTextField);
        frame.setSize(300,300);
        frame.setVisible(true);
    }
}
