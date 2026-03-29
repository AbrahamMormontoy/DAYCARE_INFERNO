package org.example.RewardsTests;

import java.util.ArrayList;

import org.example.Debris;
import org.example.Rewards.*;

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
    public void setUp() {
        walls = new ArrayList<>();
        debrisList = new ArrayList<>();

        rewardManager = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, walls, debrisList);
    }

    /**
    * Test the spawnChildren method to ensure children are spawned correctly.
    */
    @Test 
    public void spawnChildrenTest() {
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

    @Test
    public void spawnBelongingTest() {
    }

    @Test
    public void belongingIntervalTest() {
    }

    /**
     * Test getRewards method and make sure it returns the number of children and its not null.
     */
    @Test
    public void getRewardsTest() {
        ArrayList<Reward> rewards = rewardManager.getRewards();
        assertNotNull(rewards);
        assertEquals(10, rewards.size());
    }

    /**
     * Test randomX method making sure it spawns in the panel.
     */
    @Test
    public void randomXTest() {
        for (int i = 0; i < 100; i++) {
            int x = rewardManager.randomX();
            assertTrue(x >= 0 && x <= PANEL_SIZE);
        }
    }

    /**
     * Test randomY method making sure it spawns in the panel.
     */
    @Test
    public void randomYTest() {
        for (int i = 0; i < 100; i++) {
            int y = rewardManager.randomY();
            assertTrue(y >= 0 && y <= PANEL_SIZE);
        }
    }

}
