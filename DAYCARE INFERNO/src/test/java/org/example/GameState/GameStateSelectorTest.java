package org.example.GameState;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Implement Test cases for the GameStateSelector class.
 * This will include testing the getCurrentGameState method, setCurrentGameState method, set
 */
public class GameStateSelectorTest {
    private GameStateSelector gameStateSelector;

    /**
     * Set up the test cases by making a game state selector object before the tests.
     */
    @BeforeEach
    void setUp() {
        gameStateSelector = new GameStateSelector();
    }

    /**
     * Test getCurrentGameState method to ensure it returns the correct initial state of the game.
     */
    @Test
    void getCurrentGameStateTest() {
        GameStateSelector.GameStates currentState = gameStateSelector.getCurrentGameState();
        assertNotNull(currentState);
        assertEquals(GameStateSelector.GameStates.MainMenu, currentState);
    }

    /**
     * Test all possible game states to check if setCurrentGameState set them correctly.
     */
    @Test
    void setCurrentGameStateTest() {
        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.MainMenu);
        assertEquals(GameStateSelector.GameStates.MainMenu, gameStateSelector.getCurrentGameState());

        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.GameOver);
        assertEquals(GameStateSelector.GameStates.GameOver, gameStateSelector.getCurrentGameState());

        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.GameRunning);
        assertEquals(GameStateSelector.GameStates.GameRunning, gameStateSelector.getCurrentGameState());

        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.GamePaused);
        assertEquals(GameStateSelector.GameStates.GamePaused, gameStateSelector.getCurrentGameState());

        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.GameWon);
        assertEquals(GameStateSelector.GameStates.GameWon, gameStateSelector.getCurrentGameState());

        gameStateSelector.setCurrentGameState(GameStateSelector.GameStates.HowToPlay);
        assertEquals(GameStateSelector.GameStates.HowToPlay, gameStateSelector.getCurrentGameState());
    }

    /**
     * Test setCurrentGameStatePaused method to check it sets the game state to paused.
     */
    @Test
    void setCurrentGameStatePausedTest() {
        gameStateSelector.setCurrentGameStatePaused();
        assertEquals(GameStateSelector.GameStates.GamePaused, gameStateSelector.getCurrentGameState());
    }

    /**
     * Test setCurrentGameStateRunning method to check it sets the game state to running.
     */
    @Test
    void setCurrentGameStateRunningTest() {
        gameStateSelector.setCurrentGameStateRunning();
        assertEquals(GameStateSelector.GameStates.GameRunning, gameStateSelector.getCurrentGameState());
    }

    /**
     * Test setCurrentGameStateGameOver method to check it sets the game state to game over.
     */
    @Test
    void setCurrentGameStateGameOverTest() {
        gameStateSelector.setCurrentGameStateGameOver();
        assertEquals(GameStateSelector.GameStates.GameOver, gameStateSelector.getCurrentGameState());
    }

    /**
     * Test setCurrentGameStateGameWon method to check it sets the game state to game won.
     */
    @Test
    void setCurrentGameStateGameWonTest() {
        gameStateSelector.setCurrentGameStateGameWon();
        assertEquals(GameStateSelector.GameStates.GameWon, gameStateSelector.getCurrentGameState());
    }

    /**
     * Test setCurrentGameStateMainMenu method to check it sets the game state to main menu.
     */
    @Test
    void setCurrentGameStateMainMenuTest() {
        gameStateSelector.setCurrentGameStateMainMenu();
        assertEquals(GameStateSelector.GameStates.MainMenu, gameStateSelector.getCurrentGameState());
    }
}
