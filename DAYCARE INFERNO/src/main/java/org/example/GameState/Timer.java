package org.example.GameState;

/**
 * Timer for the game that checks the game over
 */
public class Timer {
    private long startTime;
    private long maxTime = 90;
    private GameStateSelector gameState;

    private boolean paused = false;
    private long pauseStartTime = 0;
    private long totalPausedTime = 0;

    /**
     * Creates a timer and starts it
     * @param gameState check the game state for game over conditions
    */
    public Timer(GameStateSelector gameState) {
        this.gameState = gameState;
        this.startTime = System.currentTimeMillis();
    }

    /**
     * Get the elapsed active time in seconds, not counting paused time
     * @return the elapsed active time in seconds
     */
    public long elapsedActiveSeconds() {
        long now = paused ? pauseStartTime : System.currentTimeMillis();
        long activeMillis = now - startTime - totalPausedTime;
        return activeMillis / 1000;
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
        if (elapsedActiveSeconds() >= maxTime) {
            gameState.setCurrentGameStateGameOver();
        }
    }

    /**
     * Get the remaining time
     * @return the remaining time in seconds
     */
    public long getRemainingTime() {
        long timeLeft = maxTime - elapsedActiveSeconds();
        return Math.max(0, timeLeft);
    }

    /**
     * Pause the timer
     */
    public void pause() {
        if (paused) {
            return;
        }
        paused = true;
        pauseStartTime = System.currentTimeMillis();
    }

    /**
     * Resume the timer
     */
    public void resume() {
        if (!paused) {
            return;
        }
        totalPausedTime += (System.currentTimeMillis() - pauseStartTime);
        paused = false;
        pauseStartTime = 0;
    }

    /**
     * getter for paused for testing purposes
     * @return true if puased and false if not paused
     */
    public boolean getPaused(){
        return paused;
    }

}


