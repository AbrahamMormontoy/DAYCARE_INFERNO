package org.example;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Rectangle;

import org.example.Rewards.Reward;



public class EnemyManager {
    private ArrayList<Debris> debrisList;
    private Random random;
    private int amountOfDebris = 10;
    private Debris debris;

    private int mapWidth;
    private int mapHeight;
    private int cellSize;
    private ArrayList<Rectangle> walls;
    private ArrayList<Reward> rewards;

    public EnemyManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Reward> rewards) {
        debrisList = new ArrayList<>();
        this.random = new Random();
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.cellSize = cellSize;
        this.walls = walls;
        this.rewards = rewards;
        spawnDebris(mapWidth, mapHeight);
    }

    public void spawnDebris(int mapWidth, int mapHeight) {
        for (int i = 0; i < amountOfDebris; i++) {
            int x = randomX();
            int y = randomY();
            debris = new Debris(x, y, cellSize);
            boolean invalidPosition = false;

            /** Checks if the child spawns on a wall */
            for (Rectangle wall : walls) {
                if (debris.getBounds().intersects(wall)) {
                    invalidPosition = true;
                    break;
                }
            } 

            /** Checks if the child spawns on another reward */
            if (!invalidPosition) {
                for (Debris debri : debrisList) {
                    if (debris.getBounds().intersects(debri.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            if (!invalidPosition) {
                for (Reward reward : rewards) {
                     if (debris.getBounds().intersects(reward.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            /** If the position is valid, add the child to the list of rewards */
            if (!invalidPosition) {
                debrisList.add(debris);
            } else {
                i--;
            }
        }
    }

        /**
     * Get the rewards in the map in a ArrayList
     * @return ArrayList of rewards in the map
     */
    public ArrayList<Debris> getDebris() {
        return debrisList;
    }

    /** @return the x-coordinate of a random position within the map boundaries and the cell size */
    public int randomX() {
        int cells = mapWidth / cellSize;
        return  random.nextInt(cells) * cellSize;
    }

    /** @return the y-coordinate of a random position within the map boundaries and the cell size */
    public int randomY() {
        int cells = mapHeight / cellSize;
        return  random.nextInt(cells) * cellSize;
    }
}