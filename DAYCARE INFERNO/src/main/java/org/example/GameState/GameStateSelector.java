package org.example.GameState;

/**
 * Game State Selector
 * Manages the current state of the game
 * */

public class GameStateSelector {

    /**
    * Enumerator of the 5 possible Game States
    * */
    public enum GameStates {
        MainMenu,
        GameOver,
        GameRunning,
        GamePaused,
        GameWon,
        HowToPlay,
    }

    private volatile GameStates currentGameState;

    /**
     * Set current game state when running to the main menu
     * */
    public GameStateSelector() {
        currentGameState = GameStates.MainMenu;
    }

    /**
     * Get the current game state
     * @return current game state
     * */
    public GameStates getCurrentGameState() {
        return currentGameState;
    }

    /**
     * Set current game state
     * @param currentGameState of type GameStates
     * */
    public void setCurrentGameState(GameStates currentGameState) {
        this.currentGameState = currentGameState;
    }

    /**
     * Sets current game state to game paused
     * */
    public void setCurrentGameStatePaused() {
        this.currentGameState = GameStates.GamePaused;
    }

    /**
     * Sets current game state to game running
     * */
    public void setCurrentGameStateRunning() {
        this.currentGameState = GameStates.GameRunning;
    }

    /**
     * Sets current game state to game over
     * */
    public void setCurrentGameStateGameOver() {
        this.currentGameState = GameStates.GameOver;
    }

    /**
     * Sets current game state to game won
     * */
    public void setCurrentGameStateGameWon() {
        this.currentGameState = GameStates.GameWon;
    }

    /**
     * Sets current game state to main menu
     * */
    public void setCurrentGameStateMainMenu() {
        this.currentGameState = GameStates.MainMenu;
    }

    /**
     * Sets current game state to how to play     
    */
    public void setCurrentGameStateHowToPlay() {
        this.currentGameState = GameStates.HowToPlay;
    }
     
}
