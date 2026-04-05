package org.example.MovingEntities;

/**
 * MovingEntityDirection class keeps track of the direction moving entities 
 * are facing to help the Render class
 */
public class MovingEntityDirection {
    /**
     * public enum to keep track of directions
     */
    public enum Direction {
        Up,
        Down,
        Left, 
        Right
    }

    private Direction currentDirection;

    /**
     * constructor that sets default direction to down
     */
    public MovingEntityDirection() {
        this.currentDirection = Direction.Down;
    }

    /**
     * returns direction of entity 
     * @return direction entity is facing
     */
    public Direction getDirection() {
        return this.currentDirection;
    }

    /**
     * sets direction of entity 
     * @param d direction entity is facing
     */
    public void setDirection(Direction d){
        this.currentDirection = d;
    }
}
