package org.example.GameState;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TimerTest {
    private Timer timer;

    /**
     * sets up timer
     */
    @BeforeEach
    void setUp(){
        timer = new Timer(new GameStateSelector());
    }

    /**
     * Test getCurrentTimeSecondsTest to ensure it returns the current time in seconds
     */
    @Test
    void getCurrentTimeSecondsTest(){
        assertEquals(timer.getCurrentTimeSeconds(), System.currentTimeMillis() / 1000);
    }

    /**
     * Test getRemainingTime method to confirm it returns 
     * the remaining time
     */
    @Test
    void getRemainingTime(){
        assertEquals((long)120, timer.getRemainingTime());
    }
    /**
     * Test pause when pause is intially false
     */
    @Test 
    void pauseNotPaused(){
        timer.pause();

        assertEquals(true, timer.getPaused());
    }

    /**
     * Test pause when pause is intially true
     */
    @Test 
    void pausePaused(){
        timer.pause();

        timer.pause();

        assertEquals(true, timer.getPaused());
    }

    /**
     * Test resume when paused is intially true
     */
    @Test
    void resumePaused(){
        timer.pause();
        timer.resume();

        assertEquals(false, timer.getPaused());
    }

    /**
     * Test resume when paused is intially false
     */
    @Test
    void resumeNotPaused(){
        timer.resume();

        assertEquals(false, timer.getPaused());
    }


}
