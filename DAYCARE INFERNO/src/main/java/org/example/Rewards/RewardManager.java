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
        spawnChildren(mapWidth, mapHeight);
    }

    // Code smell fix this too long
    /**
     * Spawns 10 children in the map randomly, also makes sures that the children do not spawn on top of a wall or another reward
     * @param mapWidth given by the map class to set the width boundaries
     * @param mapHeight given by the map class to set the height boundaries
     */
    private void spawnChildren(int mapWidth, int mapHeight) {
        for (int i = 0; i < amountOfChildren; i++) {
            int x = randomX();
            int y = randomY();
            children = new Reward(x, y, Reward.RewardType.KID, cellSize);
            boolean invalidPosition = false;

            /** Checks if the child spawns on a wall */
            for (Rectangle wall : walls) {
                if (children.getBounds().intersects(wall)) {
                    invalidPosition = true;
                    break;
                }
            } 

            /** Checks if the child spawns on another reward */
            if (!invalidPosition) {
                for (Reward reward : rewards) {
                    if (children.getBounds().intersects(reward.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            /** Check if the child spawns on debris */
            if (!invalidPosition) {
                for (Debris debris : debrisList) {
                    if (children.getBounds().intersects(debris.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            /** If the position is valid, add the child to the list of rewards */
            if (!invalidPosition) {
                rewards.add(children);
            } else {
                i--;
            }
        }
    }

    // Can also be improved make the function refractor
    /**
     * Spawns a belonging in the map randomly, also makes sures that the belonging does not spawn on top of a wall or another reward
     * @param mapWidth given by the map class to set the width boundaries 
     * @param mapHeight given by the map class to set the height boundaries
     */
    private void spawnBelonging(int mapWidth, int mapHeight) {
        int x = randomX();
        int y = randomY(); 
        belonging = new Reward(x, y, Reward.RewardType.BELONGING, cellSize);

        /** Checks if the child spawns on a wall */
        for (Rectangle wall : walls) {
            if (belonging.getBounds().intersects(wall)) {
                spawnBelonging(mapWidth, mapHeight);
                return;
            }
        }

        /** Checks if the child spawns on another reward */
        for (Reward reward : rewards) {
            if (belonging.getBounds().intersects(reward.getBounds())) {
                spawnBelonging(mapWidth, mapHeight);
                return;
            }
        }
        rewards.add(belonging);
    }

    // This is not horribke but can be improved
    /**
     * Spawns a belonging in the map every 20 seconds and removes it after 10 seconds
     * @param mapWidth given by the map class to set the width boundaries
     * @param mapHeight given by the map class to set the height boundaries
     */
    public void belongingInterval(int mapWidth, int mapHeight) {
        long currentTime = System.currentTimeMillis();
        /** Belongign spawns time  */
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
