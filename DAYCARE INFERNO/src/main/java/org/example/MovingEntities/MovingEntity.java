package org.example.MovingEntities;

/**
 * Abstract base class representing any entity that can move on the game map.
 * Moving entities have a position defined by (x, y) coordinates and can
 * change their position during gameplay. Examples of moving entities include
 * the Player and Enemy characters.
 * This class provides basic position handling functionality that can be
 * shared by all moving entities.
 */
public abstract class MovingEntity {

    /** The x-coordinate of the entity's position on the map */
    protected int x;

    /** The y-coordinate of the entity's position on the map */
    protected int y;

    /** The width of the entity */
    protected int width;

    /** The height of the entity */
    protected int height;

    /**
     * Constructs a moving entity at the specified position.
     * @param x the initial x-coordinate of the entity
     * @param y the initial y-coordinate of the entity
     * @param width the width of the entity
     * @param height the height of the entity
     */
    public MovingEntity(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the current x-coordinate of the entity.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the current y-coordinate of the entity.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the width of the entity.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Returns the height of the entity.
     * @return the height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Updates the entity's position to a new location.
     *
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}