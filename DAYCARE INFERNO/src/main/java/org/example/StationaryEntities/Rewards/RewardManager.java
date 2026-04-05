package org.example.Rewards;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Rectangle;
import org.example.Punishments.Debris;

/**
 * Manager for spawning and storing rewards in the map
 */
public class RewardManager {
    private ArrayList<Reward> rewards;
    private Random random;
    private long lastSpawnTime;
    private long belongingSpawnInterval = 20000;
    private long belongingDuration = 10000;     
    private int amountOfChildren = 10;
    private Reward children;
    private Reward belonging;

    private int mapWidth;
    private int mapHeight;
    private int cellSize;
    private ArrayList<Rectangle> walls;
    private ArrayList<Debris> debrisList;

    /**
     * Constructor for the reward, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map 
     */
    public RewardManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Debris> debrisList) {
        rewards = new ArrayList<>();
        this.random = new Random();
        lastSpawnTime = System.currentTimeMillis();
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.cellSize = cellSize;
        this.walls = walls;
        this.debrisList = debrisList;
        spawnChildren();
    }

    // Code smell fix this too long
    /**
     * Spawns 10 children in the map randomly
     * @param mapWidth given by the map class to set the width boundaries
     * @param mapHeight given by the map class to set the height boundaries
     */
    private void spawnChildren() {
        for (int i = 0; i < amountOfChildren; i++) {
            children = new Reward(randomX(), randomY(), Reward.RewardType.KID, cellSize);
            if (isValidPosition(children)) {
                rewards.add(children);  
            } else {
                i--; 
            } 
        }
    }

    /**
     * Checks if the reward bound intersects with another object
     * @param bound the rectangle representing the bounds of the reward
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
     * Checks if the reward spawns on top of a wall, reward or debris
     * @param reward the reward to check the position of
     * @return true if the spawn position is valid and false if their is an intersection
     */
    private boolean isValidPosition(Reward reward) {
        Rectangle boundReward = reward.getBounds();
        return !intersections(boundReward, walls) && 
        !intersections(boundReward, rewards) && 
        !intersections(boundReward, debrisList);
    }

    // Can also be improved make the function refractor
    /**
     * Spawns a belonging in the map randomly, also makes sure that the belonging does not spawn on top of a wall or another reward
     * @param mapWidth given by the map class to set the width boundaries 
     * @param mapHeight given by the map class to set the height boundaries
     */
    private void spawnBelonging(int mapWidth, int mapHeight) {
        boolean spawned = false;
        while (!spawned) {
            belonging = new Reward(randomX(), randomY(), Reward.RewardType.BELONGING, cellSize);
            if (isValidPosition(belonging)) {
                rewards.add(belonging);  
                spawned = true;
            }
        }
    }

    /**
     * Spawns a belonging in the map every 20 seconds and removes it after 10 seconds
     * @param mapWidth given by the map class to set the width boundaries
     * @param mapHeight given by the map class to set the height boundaries
     */
    public void belongingInterval(int mapWidth, int mapHeight) {
        long currentTime = System.currentTimeMillis();
        /** Belonging spawns time  */
        if (currentTime - lastSpawnTime >= belongingSpawnInterval) {
            spawnBelonging(mapWidth, mapHeight);
            lastSpawnTime = currentTime;
        } 
        /** Belonging remove time */
        if (belonging != null && (currentTime - lastSpawnTime >= belongingDuration)) {
            rewards.remove(belonging);
            belonging = null;
        }
    }

    /**
     * Get the rewards in the map in a ArrayList
     * @return ArrayList of rewards in the map
     */
    public ArrayList<Reward> getRewards() {
        return rewards;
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
