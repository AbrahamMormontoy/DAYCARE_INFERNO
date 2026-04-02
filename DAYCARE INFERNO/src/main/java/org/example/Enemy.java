package org.example;

import org.example.GameState.GameStateSelector;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents an enemy (fire/living flare) in the game.
 * Uses greedy movement with wall collision checking and improved anti-stuck logic.
 */
public class Enemy extends MovingEntity {

    private int speed;

    private int lastDx = 0;
    private int lastDy = 0;

    private Random random = new Random();

    public Enemy(int x, int y, int speed, int width, int height) {
        super(x, y, width, height);
        this.speed = speed;
    }

    public void update(Player player, GameStateSelector gameStateSelector, List<Rectangle> walls) {
        chasePlayerSmart(player, walls);

        if (caughtPlayer(player)) {
            player.hitFire(gameStateSelector);
        }
    }

    public void chasePlayerSmart(Player player, List<Rectangle> walls) {
        ArrayList<MoveOption> validMoves = new ArrayList<>();

        // Try all 4 directions
        addMoveIfValid(validMoves, x + speed, y, 1, 0, player, walls);
        addMoveIfValid(validMoves, x - speed, y, -1, 0, player, walls);
        addMoveIfValid(validMoves, x, y + speed, 0, 1, player, walls);
        addMoveIfValid(validMoves, x, y - speed, 0, -1, player, walls);

        if (validMoves.isEmpty()) {
            return; // No valid moves → stay in place
        }

        MoveOption bestMove = null;
        MoveOption reverseMove = null;

        for (MoveOption move : validMoves) {

            // Check reverse direction
            if (move.dx == -lastDx && move.dy == -lastDy) {
                if (reverseMove == null || move.distance <= reverseMove.distance) {
                    reverseMove = move;
                }
            } else {
                // <= helps reduce jitter when distances are equal
                if (bestMove == null || move.distance <= bestMove.distance) {
                    bestMove = move;
                }
            }
        }

        // Prefer best move, otherwise reverse, otherwise random
        MoveOption chosenMove = bestMove;

        if (chosenMove == null) {
            chosenMove = reverseMove;
        }

        if (chosenMove == null) {
            chosenMove = getRandomMove(validMoves);
        }

        // Apply movement
        if (chosenMove != null) {
            this.x = chosenMove.nextX;
            this.y = chosenMove.nextY;
            this.lastDx = chosenMove.dx;
            this.lastDy = chosenMove.dy;
        }
    }

    /**
     * Random fallback to avoid getting stuck
     */
    private MoveOption getRandomMove(List<MoveOption> moves) {
        if (moves.isEmpty()) return null;
        return moves.get(random.nextInt(moves.size()));
    }

    private void addMoveIfValid(List<MoveOption> moves, int nextX, int nextY,
                               int dx, int dy, Player player, List<Rectangle> walls) {
        if (!collides(nextX, nextY, walls)) {
            int distance = manhattanDistance(nextX, nextY, player.getX(), player.getY());
            moves.add(new MoveOption(nextX, nextY, dx, dy, distance));
        }
    }

    private boolean collides(int nextX, int nextY, List<Rectangle> walls) {
        Rectangle nextBounds = new Rectangle(nextX, nextY, width, height);

        for (Rectangle wall : walls) {
            if (wall.intersects(nextBounds)) {
                return true;
            }
        }
        return false;
    }

    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public boolean caughtPlayer(Player player) {
        Rectangle enemyBounds = new Rectangle(x, y, width, height);
        return enemyBounds.intersects(player.getBounds());
    }

    /**
     * Helper class for candidate moves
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