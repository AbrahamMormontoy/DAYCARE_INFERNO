package org.example;

import org.example.GameScreens.*;
import org.example.GameState.GameStateSelector;

import javax.swing.*;

/**
 * Main class that initializes the game and manages the game state transitions
 */
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("DAYCARE INFERNO");

        GameStateSelector gameState = new GameStateSelector();
        GameStateSelector prevState = new GameStateSelector();

        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);

        prevState.setCurrentGameState(gameState.getCurrentGameState());

        SwingUtilities.invokeLater(() -> {
            FrameManager.initializeFrame(gameState, frame);
        });

        while (true) {
            GameStateSelector.GameStates state = gameState.getCurrentGameState();

            if (state == GameStateSelector.GameStates.GameRunning && prevState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning) {
                prevState.setCurrentGameState(GameStateSelector.GameStates.GameRunning);
                SwingUtilities.invokeLater(() -> {
                    FrameManager.switchToGameRunning(frame, gameState);
                });

            } else if ((state == GameStateSelector.GameStates.GameOver ||
                    state == GameStateSelector.GameStates.GameWon) &&
                    (prevState.getCurrentGameState() == GameStateSelector.GameStates.GameRunning)) {

                prevState.setCurrentGameState(gameState.getCurrentGameState());
                MenuScreen.MenuMode menuMode = (state == GameStateSelector.GameStates.GameOver)
                        ? MenuScreen.MenuMode.GameOver
                        : MenuScreen.MenuMode.YouWin;

                SwingUtilities.invokeLater(() -> {
                    FrameManager.switchToEndMenu(frame, menuMode, gameState);
                });

            } else if (state == GameStateSelector.GameStates.MainMenu && !prevState.getCurrentGameState().equals(GameStateSelector.GameStates.MainMenu)) {
                prevState.setCurrentGameState(GameStateSelector.GameStates.MainMenu);
                SwingUtilities.invokeLater(() -> {
                    FrameManager.switchToStartScreen(frame, gameState);
                });

            } else if (state == GameStateSelector.GameStates.HowToPlay && !prevState.getCurrentGameState().equals(GameStateSelector.GameStates.HowToPlay)) {
                prevState.setCurrentGameState(GameStateSelector.GameStates.HowToPlay);
                SwingUtilities.invokeLater(() -> {
                    FrameManager.switchToHowToPlay(frame, gameState);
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