package org.example.Punishments;
import java.util.ArrayList;
import java.util.Random;
import java.awt.Rectangle;

import org.example.Rewards.Reward;



public class DebrisManager {
    private ArrayList<Debris> debrisList;
    private Random random;
    private int amountOfDebris = 10;
    private Debris debris;

    private int mapWidth;
    private int mapHeight;
    private int cellSize;
    private ArrayList<Rectangle> walls;
    private ArrayList<Reward> rewards;

     /**
     * Constructor for the debris, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map 
     */
    public DebrisManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Reward> rewards) {
        debrisList = new ArrayList<>();
        this.random = new Random();
        this.mapWidth = mapWidth;
        this.mapHeight = mapHeight;
        this.cellSize = cellSize;
        this.walls = walls;
        this.rewards = rewards;
        spawnDebris(mapWidth, mapHeight);
    }

    // Code smell, function is too long, refractor qqqqqqqqqwwwwwwwwwwwwwwwwwww
    /**
     * Spawns 10 debris in the map randomly, also makes sures that the debris do not spawn on top of a wall or another debris or a reward
     * @param mapWidth given by the map class to set the width boundaries
     * @param mapHeight given by the map class to set the height boundaries
     */
    private void spawnDebris(int mapWidth, int mapHeight) {
        for (int i = 0; i < amountOfDebris; i++) {
            int x = randomX();
            int y = randomY();
            debris = new Debris(x, y, cellSize);
            boolean invalidPosition = false;

            /** Checks if the debris spawns on a wall */
            for (Rectangle wall : walls) {
                if (debris.getBounds().intersects(wall)) {
                    invalidPosition = true;
                    break;
                }
            } 

            /** Checks if the debris spawns on another debris */
            if (!invalidPosition) {
                for (Debris debri : debrisList) {
                    if (debris.getBounds().intersects(debri.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            /** Checks if the debris spawns on a reward */
            if (!invalidPosition) {
                for (Reward reward : rewards) {
                     if (debris.getBounds().intersects(reward.getBounds())) {
                        invalidPosition = true;
                        break;
                    }
                }
            }

            /** If the position is valid, add the debris to the list of debris */
            if (!invalidPosition) {
                debrisList.add(debris);
            } else {
                i--;
            }
        }
    }

        /**
     * Get the debris in the map in a ArrayList
     * @return ArrayList of debris in the map
     */
    public ArrayList<Debris> getDebris() {
        return debrisList;
    }

    /** @return the x-coordinate of a random position within the map boundaries and the cell size */
    private int randomX() {
        int cells = mapWidth / cellSize;
        return  random.nextInt(cells) * cellSize;
    }

    /** @return the y-coordinate of a random position within the map boundaries and the cell size */
    private int randomY() {
        int cells = mapHeight / cellSize;
        return  random.nextInt(cells) * cellSize;
    }
}