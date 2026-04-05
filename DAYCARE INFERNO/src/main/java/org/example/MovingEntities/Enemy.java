package org.example.MovingEntities;

import org.example.GameState.GameStateSelector;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy extends MovingEntity {

    private int speed;

    // Direction system
    private MovingEntityDirection direction = new MovingEntityDirection();
    private MovingEntityDirection.Direction lastDirection = MovingEntityDirection.Direction.Down;

    private Random random = new Random();

    /** */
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

    // Too long, refractor code review
    /**
     * - wall collision check
     * - avoids reverse direction
     * - random fallback (prevents stuck)
     */
    public void chasePlayerSmart(Player player, List<Rectangle> walls) {

        ArrayList<MoveOption> validMoves = new ArrayList<>();

        // Try all directions
        addMoveIfValid(validMoves, x + speed, y, MovingEntityDirection.Direction.Right, player, walls);
        addMoveIfValid(validMoves, x - speed, y, MovingEntityDirection.Direction.Left, player, walls);
        addMoveIfValid(validMoves, x, y + speed, MovingEntityDirection.Direction.Down, player, walls);
        addMoveIfValid(validMoves, x, y - speed, MovingEntityDirection.Direction.Up, player, walls);

        if (validMoves.isEmpty()) return;

        MoveOption bestMove = null;
        MoveOption reverseMove = null;

        for (MoveOption move : validMoves) {

            if (isReverse(move.dir, lastDirection)) {
                if (reverseMove == null || move.distance < reverseMove.distance) {
                    reverseMove = move;
                }
            } else {
                if (bestMove == null || move.distance < bestMove.distance) {
                    bestMove = move;
                }
            }
        }

        MoveOption chosenMove = (bestMove != null) ? bestMove : reverseMove;

        // fallback to random if still stuck
        if (chosenMove == null) {
            chosenMove = getRandomMove(validMoves);
        }

        if (chosenMove != null) {
            this.x = chosenMove.nextX;
            this.y = chosenMove.nextY;

            this.lastDirection = chosenMove.dir;
            this.direction.setDirection(chosenMove.dir);
        }
    }


    /**
     * Adds valid move (no wall collision)
     */
    private void addMoveIfValid(List<MoveOption> moves, int nextX, int nextY,
                               MovingEntityDirection.Direction dir,
                               Player player, List<Rectangle> walls) {

        if (!collides(nextX, nextY, walls)) {
            int distance = manhattanDistance(nextX, nextY, player.getX(), player.getY());
            moves.add(new MoveOption(nextX, nextY, dir, distance));
        }
    }

    /**
     * Wall collision check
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
     * Manhattan distance (grid-friendly)
     */
    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    // Compicated statement, refractor
    /**
     * Prevents immediate reverse movement
     */
    private boolean isReverse(MovingEntityDirection.Direction d1,
                              MovingEntityDirection.Direction d2) {

        return (d1 == MovingEntityDirection.Direction.Up && d2 == MovingEntityDirection.Direction.Down) ||
               (d1 == MovingEntityDirection.Direction.Down && d2 == MovingEntityDirection.Direction.Up) ||
               (d1 == MovingEntityDirection.Direction.Left && d2 == MovingEntityDirection.Direction.Right) ||
               (d1 == MovingEntityDirection.Direction.Right && d2 == MovingEntityDirection.Direction.Left);
    }

    /**
     * Random fallback (anti-stuck)
     */
    private MoveOption getRandomMove(List<MoveOption> moves) {
        return moves.get(random.nextInt(moves.size()));
    }

    /**
     * Player collision
     */
    public boolean caughtPlayer(Player player) {
        Rectangle enemyBounds = new Rectangle(x, y, width, height);
        return enemyBounds.intersects(player.getBounds());
    }

    /**
     * For testing/debugging
     */
    public MovingEntityDirection.Direction getCurrentDirection() {
        return direction.getDirection();
    }


    // Refractor this, too long
    /**
     * Helper class
     */
    private static class MoveOption {
        int nextX;
        int nextY;
        MovingEntityDirection.Direction dir;
        int distance;

        MoveOption(int nextX, int nextY,
                   MovingEntityDirection.Direction dir,
                   int distance) {
            this.nextX = nextX;
            this.nextY = nextY;
            this.dir = dir;
            this.distance = distance;
        }
    }
}