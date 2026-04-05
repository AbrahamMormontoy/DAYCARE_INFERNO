package org.example.StationaryEntities;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.Random;

import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Rewards.Reward;

/**
 * Abstract base class representing extended by RewardManager and DebrisManager. 
 * This class is responsible for managing the spawning and storage of stationary entities such as rewards and debris on the game map.
 * 
 */
public abstract class StationaryEntityManager {
    protected Random random = new Random();
    protected int mapWidth;
    protected int mapHeight;
    protected int cellSize;
    protected ArrayList<Rectangle> walls;

    /**
     * Constructor for the stationary entity manager, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map
     */
    public StationaryEntityManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls) {
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.cellSize = cellSize;
        this.walls = walls;
    }

    /**
     * Checks if the reward bound intersects with another object
     * @param bound the rectangle representing the bounds of the reward
     * @param Objects the list of objects to check for intersections
     * @return true if there is an intersection and false if there is no intersection
     */
    public boolean intersections(Rectangle bound, ArrayList<?> Objects) {
        for (Object obj : Objects) {
            Rectangle otherBound = getBounds(obj);
            if (bound.intersects(otherBound)) {
                return true;
            } 
        }
        return false;
    }

    /**
     * Gets the bounds of an object, can be a wall, reward or debris
     * @param obj the object to get the bounds of
     * @return a rectangle that represents the bounds
     */
    public Rectangle getBounds(Object obj) {
        if (obj instanceof Rectangle) {
            return (Rectangle) obj;
        } else if (obj instanceof Reward) {
            return ((Reward) obj).getBounds();
        } else if (obj instanceof Debris) {
            return ((Debris) obj).getBounds();
        }
        return null;
    }

    /** @return the x-coordinate of a random position within the map boundaries and the cell size */
    public int randomX() {
        int cells = mapWidth / cellSize;
        return  random.nextInt(cells) * cellSize;
    }

    /** @return the y-coordinate of a random position within the map boundaries and the cell size */
    public int randomY() {
        int cells = mapHeight / cellSize;
        return  random.nextInt(cells) * cellSize;
    }
}
