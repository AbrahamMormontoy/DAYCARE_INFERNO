package org.example;

import org.example.GameState.GameStateSelector;

import javax.swing.*;

public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        GameStateSelector gameState = new GameStateSelector();
        Map panel = new Map(gameState);
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
        panel.requestFocusInWindow();
    }
}