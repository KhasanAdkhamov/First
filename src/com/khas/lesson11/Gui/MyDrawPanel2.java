package com.khas.lesson11.Gui;

import javax.swing.*;
import java.awt.*;

public class MyDrawPanel2 extends JPanel {

    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gradientPaint = new GradientPaint(70, 70, Color.blue, 150, 150, Color.orange);
        g2d.setPaint(gradientPaint);
        g2d.fillOval(70,70,100,100);


    }
}
