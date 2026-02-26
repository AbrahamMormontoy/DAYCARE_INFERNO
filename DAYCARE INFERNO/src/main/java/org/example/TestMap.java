package org.example;

import javax.swing.*;


public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        Map panel = new Map();
        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
