package org.example.StationaryEntities.Punishments;
import org.example.MovingEntities.Player;
import org.example.StationaryEntities.StationaryEntity;
import org.example.Visuals.Render;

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

    /**
     * Constructor for the Debris class.
     * @param x the x coordinate of the debris
     * @param y the y coordinate of the debris
     * @param size the size of the debris
     */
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
     * Collision bounds for the debris
     * @return rectangle representing the bounds of the debris
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    /**
     * Sets the hit status of the debris when the player collides with it.
     * @param hit the new hit status to set, true or false
     */
    public void setHit(boolean hit) {
        this.hit = hit;
        
    }

    /** @return the hit status of the debris*/
    public boolean isHit() {
        return hit;
    }
}