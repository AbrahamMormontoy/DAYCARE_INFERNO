package org.example;

import org.example.GameState.GameStateSelector;

import javax.swing.*;

public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        GameStateSelector gameState = new GameStateSelector();

        startGame(frame, gameState);
    }

    public static void startGame(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();

        Map panel = new Map(gameState);
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
        panel.requestFocusInWindow();

        gameState.setCurrentGameStateRunning();
        panel.StartGame();

        new Thread(() -> {
            while (true) {
                GameStateSelector.GameStates state = gameState.getCurrentGameState();

                if (state == GameStateSelector.GameStates.GameOver ||
                        state == GameStateSelector.GameStates.GameWon) {

                    MenuScreen.MenuMode menuMode = (state == GameStateSelector.GameStates.GameOver)
                            ? MenuScreen.MenuMode.GameOver
                            : MenuScreen.MenuMode.YouWin;

                    SwingUtilities.invokeLater(() -> {
                        frame.getContentPane().removeAll();
                        MenuScreen menuScreen = new MenuScreen(menuMode, gameState, frame, () -> startGame(frame, gameState));
                        frame.add(menuScreen);
                        frame.revalidate();
                        frame.repaint();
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
        }).start();
    }
}