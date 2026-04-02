package org.example;


public class MovingEntityDirection {
    public enum Direction {
        Up,
        Down,
        Left, 
        Right
    }

    private Direction currentDirection;

    public MovingEntityDirection() {
        this.currentDirection = Direction.Down;
    }

    public Direction getDirection() {
        return this.currentDirection;
    }

    public void setDirection(Direction d){
        this.currentDirection = d;
    }
}
