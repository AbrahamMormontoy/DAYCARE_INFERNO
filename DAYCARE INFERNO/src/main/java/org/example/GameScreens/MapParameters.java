package org.example.GameScreens;

import org.example.GameState.GameStateSelector;
import org.example.GameState.ScoreSystem;
import org.example.GameState.Timer;
import org.example.MovingEntities.Enemy;
import org.example.MovingEntities.MovingEntityDirection;
import org.example.MovingEntities.Player;
import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Punishments.DebrisManager;
import org.example.StationaryEntities.Rewards.RewardManager;
import org.example.Visuals.RoomData;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Class that stores all the parameters for the map, including the player, enemies, debris, rewards, rooms, walls, score system, and timer
 */
public class MapParameters implements Serializable {

    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;

    RoomData roomData;
    DebrisManager enemyManager;
    Player player;
    MovingEntityDirection direction = new MovingEntityDirection();
    RewardManager rewardManager;
    GameStateSelector gameState;
    ScoreSystem scoreSystem;
    Timer gameTimer;
    boolean paused = false;
    boolean stunned = false;
    long stunTime = 0;
    javax.swing.Timer gameLoopTimer;
    ArrayList<Enemy> enemies;
    ArrayList<Debris> debrisList;

    /**
     * Stores all the basic data needed by the Map.java class
     * @param currentGameState the game state selector to manage the game states and transitions
     */
    public MapParameters(GameStateSelector currentGameState) {

        this.roomData = new RoomData(PANEL_SIZE);

        this.player = new Player(SQUARE_SIZE * 55, SQUARE_SIZE * 14, 24, 36);

        this.enemies = new ArrayList<>();
        this.debrisList = new ArrayList<>();

        this.rewardManager = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, this.roomData.getWalls(), this.debrisList);
        this.enemyManager = new DebrisManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE, this.roomData.getWalls(), this.rewardManager.getRewards());

        this.debrisList = this.enemyManager.getDebris();

        this.gameState = currentGameState;
        this.scoreSystem = new ScoreSystem(this.gameState);
        this.gameTimer = new Timer(this.gameState);

    }
}