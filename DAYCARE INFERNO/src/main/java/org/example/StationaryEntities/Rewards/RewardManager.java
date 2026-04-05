package org.example.StationaryEntities.Rewards;
import java.util.ArrayList;
import java.util.Random;

import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.*;

import java.awt.Rectangle;

/**
 * Manager for spawning and storing rewards in the map
 */
public class RewardManager extends StationaryEntityManager {
    private ArrayList<Reward> rewards;
    private long lastSpawnTime;
    private long belongingSpawnInterval = 20000;
    private long belongingDuration = 10000;     
    private int amountOfChildren = 10;
    private Reward children;
    private Reward belonging;

    private ArrayList<Debris> debrisList;

    /**
     * Constructor for the reward, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map 
     */
    public RewardManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Debris> debrisList) {
        super(mapWidth, mapHeight, cellSize, walls);
        rewards = new ArrayList<>();
        this.random = new Random();
        lastSpawnTime = System.currentTimeMillis();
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
}
