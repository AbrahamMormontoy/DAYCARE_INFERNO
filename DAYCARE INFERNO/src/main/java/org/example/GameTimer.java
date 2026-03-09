package org.example;

/**
 * Timer for the game that checks the game over
 */
public class GameTimer {
    private int startTime;
    private int maxTime = 300; // 5 minutes in seconds
    private GameStateSelector gameState;

    /**
     * Creates a timer and starts it
     * @param gameState check the game state for game over conditions
    */
    public GameTimer(GameStateSelector gameState) {
        this.gameState = gameState;
        startTime = (int) (System.currentTimeMillis() / 1000);
    }

    /**
     * Get the current time in seconds
     * @return the current time in seconds
     */
    public int getCurrentTimeSeconds() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    /**
     * Update the timer and check for game over conditions
     */
    public void update() {
        int elapsedTime = getCurrentTimeSeconds() - startTime;
        if (elapsedTime >= maxTime) {
            gameState.setCurrentGameStateGameOver();
        }
    }

    /**
     * Get the remaining time
     * @return the remaining time in seconds
     */
    public int getRemainingTime() {
        int timeLeft = maxTime - (getCurrentTimeSeconds() - startTime);
        return timeLeft;
    }
}


