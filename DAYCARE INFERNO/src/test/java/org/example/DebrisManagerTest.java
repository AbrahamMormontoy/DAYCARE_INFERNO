package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import java.awt.Rectangle;

import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Punishments.DebrisManager;
import org.example.StationaryEntities.Rewards.Reward;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Implement Test cases for the EnemyManager class.
 * This will include testing the spawnDebris method and my getters
 */
public class DebrisManagerTest {
    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;

    private DebrisManager enemyManager;
    private ArrayList<Rectangle> walls;
    private ArrayList<Reward> rewardList;

    /**
     * Set up the test cases by making a EnemyManager object before the tests, also create empty lists for walls and rewards.
     */
    @BeforeEach
    void setUp() {
        walls = new ArrayList<>();
        rewardList = new ArrayList<>();

        enemyManager = new DebrisManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, walls, rewardList);
    }

    /**
    * Test the spawnDebris method to ensure debris is spawned correctly.     
    * */
    @Test
    void spawnDebrisTest() {
        assertEquals(10, enemyManager.getDebris().size());

        walls.add(new Rectangle(0, 0, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        rewardList.add(new Reward(0, 0, Reward.RewardType.KID, SQUARE_SIZE * 2));

        ArrayList<Debris> debrisSpawn = enemyManager.getDebris();
        DebrisManager enemyManagerWithObstacles = new DebrisManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, walls, rewardList);
        ArrayList<Debris> debrisObstacles = enemyManagerWithObstacles.getDebris();
        
        /**Debris spawn in the panel*/
        for (Debris debris : debrisSpawn) {
            assertTrue(debris.getX() >= 0 && debris.getX() <= PANEL_SIZE);
            assertTrue(debris.getY() >= 0 && debris.getY() <= PANEL_SIZE);
        }

        /** Debris dont spawn in rewards and walls */
        for (Debris debris : debrisObstacles) {
            assertFalse(debris.getBounds().intersects(walls.get(0)));
            assertFalse(debris.getBounds().intersects(rewardList.get(0).getBounds()));
        }

        /**Debris dont spawn with each other */
        for (int i = 0; i <debrisSpawn.size(); i++) {
            for (int j = i + 1; j < debrisSpawn.size(); j++) {
                assertFalse(debrisSpawn.get(i).getBounds().intersects(debrisSpawn.get(j).getBounds()));
            }
        }
    }

    /**
     * Test getDebris method and make sure it returns the number of debris and its not null.
     */
    @Test
    void getDebrisTest() {
        ArrayList<Debris> debris = enemyManager.getDebris();
        assertNotNull(debris);
        assertEquals(10, debris.size());
    }

    /**
     * Test randomX method making sure it spawns in the panel.
     */
    @Test
    void randomXTest() {
         for (Debris debris : enemyManager.getDebris()) {
            assertTrue(debris.getX() >= 0 && debris.getX() <= PANEL_SIZE);
            assertEquals(0, debris.getX() % (SQUARE_SIZE * 2));
        }
    }

    /**
     * Test randomY method making sure it spawns in the panel.
     */
    @Test
    void randomYTest() {
        for (Debris debris : enemyManager.getDebris()) {
            assertTrue(debris.getY() >= 0 && debris.getY() <= PANEL_SIZE);
            assertEquals(0, debris.getY() % (SQUARE_SIZE * 2));
        }
    }
}
