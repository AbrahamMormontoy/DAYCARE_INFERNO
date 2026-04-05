package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.example.GameState.GameStateSelector;
import org.example.GameState.ScoreSystem;
import org.example.MovingEntities.Player;

public class PlayerTest {

    @Test
    void testMovement() {
        Player player = new Player(10, 10, 5, 5);

        player.moveUp();
        assertEquals(9, player.getY());

        player.moveDown();
        assertEquals(10, player.getY());

        player.moveLeft();
        assertEquals(9, player.getX());

        player.moveRight();
        assertEquals(10, player.getX());
    }

    @Test
    void testCollectChild() {
        GameStateSelector gameState = new GameStateSelector();
        ScoreSystem scoreSystem = new ScoreSystem(gameState);
        Player player = new Player(0, 0, 5, 5);

        player.collectChild(scoreSystem);

        assertEquals(1, player.getChildrenCollected());
        assertEquals(1, scoreSystem.getKidsRescued());
    }

    @Test
    void testCollectBelonging() {
        GameStateSelector gameState = new GameStateSelector();
        ScoreSystem scoreSystem = new ScoreSystem(gameState);
        Player player = new Player(0, 0, 5, 5);

        player.collectBelonging(scoreSystem);

        assertEquals(1, scoreSystem.getBelongingCollected());
    }

    @Test
    void testHitDebris() {
        GameStateSelector gameState = new GameStateSelector();
        ScoreSystem scoreSystem = new ScoreSystem(gameState);
        Player player = new Player(0, 0, 5, 5);

        player.hitDebris(scoreSystem);

        assertTrue(player.isStunned());
    }

    @Test
    void testRecoverFromStun() {
        GameStateSelector gameState = new GameStateSelector();
        ScoreSystem scoreSystem = new ScoreSystem(gameState);
        Player player = new Player(0, 0, 5, 5);

        player.hitDebris(scoreSystem);
        player.recoverFromStun();

        assertFalse(player.isStunned());
    }

    @Test
    void testHitFire() {
        GameStateSelector gameState = new GameStateSelector();
        Player player = new Player(0, 0, 5, 5);

        player.hitFire(gameState);

        assertFalse(player.isAlive());
        assertEquals(GameStateSelector.GameStates.GameOver,
                     gameState.getCurrentGameState());
    }

    @Test
    void testBounds() {
        Player player = new Player(10, 20, 5, 5);

        assertEquals(10, player.getBounds().x);
        assertEquals(20, player.getBounds().y);
        assertEquals(5, player.getBounds().width);
        assertEquals(5, player.getBounds().height);
    }
}