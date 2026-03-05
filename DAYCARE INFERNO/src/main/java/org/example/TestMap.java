package org.example;

import javax.swing.*;
import java.awt.*;


public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        Map panel = new Map();
        panel.setPreferredSize(new Dimension(768, 768));
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}
