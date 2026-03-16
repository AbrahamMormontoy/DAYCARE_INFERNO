package org.example;

import org.example.GameState.GameStateSelector;

/**
 * Represents an enemy (fire/living flare) in the game.
 *
 * The enemy is a moving entity that chases the player by moving
 * toward the player's current position. If the enemy reaches the
 * same position as the player, the player is considered caught.
 *
 * This class extends MovingEntity because enemies move
 * around the game map.
 */
public class Enemy extends MovingEntity {

    /** The speed at which the enemy moves each update */
    private int speed;

    /**
     * Creates a new enemy at the specified position with a given speed.
     *
     * @param x the initial x-coordinate of the enemy
     * @param y the initial y-coordinate of the enemy
     * @param speed the movement speed of the enemy
     * @param size the size of the enemy
     */
    public Enemy(int x, int y, int speed, int size) {
        super(x, y, size);
        this.speed = speed;
    }

    /**
     * Moves the enemy toward the player's current position.
     *
     * @param player the player being chased
     */
    public void chasePlayer(Player player) {
        if (player.getX() > this.x) {
            x += speed;
        } else if (player.getX() < this.x) {
            x -= speed;
        }

        if (player.getY() > this.y) {
            y += speed;
        } else if (player.getY() < this.y) {
            y -= speed;
        }
    }

    /**
     * Checks whether the enemy has caught the player.
     *
     * @param player the player to check collision with
     * @return true if the enemy and player occupy the same position,
     *         false otherwise
     */
    public boolean caughtPlayer(Player player) {
        return this.x == player.getX() && this.y == player.getY();
    }

    /**
     * Updates enemy movement and applies fire collision results.
     *
     * @param player the player being chased
     * @param gameStateSelector the game state selector
     */
    public void update(Player player, GameStateSelector gameStateSelector) {
        chasePlayer(player);

        if (caughtPlayer(player)) {
            player.hitFire(gameStateSelector);
        }
    }
}