package org.example;

import java.awt.Rectangle;

/**
 * Represents the player character in the game.
 *
 * The player is a moving entity controlled by the user. The player's goal
 * is to rescue children, collect optional personal belongings for bonus
 * points, and avoid hazards such as debris and enemies.
 *
 * The player keeps track of score, number of rescued children, and status
 * conditions such as being stunned or alive.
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
    public Player(int x, int y, int size) {
        super(x, y, size);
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
     * Increases the number of rescued children and adds 10 points.
     */
    public void collectChild() {
        childrenCollected++;
        score += 10;
    }

    /**
     * Called when the player collects a personal belonging.
     * Adds 20 bonus points to the player's score.
     */
    public void collectBelonging() {
        score += 20;
    }

    /**
     * Called when the player steps on debris.
     * Reduces the player's score and causes a stun effect.
     */
    public void hitDebris() {
        score -= 5;
        stunned = true;
    }

    /**
     * Called when the player is caught by an enemy.
     * Sets the player as not alive, resulting in game over.
     */
    public void hitFire() {
        alive = false;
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
     * @return a Rectangle representing player bounds
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size); 
    }

}