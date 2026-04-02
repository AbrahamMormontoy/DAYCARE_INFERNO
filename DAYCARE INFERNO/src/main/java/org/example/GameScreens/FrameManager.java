package org.example.GameScreens;

import org.example.GameState.GameStateSelector;

import javax.swing.*;

public class FrameManager {
    public static void initializeFrame(GameStateSelector gameState, JFrame frame) {
        StartScreen startScreen = new StartScreen(gameState, frame,
                () -> gameState.setCurrentGameStateRunning());
        frame.add(startScreen);
        frame.pack();
        frame.revalidate();
        frame.repaint();
    }

    public static void switchToGameRunning(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        Map panel = new Map(gameState);
        frame.add(panel);
        frame.pack();
        frame.revalidate();
        frame.repaint();
        panel.requestFocusInWindow();
        panel.StartGame();
    }

    public static void switchToEndMenu(JFrame frame, MenuScreen.MenuMode menuMode, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        MenuScreen menuScreen = new MenuScreen(menuMode, gameState, frame,
                () -> gameState.setCurrentGameStateRunning(),
                () -> gameState.setCurrentGameStateMainMenu());
        frame.add(menuScreen);
        frame.revalidate();
        frame.repaint();
    }

    public static void switchToStartScreen(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        StartScreen startScreen = new StartScreen(gameState, frame,
                () -> gameState.setCurrentGameStateRunning());
        frame.add(startScreen);
        frame.revalidate();
        frame.repaint();
    }

    public static void switchtoHowToPlay(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        HowToPlayScreen howToPlayScreen = new HowToPlayScreen(frame,
                () -> gameState.setCurrentGameStateMainMenu());
        frame.add(howToPlayScreen);
        frame.revalidate();
        frame.repaint();
    }
}