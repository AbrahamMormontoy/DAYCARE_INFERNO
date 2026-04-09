package org.example.Visuals;
import java.awt.*;
import java.util.ArrayList;

/**
 * Class that holds all the data for the rooms and walls in the game, as well as the exit and scoreboard zone
 */
public class RoomData {

    private final int sq;
    private final int size;
    private ArrayList<Rectangle> walls;
    private ArrayList<Rectangle> rooms;
    private Rectangle exit;
    private Rectangle scoreboard_zone;

    /**
     * RoomData Constructor, sets up an ArrayList of Rooms and Walls and defines the
     * size of a single 'square' game tile.
     * @param size the size of the map in pixels, must be a multiple of 64
     */
    public RoomData(int size) {
        this.walls = new  ArrayList<Rectangle>();
        this.rooms = new ArrayList<Rectangle>();
        this.exit = new Rectangle(0,0,0,0);
        this.size = size;
        this.sq = size / 64;
        BuildLevelZero();
    }

    /**
     * Basic getter for walls
     * @return ArrayList of all Walls in the current level
     */
    public ArrayList<Rectangle> getWalls() {
        return walls;
    }

    /**
     * Basic getter for rooms
     * @return ArrayList of all Rooms in the current level
     */
    public ArrayList<Rectangle> getRooms() {
        return rooms;
    }

    /**
     * Basic getter for exit
     * @return exit rectangle
     */
    public Rectangle getExit() {
        return exit;
    }

    /**
     * Basic getter for scoreboard zone
     * @return scoreboard zone rectangle
     */
    public Rectangle getScoreboard_zone() {
        return scoreboard_zone;
    }

    /**
     * Builds the basic 'Level Zero', the default level.
     * Hard-coded rooms and walls
      */
    private void BuildLevelZero(){

        // BOTTOM OF MAP WALL FOR SCORE AREA

        walls.add(new Rectangle(sq, size - sq * 8, size - sq * 2, sq * 7));

        // OTHER WALLS

        walls.add(new Rectangle(0, 0, size, sq));
        walls.add(new Rectangle(0, sq, sq, size - sq));
        walls.add(new Rectangle(0, size - sq, size, sq));
        walls.add(new Rectangle(size - sq, 0, sq, size - sq));


        walls.add(new Rectangle(sq * 4, 0, sq, sq * 24));
        walls.add(new Rectangle(sq * 8, sq * 23, sq * 10, sq));
        walls.add(new Rectangle(sq * 17, sq * 14, sq, sq * 10));
        walls.add(new Rectangle(sq * 17, sq * 9, sq, sq * 2));
        walls.add(new Rectangle(sq * 4, sq * 8, sq * 14, sq));

        walls.add(new Rectangle(sq * 12, sq * 4, sq * 24, sq));
        walls.add(new Rectangle(sq * 21, sq * 4, sq, sq * 14));
        walls.add(new Rectangle(sq * 21, sq * 21, sq, sq * 12));
        walls.add(new Rectangle(sq * 40, sq * 4, sq * 8, sq));

        walls.add(new Rectangle(sq * 17, sq * 27, sq, sq * 10));
        walls.add(new Rectangle(0, sq * 27, sq * 10, sq));
        walls.add(new Rectangle(sq * 13, sq * 27, sq, sq * 12));
        walls.add(new Rectangle(0, sq * 39, sq * 14, sq));
        walls.add(new Rectangle(sq * 17, sq * 37, sq * 16, sq));

        walls.add(new Rectangle(sq * 21, sq * 32, sq * 12, sq));
        walls.add(new Rectangle(sq * 21, sq * 17, sq * 6, sq));
        walls.add(new Rectangle(sq * 30, sq * 17, sq * 6, sq));
        walls.add(new Rectangle(sq * 36, sq * 8, sq, sq * 10));
        walls.add(new Rectangle(sq * 36, sq * 4, sq, sq));
        walls.add(new Rectangle(sq * 40, sq * 8, sq, sq * 15));
        walls.add(new Rectangle(sq * 48, sq * 4, sq, sq * 15));

        walls.add(new Rectangle(sq * 48, sq * 9, sq * 6, sq));
        walls.add(new Rectangle(sq * 57, sq * 9, sq * 6, sq));
        walls.add(new Rectangle(sq * 48, sq * 19, sq * 6, sq));
        walls.add(new Rectangle(sq * 57, sq * 19, sq * 6, sq));

        walls.add(new Rectangle(sq * 40, sq * 26, sq, sq * 10));
        walls.add(new Rectangle(sq * 40, sq * 36, sq * 10, sq));
        walls.add(new Rectangle(sq * 53, sq * 36, sq * 10, sq));
        walls.add(new Rectangle(sq * 36, sq * 21, sq, sq * 28));
        walls.add(new Rectangle(sq * 32, sq * 21, sq, sq * 6));
        walls.add(new Rectangle(sq * 22, sq * 21, sq * 3, sq));
        walls.add(new Rectangle(sq * 28, sq * 21, sq * 4, sq));
        walls.add(new Rectangle(sq * 32, sq * 30, sq, sq * 2));

        // bottom loop-around
        walls.add(new Rectangle(sq * 4, sq * 43, sq * 20, sq));
        walls.add(new Rectangle(sq * 4, sq * 43, sq, sq * 10));
        walls.add(new Rectangle(sq * 4, sq * 52, sq * 8, sq));
        walls.add(new Rectangle(sq * 15, sq * 52, sq * 45, sq));
        walls.add(new Rectangle(sq * 59, sq * 40, sq, sq * 12));

        walls.add(new Rectangle(sq * 46, sq * 40, sq * 13, sq));
        walls.add(new Rectangle(sq * 37, sq * 40, sq * 6, sq));
        walls.add(new Rectangle(sq * 25, sq * 48, sq * 11, sq));
        walls.add(new Rectangle(sq * 24, sq * 41, sq, sq * 8));

        // LEVEL ZERO ROOMS

        rooms.add(new Rectangle(sq * 5, sq * 9, sq * 12, sq * 14));
        rooms.add(new Rectangle(sq * 22, sq * 5, sq * 14, sq * 12));
        rooms.add(new Rectangle(sq * 22, sq * 22, sq * 10, sq * 10));
        rooms.add(new Rectangle(sq * 41, sq * 5, sq * 7, sq * 31));
        rooms.add(new Rectangle(sq * 48, sq * 20, sq * 15, sq * 16));
        rooms.add(new Rectangle(sq * 49, sq * 10, sq * 14, sq * 9));
        rooms.add(new Rectangle(sq * 49, sq, sq * 14, sq * 8));
        rooms.add(new Rectangle(sq, sq * 28, sq * 12, sq * 11));
        rooms.add(new Rectangle(sq * 5, sq * 44, sq * 19, sq * 8));
        rooms.add(new Rectangle(sq * 37, sq * 41, sq * 22, sq * 11));
        rooms.add(new Rectangle(sq * 25, sq * 38, sq * 11, sq * 10));

        // LEVEL ZERO EXIT

        exit = new Rectangle(sq, sq, sq * 3, sq);

        // SCOREBOARD AREA

        scoreboard_zone = new Rectangle(sq, size - sq * 7, size - sq * 2, sq * 6);

    }
}
