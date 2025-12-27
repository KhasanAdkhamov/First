package com.khas.lesson11.Gui;

import javax.swing.*;
import java.awt.*;

public class MyDrawPanel395 extends JPanel {

    public void paintComponent(Graphics g) {
        g.fillRect(0,0, this.getWidth(), this.getHeight());
        // «Сделай ширину прямоугольника, как у панели
        // this.Width, и высоту такую же
        //как упанели (this.height())».

        int red = (int) (Math.random() * 255);
        int green = (int) (Math.random() * 255);
        int blue = (int) (Math.random() * 255);
        Color randomColor = new Color(red, green, blue);

        g.setColor(randomColor);
        g.fillOval(70, 70, 100, 100);
    }
}
