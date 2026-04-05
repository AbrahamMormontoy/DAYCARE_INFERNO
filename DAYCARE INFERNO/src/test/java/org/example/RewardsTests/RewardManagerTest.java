package org.example.RewardsTests;

import java.util.ArrayList;

import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Rewards.*;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Rectangle;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

/**
 * Implement Test cases for the RewardManager class.
 * This will include testing the spawnChildren method, spawnBelonging method, belongingInterval method
 */
public class RewardManagerTest {
    
    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;

    private RewardManager rewardManager;
    private ArrayList<Rectangle> walls;
    private ArrayList<Debris> debrisList;

    /**
     * Set up the test cases by making a reward manager object before the tests, also create empty lists for walls and debris.
     */
    @BeforeEach
    void setUp() {
        walls = new ArrayList<>();
        debrisList = new ArrayList<>();

        rewardManager = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, walls, debrisList);
    }

    /**
    * Test the spawnChildren method to ensure children are spawned correctly.
    */
    @Test 
    void spawnChildrenTest() {
        assertEquals(10, rewardManager.getRewards().size());

        walls.add(new Rectangle(0, 0, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        debrisList.add(new Debris(0, 0, SQUARE_SIZE * 2));

        ArrayList<Reward> rewardsSpawn = rewardManager.getRewards();
        RewardManager rewardManagerWithObstacles = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, walls, debrisList);
        ArrayList<Reward> rewardsObstacles = rewardManagerWithObstacles.getRewards();
        
        /**Children spawn in the panel and they have the KID type */
        for (Reward reward : rewardsSpawn) {
            assertEquals(Reward.RewardType.KID, reward.getType());

            assertTrue(reward.getX() >= 0 && reward.getX() <= PANEL_SIZE);
            assertTrue(reward.getY() >= 0 && reward.getY() <= PANEL_SIZE);
        }

        /** Children dont spawn in obstacles and walls */
        for (Reward reward : rewardsObstacles) {
            assertFalse(reward.getBounds().intersects(walls.get(0)));
            assertFalse(reward.getBounds().intersects(debrisList.get(0).getBounds()));
        }

        /**Children dont spawn with each other */
        for (int i = 0; i <rewardsSpawn.size(); i++) {
            for (int j = i + 1; j < rewardsSpawn.size(); j++) {
                assertFalse(rewardsSpawn.get(i).getBounds().intersects(rewardsSpawn.get(j).getBounds()));
            }
        }
    }

    /**
     * Test the spawnBelonging method to ensure belongings are spawned correctly and they spawn in the panel. Also make sure they have the BELONGING type.
     */
    @Test
    void spawnBelongingTest() {
        rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);

        ArrayList<Reward> rewards = rewardManager.getRewards();

        for (Reward reward : rewards) {
            if (reward.getType() == Reward.RewardType.BELONGING) {
                assertTrue(reward.getX() >= 0 && reward.getX() <= PANEL_SIZE);
                assertTrue(reward.getY() >= 0 && reward.getY() <= PANEL_SIZE);
            }
        }
    }

    /**
     * Test the belongingInterval method to ensure belongings spawn and despawn correctly based on the interval and duration.
     * @throws InterruptedException
     */
    @Test
    void belongingIntervalTest() throws InterruptedException {
        /**  Make interval checks fast and deterministic */
        setField(rewardManager, "belongingSpawnInterval", 50L);
        setField(rewardManager, "belongingDuration", 30L);

        /** Force belonging spawn on next check */
        setField(rewardManager, "lastSpawnTime", System.currentTimeMillis() - 1000L);
        rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);

        int belongingCountDuring = 0;
        for (Reward reward : rewardManager.getRewards()) {
            if (reward.getType() == Reward.RewardType.BELONGING) {
                belongingCountDuring++;
            }
        }

        assertEquals(1, belongingCountDuring);
        assertEquals(11, rewardManager.getRewards().size());

        /**  Wait enough for belonging to expire, but not enough for a new spawn */
        Thread.sleep(40);
        rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);

        int belongingCountAfter = 0;
        for (Reward r : rewardManager.getRewards()) {
            if (r.getType() == Reward.RewardType.BELONGING) {
                belongingCountAfter++;
            }
        }
        
        assertEquals(0, belongingCountAfter);
        assertEquals(10, rewardManager.getRewards().size());
    }

    /**
     * Test getRewards method and make sure it returns the number of children and its not null.
     */
    @Test
    void getRewardsTest() {
        ArrayList<Reward> rewards = rewardManager.getRewards();
        assertNotNull(rewards);
        assertEquals(10, rewards.size());
    }

    /**
     * Test randomX method making sure it spawns in the panel.
     */
    @Test
    void randomXTest() {
        for (Reward reward : rewardManager.getRewards()) {
            assertTrue(reward.getX() >= 0 && reward.getX() <= PANEL_SIZE);
            assertEquals(0, reward.getX() % (SQUARE_SIZE * 2));
        }
    }

    /**
     * Test randomY method making sure it spawns in the panel.
     */
    @Test
    void randomYTest() {
        for (Reward reward : rewardManager.getRewards()) {
            assertTrue(reward.getY() >= 0 && reward.getY() <= PANEL_SIZE);
            assertEquals(0, reward.getY() % (SQUARE_SIZE * 2));
        }
    }

    /**
     * Utility method to override private fields using reflection.
     * This allows injecting test dependencies without modifying production code.
     *
     * @param target    The object whose field is to be set
     * @param fieldName The name of the private field
     * @param value     The value to inject into the field
     */
    private void setField(Object object, String string, Object value) {
        try {
            var field = object.getClass().getDeclaredField(string);
            field.setAccessible(true);
            field.set(object, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
     