package org.example;

import org.example.GameState.GameStateSelector;

import javax.swing.*;
import java.awt.*;

public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        GameStateSelector gameState = new GameStateSelector();

        Map panel = new Map(gameState);
        MenuScreen gameOverScreen = new MenuScreen(MenuScreen.MenuMode.GameOver, gameState, frame);

        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setResizable(false);
        frame.setVisible(true);
        panel.requestFocusInWindow();

        panel.StartGame();

        while (true) {
            GameStateSelector.GameStates state = gameState.getCurrentGameState();

            if (state == GameStateSelector.GameStates.GameOver) {
                SwingUtilities.invokeLater(() -> {
                    frame.remove(panel);
                    frame.add(gameOverScreen);
                    frame.revalidate();
                    frame.repaint();
                    System.out.println("Frame size: " + frame.getSize());
                    System.out.println("GameOver screen size: " + gameOverScreen.getSize());
                    System.out.println("GameOver screen visible: " + gameOverScreen.isVisible());
                });
                break;
            }
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}