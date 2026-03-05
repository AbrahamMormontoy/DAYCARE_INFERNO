package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Map extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {

        int width = getWidth();
        int height = getHeight();
        int sqHeight = height / 64;
        int sqWidth = width / 64;

        super.paintComponent(g);
        RoomData room = new RoomData(width);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.BLACK);
        for  (int i = 1; i <= 64; i++) {
            g2d.drawLine(0, i * sqHeight, width, i * sqHeight);
            g2d.drawLine(i * sqWidth, 0, i * sqWidth, height);
        }

        for (Rectangle wall : room.getWalls()) {
            g2d.fill(wall);
        }

    }
}
