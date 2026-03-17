package org.example;

import java.awt.Rectangle;
import org.example.GameState.ScoreSystem;
import org.example.GameState.GameStateSelector;

/**
 * Represents the player character in the game.
 *
 * The player is a moving entity controlled by the user. The player's goal
 * is to rescue children, collect optional personal belongings for bonus
 * points, and avoid hazards such as debris and enemies.
 *
 * The player keeps track of local score penalties, number of rescued children,
 * and status conditions such as being stunned or alive.
 *
 * This class extends MovingEntity because the player can move
 * around the game map.
 */
public class Player extends MovingEntity {

    /** The player's current score */
    private int score;

    /** Number of children the player has rescued */
    private int childrenCollected;

    /** Indicates whether the player is currently stunned */
    private boolean stunned;

    /** Indicates whether the player is still alive */
    private boolean alive;

    /**
     * Creates a new player at the specified starting position.
     *
     * @param x the starting x-coordinate of the player
     * @param y the starting y-coordinate of the player
     * @param size the size of the player
     */
    public Player(int x, int y, int width, int height) {
        super(x, y, width, height);
        score = 0;
        childrenCollected = 0;
        stunned = false;
        alive = true;
    }

    /**
     * Moves the player one unit upward.
     */
    public void moveUp() { y--; }

    /**
     * Moves the player one unit downward.
     */
    public void moveDown() { y++; }

    /**
     * Moves the player one unit to the left.
     */
    public void moveLeft() { x--; }

    /**
     * Moves the player one unit to the right.
     */
    public void moveRight() { x++; }

    /**
     * Called when the player rescues a child.
     * Updates both the local player count and the shared score system.
     *
     * @param scoreSystem the score system
     */
    public void collectChild(ScoreSystem scoreSystem) {
    childrenCollected++;
    scoreSystem.rewardForKid();
}

    /**
     * Called when the player collects a personal belonging.
     * Updates both the local player score and the shared score system.
     *
     * @param scoreSystem the score system
     */
    public void collectBelonging(ScoreSystem scoreSystem) {
    scoreSystem.rewardForBelonging();
    }

    /**
     * Called when the player steps on debris.
     * Reduces the player's local score and causes a stun effect.
     */
    public void hitDebris(ScoreSystem scoreSystem) {
        stunned = true;
        scoreSystem.penaltyForDebris();
    }

    /**
     * Called when the player is caught by an enemy.
     * Sets the player as not alive and updates the game state to game over.
     *
     * @param gameStateSelector the game state selector
     */
    public void hitFire(GameStateSelector gameStateSelector) {
        alive = false;
        gameStateSelector.setCurrentGameStateGameOver();
    }

    /**
     * Returns the player's current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Returns the number of children rescued by the player.
     *
     * @return number of collected children
     */
    public int getChildrenCollected() {
        return childrenCollected;
    }

    /**
     * Checks whether the player is currently stunned.
     *
     * @return true if the player is stunned, false otherwise
     */
    public boolean isStunned() {
        return stunned;
    }

    /**
     * Removes the stunned status from the player.
     */
    public void recoverFromStun() {
        stunned = false;
    }

    /**
     * Checks whether the player is still alive.
     *
     * @return true if the player is alive, false otherwise
     */
    public boolean isAlive() {
        return alive;
    }

    /**
     * Player bounds for collision detection.
     *
     * @return a Rectangle representing player bounds
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}