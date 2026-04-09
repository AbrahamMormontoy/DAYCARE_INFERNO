package org.example.StationaryEntities.Punishments;
import java.util.ArrayList;
import java.util.Random;

import org.example.StationaryEntities.Rewards.Reward;
import org.example.StationaryEntities.StationaryEntityManager;

import java.awt.Rectangle;

/**
 * Class that manages the debris, a punishment in the game that blocks the player and must be avoided
 */
public class DebrisManager extends StationaryEntityManager {
    private ArrayList<Debris> debrisList;
    private int amountOfDebris = 10;
    private Debris debris;

    private ArrayList<Reward> rewards;

     /**
     * Constructor for the debris, storage and spawning system included
     * @param mapWidth the width of the map to spawn the rewards
     * @param mapHeight the height of the map to spawn the rewards
     * @param cellSize the size of each cell in the grid
     * @param walls the list of walls in the map 
     * @param rewards the list of rewards in the map
     */
    public DebrisManager(int mapWidth, int mapHeight, int cellSize, ArrayList<Rectangle> walls, ArrayList<Reward> rewards) {
        super(mapWidth, mapHeight, cellSize, walls);
        debrisList = new ArrayList<>();
        this.random = new Random();
        this.rewards = rewards;
        spawnDebris();
    }

    /**
     * Spawns 10 debris in the map randomly checking for valid spawn positions
     */
    private void spawnDebris() {
        for (int i = 0; i < amountOfDebris; i++) {
            debris = new Debris(randomX(), randomY(), cellSize);
            if (isValidPosition(debris)) {
                debrisList.add(debris);  
            } else {
                i--; 
            }
        }
    }

    /**
     * Checks if the debris spawns on top of a wall, reward or debris
     * @param debris the debris to check the position of
     * @return true if the spawn position is valid and false if their is an intersection
     */
    private boolean isValidPosition(Debris debris) {
        Rectangle boundDebris = debris.getBounds();
        return !intersections(boundDebris, walls) && 
        !intersections(boundDebris, rewards) && 
        !intersections(boundDebris, debrisList);
    }

    /**
     * Get the debris in the map in a ArrayList
     * @return ArrayList of debris in the map
     */
    public ArrayList<Debris> getDebris() {
        return debrisList;
    }
}