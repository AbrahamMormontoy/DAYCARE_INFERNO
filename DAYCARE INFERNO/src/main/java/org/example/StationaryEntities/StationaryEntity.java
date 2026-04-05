package org.example.StationaryEntities;

/**
 * Abstract base class representing any stationary object on the game map.
 * Stationary entities do not move during the game but occupy a fixed position
 * on the map.
 * Each stationary entity has an (x, y) coordinate representing its position
 * on the map grid.
 * This class is intended to be extended by specific stationary objects.
 */
public abstract class StationaryEntity {

    /** The x-coordinate of the entity on the map */
    protected int x;

    /** The y-coordinate of the entity on the map */
    protected int y;

    protected int size;

    /**
     * Constructs a stationary entity at the specified position.
     *
     * @param x the x-coordinate of the entity
     * @param y the y-coordinate of the entity
     * @param size the size of the entity
     */
    public StationaryEntity(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    /**
     * Returns the x-coordinate of the entity.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the y-coordinate of the entity.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Returns the size of the entity.
     *
     * @return the size
     */
    public int getSize() {
        return size;
    }
}