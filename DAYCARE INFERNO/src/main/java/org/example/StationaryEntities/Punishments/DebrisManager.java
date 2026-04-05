package org.example.Punishments;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Rectangle;

import org.example.Rewards.Reward;



public class DebrisManager {
    private ArrayList<Debris> debrisList;
    private Random random;
    private int amountOfDebris = 10;
    private Debris debris;

    private int mapWidth;
    private int mapHeight;
    private int cellSize;
    private ArrayList<Rectangle> walls;
    private ArrayList<Reward> rewards;

     /**
     * Constructor for the debris, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map 
     */
    public DebrisManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Reward> rewards) {
        debrisList = new ArrayList<>();
        this.random = new Random();
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.cellSize = cellSize;
        this.walls = walls;
        this.rewards = rewards;
        spawnDebris();
    }

    /**
     * Spawns 10 debris in the map randomly checking for valid spawn positions
     */
    private void spawnDebris() {
        for (int i = 0; i < amountOfDebris; i++) {
            debris = new Debris(randomX(), randomY(), cellSize);
            if (isValidPosition(debris)) {
                debrisList.add(debris);  
            } else {
                i--; 
            }
        }
    }

    /**
     * Checks if the debris bound intersects with another object like walls, rewards, or debris.
     * @param bound the rectangle representing the bounds of the debris
     * @param Objects the list of objects to check for intersections
     * @return true if there is an intersection and false if there is no intersection
     */
    private boolean intersections(Rectangle bound, ArrayList<?> Objects) {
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
    private Rectangle getBounds(Object obj) {
        if (obj instanceof Rectangle) {
            return (Rectangle) obj;
        } else if (obj instanceof Reward) {
            return ((Reward) obj).getBounds();
        } else if (obj instanceof Debris) {
            return ((Debris) obj).getBounds();
        }
        return null;
    }

    /**
     * Checks if the debris spawns on top of a wall, reward or debris
     * @param debris the debris to check the position of
     * @return true if the spawn position is valid and false if their is an intersection
     */
    private boolean isValidPosition(Debris debris) {
        Rectangle boundDebris = debris.getBounds();
        return !intersections(boundDebris, walls) && 
        !intersections(boundDebris, rewards) && 
        !intersections(boundDebris, debrisList);
    }

    /**
     * Get the debris in the map in a ArrayList
     * @return ArrayList of debris in the map
     */
    public ArrayList<Debris> getDebris() {
        return debrisList;
    }

    /** @return the x-coordinate of a random position within the map boundaries and the cell size */
    private int randomX() {
        int cells = mapWidth / cellSize;
        return  random.nextInt(cells) * cellSize;
    }

    /** @return the y-coordinate of a random position within the map boundaries and the cell size */
    private int randomY() {
        int cells = mapHeight / cellSize;
        return  random.nextInt(cells) * cellSize;
    }
}