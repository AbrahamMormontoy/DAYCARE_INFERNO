package org.example.GameScreens;

import org.example.GameState.GameStateSelector;
import org.example.GameState.GameStateSelector.GameStates;
import org.example.Rewards.Reward;
import org.example.Debris;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration tests for the Map class.
 * Covers player movement, pause behaviour, win/lose state transitions,
 * debris collisions, reward collisions, and score-driven game over.
 */
public class MapIntegrationTest {

    private GameStateSelector gameState;
    private Map map;

    @BeforeEach
    void setUp() {
        gameState = new GameStateSelector();
        gameState.setCurrentGameStateRunning();
        map = new Map(gameState);
    }


    /**
     * Moving right should increase the player's x-coordinate.
     */
    @Test
    void testPlayerMovesRight() {
        int initialX = getPlayerX();
        map.movePlayer(12, 0);
        assertTrue(getPlayerX() > initialX,
                "Player x should increase after moving right");
    }

    /**
     * Moving down should increase the player's y-coordinate.
     */
    @Test
    void testPlayerMovesDown() {
        int initialY = getPlayerY();
        map.movePlayer(0, 12);
        assertTrue(getPlayerY() > initialY,
                "Player y should increase after moving down");
    }

    /**
     * Moving left should decrease the player's x-coordinate.
     */
    @Test
    void testPlayerMovesLeft() {
        int initialX = getPlayerX();
        map.movePlayer(-12, 0);
        assertTrue(getPlayerX() < initialX,
                "Player x should decrease after moving left");
    }

    /**
     * Moving up should decrease the player's y-coordinate.
     */
    @Test
    void testPlayerMovesUp() {
        int initialY = getPlayerY();
        map.movePlayer(0, -12);
        assertTrue(getPlayerY() < initialY,
                "Player y should decrease after moving up");
    }

    /**
     * The player must not move off the left edge of the map (x must stay >= 0).
     */
    @Test
    void testPlayerCannotMoveOffLeftEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(-12, 0);
        }
        assertTrue(getPlayerX() >= 0, "Player x must never go below 0");
    }

    /**
     * The player must not move off the top edge of the map (y must stay >= 0).
     */
    @Test
    void testPlayerCannotMoveOffTopEdge() {
        for (int i = 0; i < 100; i++) {
            map.movePlayer(0, -12);
        }
        assertTrue(getPlayerY() >= 0, "Player y must never go below 0");
    }

    /**
     * movePlayer should have no effect when the game state is GameOver.
     */
    @Test
    void testPlayerDoesNotMoveWhenGameOver() {
        gameState.setCurrentGameStateGameOver();
        int x = getPlayerX();
        int y = getPlayerY();
        map.movePlayer(12, 0);
        assertEquals(x, getPlayerX(), "x should not change when game is over");
        assertEquals(y, getPlayerY(), "y should not change when game is over");
    }

    /**
     * movePlayer should have no effect while the game is paused.
     */
    @Test
    void testPlayerDoesNotMoveWhenPaused() {
        map.togglePause();
        int x = getPlayerX();
        map.movePlayer(12, 0);
        assertEquals(x, getPlayerX(), "x should not change while paused");
        map.togglePause();
    }


    /**
     * Calling togglePause once while running should pause the game.
     */
    @Test
    void testTogglePausePausesGame() {
        assertFalse(isMapPaused(), "Game should not be paused initially");
        map.togglePause();
        assertTrue(isMapPaused(), "Game should be paused after first toggle");
        map.togglePause();
    }

    /**
     * Calling togglePause twice should return the game to the un-paused state.
     */
    @Test
    void testTogglePauseTogglesBackToRunning() {
        map.togglePause();
        map.togglePause();
        assertFalse(isMapPaused(), "Game should be un-paused after two toggles");
    }

    /**
     * togglePause should have no effect when the game state is GameOver.
     */
    @Test
    void testTogglePauseIgnoredWhenGameOver() {
        gameState.setCurrentGameStateGameOver();
        map.togglePause();
        assertFalse(isMapPaused(),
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
     * that debris as hit and set the player stun flag.
     */
    @Test
    void testDebrisCollisionMarksDebrisHitAndStunsPlayer() {
        ArrayList<Debris> debrisList = getDebrisFromMap();
        assertFalse(debrisList.isEmpty(), "There should be debris on the map");

        Debris firstDebris = debrisList.get(0);
        setPlayerPosition(firstDebris.getX(), firstDebris.getY());
        map.DebrisCollisions();

        assertTrue(firstDebris.isHit(), "Debris should be marked as hit after collision");
        assertTrue(isMapStunned(), "Player should be stunned after hitting debris");
    }

    /**
     * A debris piece that is already hit should not stun the player again.
     */
    @Test
    void testAlreadyHitDebrisDoesNotStunAgain() {
        ArrayList<Debris> debrisList = getDebrisFromMap();
        Debris firstDebris = debrisList.get(0);
        firstDebris.setHit(true);

        setPlayerPosition(firstDebris.getX(), firstDebris.getY());
        map.DebrisCollisions();

        assertFalse(isMapStunned(),
                "Player should NOT be stunned by already-hit debris");
    }

    /**
     * Overlapping a KID reward should mark it as collected.
     */
    @Test
    void testKidRewardCollectionMarksRewardCollected() {
        ArrayList<Reward> rewards = getRewardsFromMap();
        Reward kid = rewards.stream()
                .filter(r -> r.getType() == Reward.RewardType.KID)
                .findFirst()
                .orElse(null);
        assertNotNull(kid, "There should be at least one KID reward on the map");

        setPlayerPosition(kid.getX(), kid.getY());
        map.RewardCollisions();

        assertTrue(kid.isCollected(), "KID reward should be marked as collected");
    }

    /**
     * An already-collected reward should not be processed again.
     */
    @Test
    void testAlreadyCollectedRewardIsSkipped() {
        ArrayList<Reward> rewards = getRewardsFromMap();
        Reward kid = rewards.stream()
                .filter(r -> r.getType() == Reward.RewardType.KID)
                .findFirst()
                .orElse(null);
        assertNotNull(kid);
        kid.setCollected(true);

        setPlayerPosition(kid.getX(), kid.getY());
        assertDoesNotThrow(() -> map.RewardCollisions());
        assertTrue(kid.isCollected());
    }

    /** @return the player's current x-coordinate. */
    private int getPlayerX() {
        try {
            var f = Map.class.getDeclaredField("player");
            f.setAccessible(true);
            return (int) f.get(map).getClass().getMethod("getX").invoke(f.get(map));
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for player.getX()", e);
        }
    }

    /** @return the player's current y-coordinate. */
    private int getPlayerY() {
        try {
            var f = Map.class.getDeclaredField("player");
            f.setAccessible(true);
            return (int) f.get(map).getClass().getMethod("getY").invoke(f.get(map));
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for player.getY()", e);
        }
    }

    /** Teleports the player to the given coordinates. */
    private void setPlayerPosition(int x, int y) {
        try {
            var f = Map.class.getDeclaredField("player");
            f.setAccessible(true);
            var player = f.get(map);
            player.getClass().getMethod("setPosition", int.class, int.class).invoke(player, x, y);
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for player.setPosition()", e);
        }
    }

    /** @return the map's current paused flag. */
    private boolean isMapPaused() {
        try {
            var f = Map.class.getDeclaredField("paused");
            f.setAccessible(true);
            return (boolean) f.get(map);
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for map.paused", e);
        }
    }

    /** @return the map's current stunned flag. */
    private boolean isMapStunned() {
        try {
            var f = Map.class.getDeclaredField("stunned");
            f.setAccessible(true);
            return (boolean) f.get(map);
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for map.stunned", e);
        }
    }

    /** @return the live debris list from the map. */
    @SuppressWarnings("unchecked")
    private ArrayList<Debris> getDebrisFromMap() {
        try {
            var f = Map.class.getDeclaredField("debrisList");
            f.setAccessible(true);
            return (ArrayList<Debris>) f.get(map);
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for map.debrisList", e);
        }
    }

    /** @return the live rewards list from the map's RewardManager. */
    @SuppressWarnings("unchecked")
    private ArrayList<Reward> getRewardsFromMap() {
        try {
            var f = Map.class.getDeclaredField("rewardManager");
            f.setAccessible(true);
            var rm = f.get(map);
            return (ArrayList<Reward>) rm.getClass().getMethod("getRewards").invoke(rm);
        } catch (Exception e) {
            throw new RuntimeException("Reflection failed for rewardManager.getRewards()", e);
        }
    }
}
