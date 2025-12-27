package com.khas.lesson11.Gui;

import javax.swing.*;
import java.awt.*;

public class MyDrawPanel extends JPanel {
   // public void paintComponent(Graphics g) {
   //     g.setColor(Color.red);
   //     g.fillRect(20,30,100,120);
   // }

    public void paintComponent(Graphics g) {
        Image image = new ImageIcon("Аня.jpg").getImage();
        g.drawImage(image, 5,5, this);

    }
}
