package org.example;

import javax.swing.*;
import java.awt.*;

public class Map extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Draw Axes
        int width = getWidth();
        int height = getHeight();
        g2d.setColor(Color.BLACK);
        // X-axis
        g2d.drawLine(0, height / 2, width, height / 2);
        // Y-axis
        g2d.drawLine(width / 2, 0, width / 2, height);
    }
}
