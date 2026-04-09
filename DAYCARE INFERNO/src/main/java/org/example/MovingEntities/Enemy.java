package org.example.MovingEntities;

import org.example.GameState.GameStateSelector;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Class that represents the enemy in the game, a moving entity that chases the player and causes damage on contact
 */
public class Enemy extends MovingEntity {

    private int speed;

    private MovingEntityDirection direction = new MovingEntityDirection();
    private MovingEntityDirection.Direction lastDirection = MovingEntityDirection.Direction.Down;

    private Random random = new Random();

    /**
     * Constructor for the enemy
     * @param x the x coordinate of the enemy
     * @param y the y coordinate of the enemy
     * @param speed the speed of the enemy
     * @param width the width of the enemy
     * @param height the height of the enemy
     */
    public Enemy(int x, int y, int speed, int width, int height) {
        super(x, y, width, height);
        this.speed = speed;
    }

    /**
     * Updates enemy each frame
     * @param player the player object to chase
     * @param gameStateSelector the game state selector to apply damage to the player
     * @param walls the list of wall rectangles to check for collisions against
     */
    public void update(Player player, GameStateSelector gameStateSelector, List<Rectangle> walls) {
        chasePlayerSmart(player, walls);

        if (caughtPlayer(player)) {
            player.hitFire(gameStateSelector);
        }
    }

    /**
     * Main AI movement (clean version)
     * @param player the player object to chase
     * @param walls the list of wall rectangles to check for collisions against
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
     * @param player the player object to calculate distance to
     * @param walls the list of wall rectangles to check for collisions against
     * @return a list of valid move options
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
     * @param moves the list of valid move options to choose from
     * @return the chosen move option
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
     * @param current the current best move option
     * @param candidate the new move option to compare against the current best
     * @return the move option that is closer to the player
     */
    private MoveOption pickCloser(MoveOption current, MoveOption candidate) {
        if (current == null || candidate.distance < current.distance) {
            return candidate;
        }
        return current;
    }

    /**
     * Apply movement and update direction
     * @param move the move option to apply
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
     * @param moves the list of valid moves to add to
     * @param nextX the x coordinate of the next position if this move is taken
     * @param nextY the y coordinate of the next position if this move is taken
     * @param dir the direction of this move
     * @param player the player object to calculate distance to
     * @param walls the list of wall rectangles to check for collisions against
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
     * @param nextX the x coordinate of the next position
     * @param nextY the y coordinate of the next position
     * @param walls the list of wall rectangles to check against
     * @return true if the next position collides with any wall, false otherwise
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
     * @param x1 the x coordinate of the first point
     * @param y1 the y coordinate of the first point
     * @param x2 the x coordinate of the second point
     * @param y2 the y coordinate of the second point
     * @return the Manhattan distance between two points
     */
    private int manhattanDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    /**
     * Checks if move reverses direction
     * @param d1 the first direction to compare
     * @param d2 the second direction to compare
     * @return true if the move reverses direction, false otherwise
     */
    private boolean isReverse(MovingEntityDirection.Direction d1,
                              MovingEntityDirection.Direction d2) {
        return getOpposite(d1) == d2;
    }

    /**
     * Returns opposite direction
     * @param dir the direction to find the opposite of
     * @return the opposite direction of the given direction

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
     * @return a random move option from the list of valid moves
     */
    private MoveOption getRandomMove(List<MoveOption> moves) {
        return moves.get(random.nextInt(moves.size()));
    }

    /**
     * Player collision
     * @param player the player object to check collision with
     * @return true if the enemy's bounds intersect with the player's bounds, false otherwise
     */
    public boolean caughtPlayer(Player player) {
        Rectangle enemyBounds = new Rectangle(x, y, width, height);
        return enemyBounds.intersects(player.getBounds());
    }

    /**
     * For testing/debugging
     * @return the current direction the enemy is facing
     */
    public MovingEntityDirection.Direction getCurrentDirection() {
        return direction.getDirection();
    }

    /**
     * Represents a possible movement option
     * nextX and nextY are the coordinates if this move is taken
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