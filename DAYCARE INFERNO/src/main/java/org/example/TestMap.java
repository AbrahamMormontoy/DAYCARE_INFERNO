package org.example;

import javax.swing.*;


public class TestMap {
    public static void main(String[] args) {
            JFrame frame = new JFrame("DAYCARE INFERNO");
            Map panel = new Map();
            frame.add(panel);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.setVisible(true);
            panel.requestFocusInWindow();
    }
}
