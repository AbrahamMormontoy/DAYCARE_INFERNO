package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.awt.Rectangle;

import org.example.MovingEntities.Player;
import org.example.StationaryEntities.Punishments.Debris;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *  Implement Test cases for the Debris class.
 * This will include testing the checkCollision method, the getBounds method, and the setHit and isHit methods.
 */
public class DebrisTest {
    private static final int SIZE = 24;

    private Debris debris;

    /**
     * Set up the test cases by making a debris object before the tests
     */
    @BeforeEach
    void setUp() {
        debris = new Debris(10, 20, SIZE);
    }

    /**
     * Test checkCollision method and make sure it returns the correct collision state.
     */
    @Test
    void checkCollisionTest() {
        Player player = new Player(10, 20, SIZE, SIZE);
        assertTrue(debris.checkCollision(player));    

        Player player2 = new Player(20, 40, SIZE, SIZE);
        assertFalse(debris.checkCollision(player2));
    }

    /**
     * Test the getBounds method using rectangles with the same coordinates and size as the debris
     */
    @Test
    void getBoundsTest() {
        Rectangle expectedBounds = new Rectangle(10, 20, SIZE, SIZE);
        assertEquals(expectedBounds, debris.getBounds());
    }

    /**
     * Test the setHit and isHit methods to check if is being set correctly.
     */
    @Test
    void hitStateTest() {
        /**True */
        debris.setHit(true);
        assertTrue(debris.isHit());

        /**False */
        debris.setHit(false);
        assertFalse(debris.isHit());
    }
}
