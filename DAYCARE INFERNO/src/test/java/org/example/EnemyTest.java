package org.example;

import org.example.GameState.GameStateSelector;
import org.example.MovingEntities.Enemy;
import org.example.MovingEntities.Player;
import org.junit.jupiter.api.Test;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EnemyTest {

    // Movement Toward player
    @Test
    void testEnemyMovesCloserToPlayer() {
        Player player = new Player(100, 100, 10, 10);
        Enemy enemy = new Enemy(50, 50, 5, 10, 10);

        List<Rectangle> walls = new ArrayList<>();

        int beforeDistance = Math.abs(enemy.getX() - player.getX())
                           + Math.abs(enemy.getY() - player.getY());

        enemy.chasePlayerSmart(player, walls);

        int afterDistance = Math.abs(enemy.getX() - player.getX())
                          + Math.abs(enemy.getY() - player.getY());

        assertTrue(afterDistance < beforeDistance);
    }

    // Wall collison
    @Test
    void testEnemyDoesNotGoThroughWalls() {
        Player player = new Player(100, 50, 10, 10);
        Enemy enemy = new Enemy(50, 50, 5, 10, 10);

        List<Rectangle> walls = new ArrayList<>();

        // Wall directly between enemy and player
        walls.add(new Rectangle(55, 50, 20, 20));

        enemy.chasePlayerSmart(player, walls);

        // Enemy should NOT move into the wall
        Rectangle enemyBounds = new Rectangle(enemy.getX(), enemy.getY(), 10, 10);
        assertFalse(enemyBounds.intersects(walls.get(0)));
    }

    //Anti-Stuck Behavior
    @Test
    void testEnemyEventuallyMovesAroundWall() {
        Player player = new Player(100, 50, 10, 10);
        Enemy enemy = new Enemy(50, 50, 5, 10, 10);

        List<Rectangle> walls = new ArrayList<>();
        walls.add(new Rectangle(55, 50, 20, 20));

        // Simulate multiple steps
        for (int i = 0; i < 10; i++) {
            enemy.chasePlayerSmart(player, walls);
        }

        // Enemy should not be stuck at original position
        assertNotEquals(50, enemy.getX());
    }

    // Player Capture
    @Test
    void testEnemyCatchesPlayer() {
        Player player = new Player(50, 50, 10, 10);
        Enemy enemy = new Enemy(50, 50, 5, 10, 10);

        assertTrue(enemy.caughtPlayer(player));
    }

    // Game Over Trigger
    @Test
    void testEnemyUpdateTriggersGameOver() {
        Player player = new Player(50, 50, 10, 10);
        Enemy enemy = new Enemy(50, 50, 5, 10, 10);

        GameStateSelector gameState = new GameStateSelector();

        List<Rectangle> walls = new ArrayList<>();

        enemy.update(player, gameState, walls);

        assertFalse(player.isAlive());
    }
}