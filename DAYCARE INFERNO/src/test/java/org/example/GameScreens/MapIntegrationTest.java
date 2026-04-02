package org.example.GameScreens;

import org.example.Entities.MovingEntityDirection;
import org.example.GameState.GameStateSelector;
import org.example.GameState.GameStateSelector.GameStates;
import org.example.Punishments.Debris;
import org.example.Rewards.Reward;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the Map class.
 */
public class MapIntegrationTest {

    private GameStateSelector gameState;
    private Map map;
    private MapParameters mp;

    @BeforeEach
    void setUp() {
        gameState = new GameStateSelector();
        gameState.setCurrentGameStateRunning();
        map = new Map(gameState);
        mp = map.getMapParameters();
    }

    /**
     * Moving right should increase the player's x-coordinate.
     */
    @Test
    void testPlayerMovesRight() {
        int initialX = mp.player.getX();
        map.movePlayer(12, 0);
        assertTrue(mp.player.getX() > initialX,
                "Player x should increase after moving right");
    }

    /**
     * Moving down should increase the player's y-coordinate.
     */
    @Test
    void testPlayerMovesDown() {
        int initialY = mp.player.getY();
        map.movePlayer(0, 12);
        assertTrue(mp.player.getY() > initialY,
                "Player y should increase after moving down");
    }

    /**
     * Moving left should decrease the player's x-coordinate.
     */
    @Test
    void testPlayerMovesLeft() {
        int initialX = mp.player.getX();
        map.movePlayer(-12, 0);
        assertTrue(mp.player.getX() < initialX,
                "Player x should decrease after moving left");
    }

    /**
     * Moving up should decrease the player's y-coordinate.
     */
    @Test
    void testPlayerMovesUp() {
        int initialY = mp.player.getY();
        map.movePlayer(0, -12);
        assertTrue(mp.player.getY() < initialY,
                "Player y should decrease after moving up");
    }

    /**
     * player cannot move off left edge of map
     */
    @Test
    void testPlayerCannotMoveOffLeftEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(-12, 0);
        }
        assertTrue(mp.player.getX() >= 0, "Player x must never go below 0");
    }

    /**
     * player cannot move off top edge of map
     */
    @Test
    void testPlayerCannotMoveOffTopEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(0, -12);
        }
        assertTrue(mp.player.getY() >= 0, "Player y must never go below 0");
    }

    /**
     * player cannot move off right edge of map
     */
    @Test
    void testPlayerCannotMoveOffRightEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(12, 0);
        }
        assertTrue(mp.player.getX() + 24 <= 768,
                "Player must not exceed the right boundary");
    }

    /**
     player cannot move off bottom edge of map
     */
    @Test
    void testPlayerCannotMoveOffBottomEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(0, 12);
        }
        assertTrue(mp.player.getY() + 36 <= 768,
                "Player must not exceed the bottom boundary");
    }

    /**
     * movePlayer should have no effect when the game state is GameOver.
     */
    @Test
    void testPlayerDoesNotMoveWhenGameOver() {
        gameState.setCurrentGameStateGameOver();
        int x = mp.player.getX();
        int y = mp.player.getY();
        map.movePlayer(12, 0);
        assertEquals(x, mp.player.getX(), "x should not change when game is over");
        assertEquals(y, mp.player.getY(), "y should not change when game is over");
    }

    /**
     * movePlayer should have no effect while the game is paused.
     */
    @Test
    void testPlayerDoesNotMoveWhenPaused() {
        map.togglePause();
        int x = mp.player.getX();
        map.movePlayer(12, 0);
        assertEquals(x, mp.player.getX(), "x should not change while paused");
        map.togglePause();
    }

    /**
     * movePlayer should be blocked while the player is stunned.
     */
    @Test
    void testPlayerCannotMoveWhileStunned() {
        mp.stunned = true;
        mp.stunTime = Long.MAX_VALUE;
        int x = mp.player.getX();
        map.movePlayer(12, 0);
        assertEquals(x, mp.player.getX(), "Player should not move while stunned");
    }

    /**
     * Calling togglePause once while running should pause the game.
     */
    @Test
    void testTogglePausePausesGame() {
        assertFalse(mp.paused, "Game should not be paused initially");
        map.togglePause();
        assertTrue(mp.paused, "Game should be paused after first toggle");
        map.togglePause();
    }

    /**
     * Calling togglePause twice should return the game to the un-paused state.
     */
    @Test
    void testTogglePauseTogglesBackToRunning() {
        map.togglePause();
        map.togglePause();
        assertFalse(mp.paused, "Game should be un-paused after two toggles");
    }

    /**
     * togglePause should have no effect when the game state is GameOver.
     */
    @Test
    void testTogglePauseIgnoredWhenGameOver() {
        gameState.setCurrentGameStateGameOver();
        map.togglePause();
        assertFalse(mp.paused,
                "Pause flag should remain false when game is over");
    }

    /**
     * winGameScreen() should return true only when the game state is GameWon.
     */
    @Test
    void testWinGameScreenReturnsTrueOnGameWon() {
        assertFalse(map.winGameScreen());
        gameState.setCurrentGameStateGameWon();
        assertTrue(map.winGameScreen(),
                "winGameScreen should return true when state is GameWon");
    }

    /**
     * loseGameScreen() should return true only when the game state is GameOver.
     */
    @Test
    void testLoseGameScreenReturnsTrueOnGameOver() {
        assertFalse(map.loseGameScreen());
        gameState.setCurrentGameStateGameOver();
        assertTrue(map.loseGameScreen(),
                "loseGameScreen should return true when state is GameOver");
    }

    /**
     * When the player overlaps a debris tile, DebrisCollisions() should mark
     * that debris as hit and set the stun flag on MapParameters.
     */
    @Test
    void testDebrisCollisionMarksDebrisHitAndStunsPlayer() {
        ArrayList<Debris> debrisList = mp.enemyManager.getDebris();
        assertFalse(debrisList.isEmpty(), "There should be debris on the map");

        Debris firstDebris = debrisList.get(0);
        mp.player.setPosition(firstDebris.getX(), firstDebris.getY());
        map.DebrisCollisions();

        assertTrue(firstDebris.isHit(), "Debris should be marked as hit after collision");
        assertTrue(mp.stunned, "Player should be stunned after hitting debris");
    }

    /**
     * A debris piece that is already hit should not stun the player again.
     */
    @Test
    void testAlreadyHitDebrisDoesNotStunAgain() {
        ArrayList<Debris> debrisList = mp.enemyManager.getDebris();
        Debris firstDebris = debrisList.get(0);
        firstDebris.setHit(true);

        mp.player.setPosition(firstDebris.getX(), firstDebris.getY());
        map.DebrisCollisions();

        assertFalse(mp.stunned,
                "Player should NOT be stunned by already-hit debris");
    }

    /**
     * Overlapping a KID reward should mark it as collected.
     */
    @Test
    void testKidRewardCollectionMarksRewardCollected() {
        ArrayList<Reward> rewards = mp.rewardManager.getRewards();
        Reward kid = rewards.stream()
                .filter(r -> r.getType() == Reward.RewardType.KID)
                .findFirst()
                .orElse(null);
        assertNotNull(kid, "There should be at least one KID reward on the map");

        mp.player.setPosition(kid.getX(), kid.getY());
        map.RewardCollisions();

        assertTrue(kid.isCollected(), "KID reward should be marked as collected");
    }

    /**
     * An already-collected reward should not be processed again.
     */
    @Test
    void testAlreadyCollectedRewardIsSkipped() {
        ArrayList<Reward> rewards = mp.rewardManager.getRewards();
        Reward kid = rewards.stream()
                .filter(r -> r.getType() == Reward.RewardType.KID)
                .findFirst()
                .orElse(null);
        assertNotNull(kid);
        kid.setCollected(true);

        mp.player.setPosition(kid.getX(), kid.getY());
        assertDoesNotThrow(() -> map.RewardCollisions());
        assertTrue(kid.isCollected());
    }

    /**
     * Overlapping a BELONGING reward should mark it as collected.
     * Covers the BELONGING branch inside RewardCollisions() that was previously missed.
     */
    @Test
    void testBelongingRewardCollectionMarksRewardCollected() {
        ArrayList<Reward> rewards = mp.rewardManager.getRewards();
        Reward belonging = new Reward(mp.player.getX(), mp.player.getY(),
                Reward.RewardType.BELONGING, 24);
        rewards.add(belonging);

        map.RewardCollisions();

        assertTrue(belonging.isCollected(), "BELONGING reward should be marked as collected");
    }

    /**
     * updateDirection should update the internal direction without throwing.
     * Covers all four Direction values to exercise the previously uncalled method.
     */
    @Test
    void testUpdateDirectionAllValues() {
        assertDoesNotThrow(() -> {
            map.updateDirection(MovingEntityDirection.Direction.Up);
            map.updateDirection(MovingEntityDirection.Direction.Down);
            map.updateDirection(MovingEntityDirection.Direction.Left);
            map.updateDirection(MovingEntityDirection.Direction.Right);
        }, "updateDirection should not throw for any Direction value");
    }

    /**
     * When the stun window has expired, updateEnemies() should clear the stun flag.
     */
    @Test
    void testUpdateEnemiesClearsExpiredStun() throws Exception {
        mp.stunned = true;
        mp.stunTime = -1L;
        invokeUpdateEnemies();
        assertFalse(mp.stunned, "Stun flag should be cleared once stunTime has elapsed");
    }

    /**
     * When the stun window has not yet expired, updateEnemies() should leave
     * the stun flag set.
     */
    @Test
    void testUpdateEnemiesPreservesActiveStun() throws Exception {
        mp.stunned = true;
        mp.stunTime = Long.MAX_VALUE;
        invokeUpdateEnemies();
        assertTrue(mp.stunned, "Stun flag should remain set while stunTime has not elapsed");
    }

    /**
     * Invokes the private updateEnemies() method on Map via reflection,
     */
    private void invokeUpdateEnemies() throws Exception {
        var m = Map.class.getDeclaredMethod("updateEnemies");
        m.setAccessible(true);
        m.invoke(map);
    }
}