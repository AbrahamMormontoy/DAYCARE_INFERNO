package org.example;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RoomData {

    private final int sq;
    private final int size;
    private ArrayList<Rectangle> walls;
    private ArrayList<Rectangle> rooms;

    public RoomData(int size) {
        this.walls = new  ArrayList<Rectangle>();
        this.size = size;
        this.sq = size / 64;
        BuildLevelZero();

    }

    public ArrayList<Rectangle> getWalls() {
        return walls;
    }
    public ArrayList<Rectangle> getRooms() {
        return rooms;
    }

    private void BuildLevelZero(){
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
        walls.add(new Rectangle(0, sq * 27, sq * 11, sq));
        walls.add(new Rectangle(sq * 13, sq * 27, sq, sq * 12));
        walls.add(new Rectangle(0, sq * 39, sq * 14, sq));
        walls.add(new Rectangle(sq * 17, sq * 37, sq * 15, sq));

    }
}
