package org.example;

import org.example.GameState.GameStateSelector;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents an enemy (fire/living flare) in the game.
 * Uses greedy movement with wall collision checking and better direction choice.
 */
public class Enemy extends MovingEntity {

    private int speed;

    // Remember last movement direction to reduce back-and-forth getting stuck
    private int lastDx = 0;
    private int lastDy = 0;

    public Enemy(int x, int y, int speed, int width, int height) {
        super(x, y, width, height);
        this.speed = speed;
    }

    /**
     * Updates the enemy each game tick.
     *
     * @param player the player being chased
     * @param gameStateSelector the game state selector
     * @param walls the walls on the map
     */
    public void update(Player player, GameStateSelector gameStateSelector, List<Rectangle> walls) {
        chasePlayerSmart(player, walls);

        if (caughtPlayer(player)) {
            player.hitFire(gameStateSelector);
        }
    }

    /**
     * Improved greedy movement:
     * - checks all 4 directions
     * - ignores moves that hit walls
     * - picks the move that gets closest to the player
     * - avoids reversing direction unless necessary
     *
     * @param player the player being chased
     * @param walls the walls on the map
     */
    public void chasePlayerSmart(Player player, List<Rectangle> walls) {
        ArrayList<MoveOption> validMoves = new ArrayList<>();

        // Try right
        addMoveIfValid(validMoves, x + speed, y, 1, 0, player, walls);

        // Try left
        addMoveIfValid(validMoves, x - speed, y, -1, 0, player, walls);

        // Try down
        addMoveIfValid(validMoves, x, y + speed, 0, 1, player, walls);

        // Try up
        addMoveIfValid(validMoves, x, y - speed, 0, -1, player, walls);

        if (validMoves.isEmpty()) {
            return;
        }

        MoveOption bestMove = null;
        MoveOption reverseMove = null;

        for (MoveOption move : validMoves) {
            // Check if this move is directly reversing the previous move
            if (move.dx == -lastDx && move.dy == -lastDy) {
                if (reverseMove == null || move.distance < reverseMove.distance) {
                    reverseMove = move;
                }
            } else {
                if (bestMove == null || move.distance < bestMove.distance) {
                    bestMove = move;
                }
            }
        }

        // If only reverse is possible, use it
        if (bestMove == null) {
            bestMove = reverseMove;
        }

        if (bestMove != null) {
            this.x = bestMove.nextX;
            this.y = bestMove.nextY;
            this.lastDx = bestMove.dx;
            this.lastDy = bestMove.dy;
        }
    }

    /**
     * Adds a possible move if it does not collide with a wall.
     */
    private void addMoveIfValid(List<MoveOption> moves, int nextX, int nextY,
                                int dx, int dy, Player player, List<Rectangle> walls) {
        if (!collides(nextX, nextY, walls)) {
            int distance = manhattanDistance(nextX, nextY, player.getX(), player.getY());
            moves.add(new MoveOption(nextX, nextY, dx, dy, distance));
        }
    }

    /**
     * Checks whether the enemy would collide with a wall at the given position.
     */
    private boolean collides(int nextX, int nextY, List<Rectangle> walls) {
        Rectangle nextBounds = new Rectangle(nextX, nextY, width, height);

        for (Rectangle wall : walls) {
            if (wall.intersects(nextBounds)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Manhattan distance works well for grid-like maps.
     */
    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    /**
     * Checks whether the enemy has caught the player.
     */
    public boolean caughtPlayer(Player player) {
        Rectangle enemyBounds = new Rectangle(x, y, width, height);
        return enemyBounds.intersects(player.getBounds());
    }

    /**
     * Small helper class for candidate moves.
     */
    private static class MoveOption {
        int nextX;
        int nextY;
        int dx;
        int dy;
        int distance;

        MoveOption(int nextX, int nextY, int dx, int dy, int distance) {
            this.nextX = nextX;
            this.nextY = nextY;
            this.dx = dx;
            this.dy = dy;
            this.distance = distance;
        }
    }
}