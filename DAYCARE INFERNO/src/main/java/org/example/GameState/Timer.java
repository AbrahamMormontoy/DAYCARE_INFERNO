package org.example.GameState;

/**
 * Timer for the game that checks the game over
 */
public class Timer {
    private long startTime;
    private long maxTime = 60;
    private GameStateSelector gameState;

    /**
     * Creates a timer and starts it
     * @param gameState check the game state for game over conditions
    */
    public Timer(GameStateSelector gameState) {
        this.gameState = gameState;
        startTime = System.currentTimeMillis() / 1000;
    }

    /**
     * Get the current time in seconds
     * @return the current time in seconds
     */
    public long getCurrentTimeSeconds() {
        return System.currentTimeMillis() / 1000;
    }

    /**
     * Update the timer and check for game over conditions
     */
    public void update() {
        long elapsedTime = getCurrentTimeSeconds() - startTime;
        if (elapsedTime >= maxTime) {
            gameState.setCurrentGameStateGameOver();
        }
    }

    /**
     * Get the remaining time
     * @return the remaining time in seconds
     */
    public long getRemainingTime() {
        long timeLeft = maxTime - (getCurrentTimeSeconds() - startTime);
        return timeLeft;
    }
}


