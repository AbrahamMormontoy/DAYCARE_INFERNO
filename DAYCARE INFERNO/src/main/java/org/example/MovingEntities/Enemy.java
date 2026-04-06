package org.example.MovingEntities;

import org.example.GameState.GameStateSelector;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Enemy extends MovingEntity {

    private int speed;

    private MovingEntityDirection direction = new MovingEntityDirection();
    private MovingEntityDirection.Direction lastDirection = MovingEntityDirection.Direction.Down;

    private Random random = new Random();

    public Enemy(int x, int y, int speed, int width, int height) {
        super(x, y, width, height);
        this.speed = speed;
    }

    /**
     * Updates enemy each frame
     */
    public void update(Player player, GameStateSelector gameStateSelector, List<Rectangle> walls) {
        chasePlayerSmart(player, walls);

        if (caughtPlayer(player)) {
            player.hitFire(gameStateSelector);
        }
    }

    /**
     * Main AI movement (clean version)
     */
    public void chasePlayerSmart(Player player, List<Rectangle> walls) {
        List<MoveOption> moves = getValidMoves(player, walls);

        if (moves.isEmpty()) return;

        MoveOption chosenMove = chooseMove(moves);

        if (chosenMove == null) {
            chosenMove = getRandomMove(moves);
        }

        applyMove(chosenMove);
    }

    /**
     * Generate all valid moves (no wall collision)
     */
    private List<MoveOption> getValidMoves(Player player, List<Rectangle> walls) {
        List<MoveOption> moves = new ArrayList<>();

        addMoveIfValid(moves, x + speed, y, MovingEntityDirection.Direction.Right, player, walls);
        addMoveIfValid(moves, x - speed, y, MovingEntityDirection.Direction.Left, player, walls);
        addMoveIfValid(moves, x, y + speed, MovingEntityDirection.Direction.Down, player, walls);
        addMoveIfValid(moves, x, y - speed, MovingEntityDirection.Direction.Up, player, walls);

        return moves;
    }

    /**
     * Choose best move (greedy + no reverse)
     */
    private MoveOption chooseMove(List<MoveOption> moves) {
        MoveOption best = null;
        MoveOption reverse = null;

        for (MoveOption move : moves) {
            if (isReverse(move.dir, lastDirection)) {
                reverse = pickCloser(reverse, move);
            } else {
                best = pickCloser(best, move);
            }
        }

        return (best != null) ? best : reverse;
    }

    /**
     * Pick closer move based on distance
     */
    private MoveOption pickCloser(MoveOption current, MoveOption candidate) {
        if (current == null || candidate.distance < current.distance) {
            return candidate;
        }
        return current;
    }

    /**
     * Apply movement and update direction
     */
    private void applyMove(MoveOption move) {
        if (move == null) return;

        this.x = move.nextX;
        this.y = move.nextY;

        this.lastDirection = move.dir;
        this.direction.setDirection(move.dir);
    }

    /**
     * Adds valid move if no wall collision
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
     * Manhattan distance (grid movement)
     */
    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    /**
     * Checks if move reverses direction
     */
    private boolean isReverse(MovingEntityDirection.Direction d1,
                              MovingEntityDirection.Direction d2) {
        return getOpposite(d1) == d2;
    }

    /**
     * Returns opposite direction
     */
    private MovingEntityDirection.Direction getOpposite(MovingEntityDirection.Direction dir) {
        switch (dir) {
            case Up: return MovingEntityDirection.Direction.Down;
            case Down: return MovingEntityDirection.Direction.Up;
            case Left: return MovingEntityDirection.Direction.Right;
            case Right: return MovingEntityDirection.Direction.Left;
        }
        return dir;
    }

    /**
     * Random fallback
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

    /**
     * Represents a possible movement option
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