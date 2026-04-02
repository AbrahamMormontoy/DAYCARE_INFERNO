package org.example;
import java.awt.Rectangle;
import java.awt.Graphics2D;

/**
 * Represents debris (collapsed furniture) on the game map.
 *
 * Debris is a stationary obstacle that the player can step on.
 * When the player collides with debris, the player receives a penalty
 * (loses score and becomes stunned).
 *
 * This class extends StationaryEntity because debris does not move
 * and remains at a fixed position on the map.
 */
public class Debris extends StationaryEntity {

    /**
     * Creates a debris object at the specified position.
     * @param x the x-coordinate of the debris
     * @param y the y-coordinate of the debris
     * @param size the size of the debris
     */

    boolean hit; // Indicates whether the debris has been hit by the player

    public Debris(int x, int y, int size) {
        super(x, y, size);
        this.hit = false; // Initialize hit status to false
    }

    /**
     * Checks if the player is currently colliding with the debris.
     * @param player the player to check collision with
     * @return true if the player's position matches the debris position, false otherwise
     */
    public boolean checkCollision(Player player) {
        return player.getX() == x && player.getY() == y;
    }

    /**
     * Draw the debris on the map
     * @param g the graphics object to draw on
     */
    public void draw(Graphics2D g) {
        Render r = new Render();
        r.drawDebris(g, x, y);
    }

    /**
     * Applies the debris effect to the player.
     * If the player collides with the debris and is not already stunned,
     * the player receives a debris penalty.
     * @param player the player affected by the debris
     */
    /*public void applyEffect(Player player) {
        if (checkCollision(player) && !player.isStunned()) {
            player.hitDebris();
        }
    }*/

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public void setHit(boolean hit) {
        this.hit = hit;
        
    }

    public boolean isHit() {
        return hit;
    }
}