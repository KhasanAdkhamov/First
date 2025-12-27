package com.khas.lesson13;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JtextArea1 implements ActionListener {
   JTextArea text;

    public static void main(String[] args) {
        JtextArea1 jTextArea = new JtextArea1();
        jTextArea.go();
    }

    public void go() {
        JFrame frame = new JFrame();
        JPanel jPanel = new JPanel();
        JButton jButton = new JButton("click me");
        jPanel.add(jButton);
        text = new JTextArea(10, 20);
        text.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(text);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jPanel.add(scrollPane);
        jButton.addActionListener(this);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(BorderLayout.NORTH, jPanel);
        frame.add(BorderLayout.SOUTH, jButton);
        frame.setSize(500, 500);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        text.append("clicked me\n");
    }
}
