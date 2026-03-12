package org.example;
import java.util.ArrayList;
import java.util.Random;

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

    /**
     * Constructor for the reward, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     */
    public RewardManager(int mapWidth, int mapHeight) {
        rewards = new ArrayList<>();
        this.random = new Random();
        lastSpawnTime = System.currentTimeMillis();
        spawnChildren(mapWidth, mapHeight);
    }

    /**
     * Spawns 10 children in the map randomly
     * @param mapWidth
     * @param mapHeight
     */
    public void spawnChildren(int mapWidth, int mapHeight) {
        for (int i = 0; i < amountOfChildren; i++) {
            int x = random.nextInt(mapWidth - 20) + 20;
            int y = random.nextInt(mapHeight - 20) + 20 ;
            children = new Reward(x, y, Reward.RewardType.KID);
            rewards.add(children);
        }
    }

    /**
     * Spawns a belonging in the map randomly
     * @param mapWidth
     * @param mapHeight
     */
    private void spawnBelonging(int mapWidth, int mapHeight) {
        int x = random.nextInt(mapWidth - 20) + 20;
        int y = random.nextInt(mapHeight - 20) + 20 ;
        belonging = new Reward(x, y, Reward.RewardType.BELONGING);
        rewards.add(belonging);
    }

    /**
     * Spawns a belonging in the map every 20 seconds and removes it after 10 seconds
     * @param mapWidth
     * @param mapHeight
     */
    public void belongingInterval(int mapWidth, int mapHeight) {
        long currentTime = System.currentTimeMillis();
        
        if (currentTime - lastSpawnTime >= belongingSpawnInterval) {
            spawnBelonging(mapWidth, mapHeight);
            lastSpawnTime = currentTime;
        } 

        if (belonging != null && (currentTime - lastSpawnTime >= belongingDuration)) {
            rewards.remove(belonging);
            belonging = null;
        }
    }

}
