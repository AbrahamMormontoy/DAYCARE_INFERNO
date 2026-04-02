package org.example.GameScreens;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;

import javax.swing.JPanel;

import org.example.Punishments.Debris;
import org.example.Entities.Enemy;
import org.example.Punishments.DebrisManager;
import org.example.GameState.GameStateSelector;
import org.example.GameState.ScoreSystem;
import org.example.GameState.Timer;
import org.example.Entities.MovingEntityDirection;
import org.example.Entities.Player;
import org.example.Visuals.Render;
import org.example.Rewards.Reward;
import org.example.Rewards.RewardManager;
import org.example.Visuals.RoomData;
import org.example.Entities.keyboardHandler;

public class Map extends JPanel {

    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;
    private static final int STEP = SQUARE_SIZE;
    private static final int PLAYER_WIDTH = 24;
    private static final int PLAYER_HEIGHT = 36;
    private static final int STUN_DURATION = 3;
    private final MapParameters mapParameters;


    /**
     * Constructor for the Map class.
     * Initializes the game components and starts the game loop.
     */
    public Map(GameStateSelector currentGameState) {

        mapParameters = new MapParameters(currentGameState);


        initializeEnemies();

        setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
        setFocusable(true);
        addKeyListener(new keyboardHandler(this, STEP));
    }

    public int StartGame() {
        mapParameters.gameState.setCurrentGameStateRunning();
        mapParameters.gameLoopTimer = new javax.swing.Timer(100, e -> {
            if (mapParameters.gameState.getCurrentGameState() == GameStateSelector.GameStates.GameRunning && !mapParameters.paused) {
                mapParameters.gameTimer.update();
                mapParameters.rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);
                updateEnemies();
                DebrisCollisions();
                RewardCollisions();
                loseGameScreen();
                winGameScreen();
            }

            if (mapParameters.gameState.getCurrentGameState() == GameStateSelector.GameStates.GameOver ||
                    mapParameters.gameState.getCurrentGameState() == GameStateSelector.GameStates.GameWon) {
                mapParameters.gameLoopTimer.stop();
            }

            repaint();
        });
        mapParameters.gameLoopTimer.start();
        return 0;
    }

    /**
     * Creates fire enemies on the map.
     */
    private void initializeEnemies() {
        mapParameters.enemies.add(new Enemy(SQUARE_SIZE * 10, SQUARE_SIZE * 10, STEP / 3, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        mapParameters.enemies.add(new Enemy(SQUARE_SIZE * 18, SQUARE_SIZE * 15, STEP / 3, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        mapParameters.enemies.add(new Enemy(SQUARE_SIZE * 30, SQUARE_SIZE * 8, STEP / 3, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        mapParameters.enemies.add(new Enemy(SQUARE_SIZE * 45, SQUARE_SIZE * 20, STEP / 3, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
    }

    /**
     * Paints all game elements.
     *
     * @param g the Graphics object used for drawing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        setBackground(new Color(207, 185, 151));

        Graphics2D g2d = (Graphics2D) g;
        Render r = new Render();


        // Draw rooms
        for (Rectangle room : mapParameters.roomData.getRooms()) {
            for (int x = room.x; x < room.x + room.width; x += SQUARE_SIZE) {
                for (int y = room.y; y < room.y + room.height; y += SQUARE_SIZE) {
                    r.drawFloor(g2d, x, y);
                }
            }
        }

        // Draw  walls
        for (Rectangle wall : mapParameters.roomData.getWalls()) {
            for (int x = wall.x; x < wall.x + wall.width; x += SQUARE_SIZE) {
                for (int y = wall.y; y < wall.y + wall.height; y += SQUARE_SIZE) {
                    r.drawWall(g2d, x, y);
                }
            }
        }

        // Draw rewards
        for (Reward reward : mapParameters.rewardManager.getRewards()) {
            if (!reward.isCollected()) {
                reward.draw(g2d);
            }
        }

        // Draw exit
        g2d.setColor(Color.ORANGE);
        g2d.fillRect(mapParameters.roomData.getExit().x, mapParameters.roomData.getExit().y, mapParameters.roomData.getExit().width, mapParameters.roomData.getExit().height);

        // Draw scoreboard
        g2d.setColor(Color.BLACK);
        g2d.fillRect(mapParameters.roomData.getScoreboard_zone().x, mapParameters.roomData.getScoreboard_zone().y, mapParameters.roomData.getScoreboard_zone().width, mapParameters.roomData.getScoreboard_zone().height);

        // Draw debris
        g2d.setColor(Color.GRAY);
        for (Debris debris : mapParameters.debrisList) {
            if (!debris.isHit()) {
                g2d.fill(debris.getBounds());
                //debris.draw(g2d);
            }
        }

        // Draw enemies
        for (Enemy enemy : mapParameters.enemies) {
            r.drawEnemy(g2d, enemy);
        }

        // Draw player
        r.drawPlayer(g2d, mapParameters.player.getX(), mapParameters.player.getY(), mapParameters.direction.getDirection());

        // Draw HUD
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Sans", Font.BOLD, 20));
        g2d.drawString("Time: " + mapParameters.gameTimer.getRemainingTime() + "s", 30, 704);
        g2d.drawString("Score: " + mapParameters.scoreSystem.getTotalScore(), 30, 750);
        g2d.drawString("Children Rescued: " + mapParameters.scoreSystem.getKidsRescued(), 414, 704);
        g2d.drawString("Belongings Collected: " + mapParameters.scoreSystem.getBelongingCollected(), 414, 750);

        if (mapParameters.stunned) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Sans", Font.BOLD, 30));
            g2d.drawString("Stunned", PANEL_SIZE / 2 - 70, PANEL_SIZE / 2);    
        }

        if (mapParameters.paused) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Sans", Font.BOLD, 30));
            g2d.drawString("Game Paused", PANEL_SIZE / 2 - 70, PANEL_SIZE / 2);
        }
    }

    /**
     * Moves the player based on keyboard input.
     *
     * @param x the x movement amount
     * @param y the y movement amount
     */
    public void movePlayer(int x, int y) {
        if (mapParameters.gameState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning || mapParameters.paused) {
            return;
        }

        if (mapParameters.gameTimer.elapsedActiveSeconds() < mapParameters.stunTime) {
            return;
        }

        int nextX = mapParameters.player.getX() + x;
        int nextY = mapParameters.player.getY() + y;

        Rectangle playerBoundsNext = new Rectangle(nextX, nextY, PLAYER_WIDTH, PLAYER_HEIGHT);

        for (Rectangle wall : mapParameters.roomData.getWalls()) {
            if (wall.intersects(playerBoundsNext)) {
                return;
            }
        }

        if (nextX < 0 || nextY < 0 || nextX + PLAYER_WIDTH > PANEL_SIZE || nextY + PLAYER_HEIGHT > PANEL_SIZE) {
            return;
        }

        mapParameters.player.setPosition(nextX, nextY);
        RewardCollisions();
        DebrisCollisions();
        if (mapParameters.scoreSystem.getTotalScore() < 0) {
            mapParameters.gameState.setCurrentGameState(GameStateSelector.GameStates.GameOver);
        }
        if (mapParameters.roomData.getExit().contains(mapParameters.player.getX(), mapParameters.player.getY())) {
            mapParameters.scoreSystem.checkWinning();
            winGameScreen();
        }
        repaint();
    }

    /**
     * Updates all enemies.
     */
    private void updateEnemies() {
    for (Enemy enemy : mapParameters.enemies) {
        enemy.update(mapParameters.player, mapParameters.gameState, mapParameters.roomData.getWalls());
    }
        if (mapParameters.stunned && mapParameters.gameTimer.elapsedActiveSeconds() >= mapParameters.stunTime) {
            mapParameters.stunned = false;
        }
        if (mapParameters.stunned && mapParameters.gameTimer.elapsedActiveSeconds() >= mapParameters.stunTime) {
            mapParameters.stunned = false;
        }
    }
    
    public void updateDirection(MovingEntityDirection.Direction d){
        mapParameters.direction.setDirection(d);
    }

    /**
     * Checks player collisions with debris.
     */
    public void DebrisCollisions() {
        Rectangle playerBounds = mapParameters.player.getBounds();
        ArrayList<Debris> debrisList = mapParameters.enemyManager.getDebris();

        for (Debris debris : debrisList) {
            if (!debris.isHit() && debris.getBounds().intersects(playerBounds)) {
                debris.setHit(true);
                mapParameters.player.hitDebris(mapParameters.scoreSystem);
                mapParameters.stunTime = mapParameters.gameTimer.elapsedActiveSeconds() + STUN_DURATION;
                mapParameters.stunned = true;
            }
        }
    }

    /**
     * Checks for collisions between the player and rewards.
     */
    public void RewardCollisions() {
        Rectangle playerBounds = mapParameters.player.getBounds();
        ArrayList<Reward> rewards = mapParameters.rewardManager.getRewards();

        for (Reward reward : rewards) {
            if (!reward.isCollected() && reward.getBounds().intersects(playerBounds)) {
                reward.setCollected(true);

                if (reward.getType() == Reward.RewardType.KID) {
                    mapParameters.player.collectChild(mapParameters.scoreSystem);
                } else if (reward.getType() == Reward.RewardType.BELONGING) {
                    mapParameters.player.collectBelonging(mapParameters.scoreSystem);
                }
            }
        }

        winGameScreen();
    }

    /**
     * Displays the win screen if the game is won.
     */
    public boolean winGameScreen() {
        return mapParameters.gameState.getCurrentGameState() == GameStateSelector.GameStates.GameWon;
    }

    /**
     * Displays the loss screen if the game is over.
     */
    public boolean loseGameScreen() {
        return mapParameters.gameState.getCurrentGameState() == GameStateSelector.GameStates.GameOver;
    }

    /**
     * Toggles the pause state of the game.
     */
    public void togglePause() {
        if (mapParameters.gameState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning) {
            return;
        }

        mapParameters.paused = !mapParameters.paused;
        if (mapParameters.paused) {
            mapParameters.gameTimer.pause();
        } else {
            mapParameters.gameTimer.resume();
        }
        repaint();
    }
}
