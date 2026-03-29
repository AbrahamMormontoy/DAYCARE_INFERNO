package org.example.RewardsTests;
import org.example.Rewards.Reward;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.awt.image.BufferedImage;
import java.awt.Graphics;

import java.awt.Rectangle;

/**
 * Implement Test cases for the Reward class.
 * This will include testing the getBounds method, draw method, the setCollected method, and the getters for x, y, type, and isCollected
 */
public class RewardTest {
    private Reward kid;
    private Reward belonging;

    /**
     * Set up the test cases by making a kid and beloging reward object before the tests
     */
    @BeforeEach
    public void setUp() {
        kid = new Reward(10, 20, Reward.RewardType.KID, 24);
        belonging = new Reward(20, 40, Reward.RewardType.BELONGING, 24);
    }

    /**
     * Test the getBounds method using rectangles with the same coordinates and size as the rewards
     */
    @Test
    public void getBoundsTest() {
        Rectangle testingKidBounds = new Rectangle(10, 20, 24, 24);
        Rectangle testingBelongingBounds = new Rectangle(20, 40, 24, 24);

        assertEquals(testingKidBounds, kid.getBounds());
        assertEquals(testingBelongingBounds, belonging.getBounds());
    }

    /**
     * Test the draw method by creating a BufferedImage, giving it the size of the reward, getting the graphics object and checking if it throws an error
     */
    @Test
    public void drawTestError() {
        BufferedImage img = new BufferedImage(24, 24, BufferedImage.TYPE_INT_ARGB);
        Graphics g = img.getGraphics();

        assertDoesNotThrow(() -> kid.draw(g));
        assertDoesNotThrow(() -> belonging.draw(g));
    }

    /**
     * Test the draw method for collected rewards. Create a BufferedImage with the reward size, get the graphics object, set the two rewards to collected true and make sure they dont throw a error
     */
    @Test
    public void drawTestErrorCollected() {
        BufferedImage img = new BufferedImage(24, 24, BufferedImage.TYPE_INT_ARGB);
        Graphics g = img.getGraphics();

        kid.setCollected(true);
        belonging.setCollected(true);

        assertDoesNotThrow(() -> kid.draw(g));
        assertDoesNotThrow(() -> belonging.draw(g));
    }

    /**
     * Test the setCollected method by setting the kid and belonging rewards to true and checking if is collected with the isCollected method
     */
    @Test
    public void setCollectedTest() {
        kid.setCollected(true);
        belonging.setCollected(true);

        assertTrue(kid.isCollected());
        assertTrue(belonging.isCollected());
    }

    /**
     * Test the getX method by checking the x coordinates of the kid and belonging rewards with a expected position
     */
    @Test
    public void getXTest() {
        assertEquals(10, kid.getX());
        assertEquals(20, belonging.getX());
    }

    /**
     * Test the getY method by checking the y coordinates of the kid and belonging rewards with a expected position
     */
    @Test
    public void getYTest() {
        assertEquals(20, kid.getY());
        assertEquals(40, belonging.getY());
    }

    /**
     * Test the getType method by checking the type of the kid and belonging rewards with the expected type
     */
    @Test 
    public void getTypeTest() {
        assertEquals(Reward.RewardType.KID, kid.getType());
        assertEquals(Reward.RewardType.BELONGING, belonging.getType());
    }

    /**
     * Test the isCollected method by checking if is collected is false for the kid and belonging rewards
     */
    @Test
    public void isCollectedTest() {
        assertEquals(false, kid.isCollected());
        assertEquals(false, belonging.isCollected());
    }
}
