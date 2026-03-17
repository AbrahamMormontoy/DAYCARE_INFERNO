package org.example;

import org.example.GameScreens.*;
import org.example.GameState.GameStateSelector;

import javax.swing.*;

public class TestMap {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");
        GameStateSelector gameState = new GameStateSelector();

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);

        // Track which screen is currently being shown
        final boolean[] showingGame = {false};
        final boolean[] showingMenu = {false};
        final boolean[] showingStart = {false};
        final boolean[] showingHowToPlay = {false};

        // Show start screen initially
        showingStart[0] = true;
        SwingUtilities.invokeLater(() -> {
            StartScreen startScreen = new StartScreen(gameState, frame,
                    () -> gameState.setCurrentGameStateRunning());
            frame.add(startScreen);
            frame.pack();
            frame.revalidate();
            frame.repaint();
        });

        while (true) {
            GameStateSelector.GameStates state = gameState.getCurrentGameState();

            if (state == GameStateSelector.GameStates.GameRunning && !showingGame[0]) {
                showingGame[0] = true;
                showingMenu[0] = false;
                showingStart[0] = false;
                showingHowToPlay[0] = false;
                SwingUtilities.invokeLater(() -> {
                    frame.getContentPane().removeAll();
                    Map panel = new Map(gameState);
                    frame.add(panel);
                    frame.pack();
                    frame.revalidate();
                    frame.repaint();
                    panel.requestFocusInWindow();
                    panel.StartGame();
                });

            } else if ((state == GameStateSelector.GameStates.GameOver ||
                    state == GameStateSelector.GameStates.GameWon) && !showingMenu[0]) {
                showingMenu[0] = true;
                showingGame[0] = false;
                showingStart[0] = false;
                showingHowToPlay[0] = false;
                MenuScreen.MenuMode menuMode = (state == GameStateSelector.GameStates.GameOver)
                        ? MenuScreen.MenuMode.GameOver
                        : MenuScreen.MenuMode.YouWin;
                SwingUtilities.invokeLater(() -> {
                    frame.getContentPane().removeAll();
                    MenuScreen menuScreen = new MenuScreen(menuMode, gameState, frame,
                            () -> gameState.setCurrentGameStateRunning(),
                            () -> gameState.setCurrentGameStateMainMenu());
                    frame.add(menuScreen);
                    frame.revalidate();
                    frame.repaint();
                });

            } else if (state == GameStateSelector.GameStates.MainMenu && !showingStart[0]) {
                showingStart[0] = true;
                showingGame[0] = false;
                showingMenu[0] = false;
                showingHowToPlay[0] = false;
                SwingUtilities.invokeLater(() -> {
                    frame.getContentPane().removeAll();
                    StartScreen startScreen = new StartScreen(gameState, frame,
                            () -> gameState.setCurrentGameStateRunning());
                    frame.add(startScreen);
                    frame.revalidate();
                    frame.repaint();
                });

            } else if (state == GameStateSelector.GameStates.HowToPlay && !showingHowToPlay[0]) {
                showingHowToPlay[0] = true;
                showingGame[0] = false;
                showingMenu[0] = false;
                showingStart[0] = false;
                SwingUtilities.invokeLater(() -> {
                    frame.getContentPane().removeAll();
                    HowToPlayScreen howToPlayScreen = new HowToPlayScreen(frame,
                            () -> gameState.setCurrentGameStateMainMenu());
                    frame.add(howToPlayScreen);
                    frame.revalidate();
                    frame.repaint();
                });
            }

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}