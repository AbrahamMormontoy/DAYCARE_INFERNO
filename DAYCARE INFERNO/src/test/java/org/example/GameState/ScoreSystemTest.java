package org.example.GameState;

import org.example.GameState.GameStateSelector.GameStates;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test cases for ScoreSystem
 */
public class ScoreSystemTest {
    private ScoreSystem scoreSystem;
    private GameStateSelector gss;

    /**
     * sets up GameStateSelector and ScoreSystem 
     * for test cases
     */
    @BeforeEach
    void setUp(){
        gss = new GameStateSelector();
        gss.setCurrentGameStateRunning();
        scoreSystem = new ScoreSystem(gss);
        
    }

    /**
     * Tests checkWinning class before kids are rescused to
     * confirm it returns false
     */
    @Test
    void checkWinningFalse(){
        scoreSystem.checkWinning();
        assertEquals(GameStates.GameRunning, gss.getCurrentGameState());
    }

    /**
     * Tests checkWinning class after kids are rescused to confirm
     * it returns true
     */
    @Test
    void checkWinningTrue() {
        for (int i = 0; i < 10; i++) {
            scoreSystem.rewardForKid();
        }
        scoreSystem.checkWinning();
        assertEquals(GameStates.GameWon, gss.getCurrentGameState());
    }

    /**
     * Tests score increase and kidsRescused increase when
     * rewardForKid method is called
     */
    @Test
    void rewardForKidAddsPoints(){
        scoreSystem.rewardForKid();
        assertEquals(10, scoreSystem.getTotalScore());
        assertEquals(1, scoreSystem.getKidsRescued());
    }

    /**
     * Tests score increase and belongingsCollected increase when
     * rewardForBelonging method is called
     */
    @Test
    void rewardForBelongingAddsPoints(){
        scoreSystem.rewardForBelonging();
        assertEquals(20, scoreSystem.getTotalScore());
        assertEquals(1, scoreSystem.getBelongingCollected());
    }

    /**
     * Tests score decrease and debrisHit increase when penaltyForDebris
     * method is called
     */
    @Test
    void penaltyForDebrisSubtractsPoints(){
        scoreSystem.penaltyForDebris();
        assertEquals(-10, scoreSystem.getTotalScore());
        assertEquals(1, scoreSystem.getDebrisHit());
    }

    /**
     * Tests to make sure total score is intially 0
     */
    @Test
    void getTotalScoreIntial(){
        assertEquals(0, scoreSystem.getTotalScore());
    }

    /**
     * Tests to make sure intial children rescued is 0
     */
    @Test
    void getKidsRescuedIntial(){
        assertEquals(0, scoreSystem.getKidsRescued());
    }

    /**
     * Tests to make sure intial belongings is 0
     */
    @Test
    void getBelongingCollectedIntial(){
        assertEquals(0, scoreSystem.getBelongingCollected());
    }

    /**
     * Tests to make sure intial debris hit is 0
     */
    @Test
    void getDebrisHitIntial(){
        assertEquals(0, scoreSystem.getDebrisHit());
    }
}
