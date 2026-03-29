package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import java.awt.Rectangle;
import org.example.Debris;
import org.example.Rewards.Reward;
import org.example.Rewards.RewardManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DebrisTest {
    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;

    private RewardManager rewardManager;
    private EnemyManager enemyManager;
    private ArrayList<Rectangle> walls;
    private ArrayList<Debris> debrisList;

    @BeforeEach
    public void setUp() {
        
    }

    /**
     * Test getDebris method and make sure it returns the number of debris and its not null.
     */
    @Test
    public void getDebrisTest() {
        ArrayList<Debris> debris = enemyManager.getDebris();
        assertNotNull(debris);
        assertEquals(10, debris.size());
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
