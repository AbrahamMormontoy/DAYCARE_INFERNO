package org.example.GameScreens;

import org.example.GameState.GameStateSelector;

import javax.swing.*;

/**
 * Class that manages the different screens of the game, including the start screen, game running screen, and end menu screen.
 */
public class FrameManager {

    /**
     * Initializes the frame to the start screen
     * @param gameState current game state
     * @param frame active frame object
     */
    public static void initializeFrame(GameStateSelector gameState, JFrame frame) {
        StartScreen startScreen = new StartScreen(gameState, frame,
                () -> gameState.setCurrentGameStateRunning());
        frame.add(startScreen);
        frame.pack();
        frame.revalidate();
        frame.repaint();
    }

    /**
     * Removes current panel and replaces it with a running game Map
     * @param gameState current game state
     * @param frame active frame object
     */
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

    /**
     * Removes current panel and replaces it with an End Screen
     * @param gameState current game state
     * @param frame active frame object
     * @param menuMode the mode of the end menu to display (win or lose)
     */
    public static void switchToEndMenu(JFrame frame, MenuScreen.MenuMode menuMode, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        MenuScreen menuScreen = new MenuScreen(menuMode, gameState, frame,
                () -> gameState.setCurrentGameStateRunning(),
                () -> gameState.setCurrentGameStateMainMenu());
        frame.add(menuScreen);
        frame.revalidate();
        frame.repaint();
    }

    /**
     * Removes current panel and replaces it with start screen
     * @param gameState current game state
     * @param frame active frame object
     */
    public static void switchToStartScreen(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        StartScreen startScreen = new StartScreen(gameState, frame,
                () -> gameState.setCurrentGameStateRunning());
        frame.add(startScreen);
        frame.revalidate();
        frame.repaint();
    }

    /**
     * Removes current panel and replaces it with HowToPlay screen
     * @param gameState current game state
     * @param frame active frame object
     */
    public static void switchToHowToPlay(JFrame frame, GameStateSelector gameState) {
        frame.getContentPane().removeAll();
        HowToPlayScreen howToPlayScreen = new HowToPlayScreen(frame,
                () -> gameState.setCurrentGameStateMainMenu());
        frame.add(howToPlayScreen);
        frame.revalidate();
        frame.repaint();
    }
}