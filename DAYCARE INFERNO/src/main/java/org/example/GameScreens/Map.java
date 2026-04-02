package org.example.GameScreens;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.ArrayList;

import javax.swing.JPanel;

import org.example.Debris;
import org.example.Enemy;
import org.example.EnemyManager;
import org.example.GameState.GameStateSelector;
import org.example.GameState.ScoreSystem;
import org.example.GameState.Timer;
import org.example.MovingEntityDirection;
import org.example.Player;
import org.example.Render;
import org.example.Rewards.Reward;
import org.example.Rewards.RewardManager;
import org.example.RoomData;
import org.example.keyboardHandler;

public class Map extends JPanel {

    private static final int PANEL_SIZE = 768;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;
    private static final int STEP = SQUARE_SIZE;
    private static final int PLAYER_WIDTH = 24;
    private static final int PLAYER_HEIGHT = 36;
    private static final int STUN_DURATION = 3;


    private RoomData roomData;
    private EnemyManager enemyManager;
    private Player player;
    private MovingEntityDirection direction = new MovingEntityDirection();
    private RewardManager rewardManager;
    private GameStateSelector gameState;
    private ScoreSystem scoreSystem;
    private Timer gameTimer;
    private boolean paused = false;
    private boolean stunned = false;
    private long stunTime = 0;
    private javax.swing.Timer gameLoopTimer;

    private ArrayList<Enemy> enemies;
    private ArrayList<Debris> debrisList;

    /**
     * Constructor for the Map class.
     * Initializes the game components and starts the game loop.
     */
    public Map(GameStateSelector currentGameState) {
        roomData = new RoomData(PANEL_SIZE);

        player = new Player(SQUARE_SIZE * 55, SQUARE_SIZE * 14, 24, 36);
        
        enemies = new ArrayList<>();
        debrisList = new ArrayList<>();

        rewardManager = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE * 2, roomData.getWalls(), debrisList);
        enemyManager = new EnemyManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE, roomData.getWalls(), rewardManager.getRewards());

        debrisList = enemyManager.getDebris();
        
        gameState = currentGameState;
        scoreSystem = new ScoreSystem(gameState);
        gameTimer = new Timer(gameState);


        initializeEnemies();

        setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
        setFocusable(true);
        addKeyListener(new keyboardHandler(this, STEP));
    }

    public int StartGame() {
        gameState.setCurrentGameStateRunning();
        gameLoopTimer = new javax.swing.Timer(100, e -> {
            if (gameState.getCurrentGameState() == GameStateSelector.GameStates.GameRunning && !paused) {
                gameTimer.update();
                rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);
                updateEnemies();
                DebrisCollisions();
                RewardCollisions();
                loseGameScreen();
                winGameScreen();
            }

            if (gameState.getCurrentGameState() == GameStateSelector.GameStates.GameOver ||
                    gameState.getCurrentGameState() == GameStateSelector.GameStates.GameWon) {
                gameLoopTimer.stop();
            }

            repaint();
        });
        gameLoopTimer.start();
        return 0;
    }

    /**
     * Creates fire enemies on the map.
     */
    private void initializeEnemies() {
        enemies.add(new Enemy(SQUARE_SIZE * 10, SQUARE_SIZE * 10, STEP / 4, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        enemies.add(new Enemy(SQUARE_SIZE * 18, SQUARE_SIZE * 15, STEP / 4, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        enemies.add(new Enemy(SQUARE_SIZE * 30, SQUARE_SIZE * 8, STEP / 4, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
        enemies.add(new Enemy(SQUARE_SIZE * 45, SQUARE_SIZE * 20, STEP / 4, SQUARE_SIZE * 2, SQUARE_SIZE * 2));
    }

    /**
     * Paints all game elements.
     *
     * @param g the Graphics object used for drawing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        Render r = new Render();

        // DRAW GRID - for testing only
        /*
        g2d.setColor(Color.BLACK);
        for (int i = 1; i <= GRID_SIZE; i++) {
            g2d.drawLine(0, i * SQUARE_SIZE, PANEL_SIZE, i * SQUARE_SIZE);
            g2d.drawLine(i * SQUARE_SIZE, 0, i * SQUARE_SIZE, PANEL_SIZE);
        }*/

        // Draw walls
        g2d.setColor(Color.BLACK);
        for (Rectangle wall : roomData.getWalls()) {
            g2d.fill(wall);
        }

        // Draw rooms
        Color brown = new Color(150, 75, 0);
        float alpha = 0.5f; // 50% opacity
        AlphaComposite ac = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha);
        g2d.setComposite(ac);
        g2d.setColor(brown);
        for (Rectangle room : roomData.getRooms()) {
            g2d.fill(room);
        }
        g2d.setComposite(AlphaComposite.SrcOver);

        // Draw rewards
        for (Reward reward : rewardManager.getRewards()) {
            if (!reward.isCollected()) {
                reward.draw(g2d);
            }
        }



        // Draw exit
        g2d.setColor(Color.ORANGE);
        g2d.fillRect(roomData.getExit().x, roomData.getExit().y, roomData.getExit().width, roomData.getExit().height);

        // Draw debris
        g2d.setColor(Color.GRAY);
        for (Debris debris : debrisList) {
            if (!debris.isHit()) {
                g2d.fillRect(debris.getX(), debris.getY(), SQUARE_SIZE, SQUARE_SIZE);
            }
        }

        // Draw enemies
        //g2d.setColor(Color.RED);
        for (Enemy enemy : enemies) {
            r.drawEnemy(g2d, enemy);
            //g2d.fillRect(enemy.getX(), enemy.getY(), enemy.getSize(), enemy.getSize());
        }

        // Draw player
        r.drawPlayer(g2d, player.getX(), player.getY(), direction.getDirection());
        //g2d.setColor(Color.BLUE);
        //g2d.fillRect(player.getX(), player.getY(), PLAYER_WIDTH, PLAYER_HEIGHT);

        // Draw HUD
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Sans", Font.BOLD, 18));
        g2d.drawString("Time: " + gameTimer.getRemainingTime() + "s", 30, 700);
        g2d.drawString("Score: " + scoreSystem.getTotalScore(), 30, 750);
        g2d.drawString("Children Rescued: " + scoreSystem.getKidsRescued(), 414, 700);
        g2d.drawString("Belongings Collected: " + scoreSystem.getBelongingCollected(), 414, 750);

        if (stunned) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Sans", Font.BOLD, 24));
            g2d.drawString("Stunned", PANEL_SIZE / 2 - 70, PANEL_SIZE / 2);    
        }

        if (paused) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Sans", Font.BOLD, 24));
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
        if (gameState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning || paused) {
            return;
        }

        if (gameTimer.elapsedActiveSeconds() < stunTime) {
            return;
        }

        int nextX = player.getX() + x;
        int nextY = player.getY() + y;

        Rectangle playerBoundsNext = new Rectangle(nextX, nextY, PLAYER_WIDTH, PLAYER_HEIGHT);

        for (Rectangle wall : roomData.getWalls()) {
            if (wall.intersects(playerBoundsNext)) {
                return;
            }
        }

        if (nextX < 0 || nextY < 0 || nextX + PLAYER_WIDTH > PANEL_SIZE || nextY + PLAYER_HEIGHT > PANEL_SIZE) {
            return;
        }

        player.setPosition(nextX, nextY);
        RewardCollisions();
        DebrisCollisions();
        if (scoreSystem.getTotalScore() < 0) {
            gameState.setCurrentGameState(GameStateSelector.GameStates.GameOver);
        }
        if (roomData.getExit().contains(player.getX(), player.getY())) {
            scoreSystem.checkWinning();
            winGameScreen();
        }
        repaint();
    }

    /**
     * Updates all enemies.
     */
    private void updateEnemies() {
    for (Enemy enemy : enemies) {
        enemy.update(player, gameState, roomData.getWalls());
    }
        if (stunned && gameTimer.elapsedActiveSeconds() >= stunTime) {
            stunned = false;
        }
        if (stunned && gameTimer.elapsedActiveSeconds() >= stunTime) {
            stunned = false;
        }
    }
    
    public void updateDirection(MovingEntityDirection.Direction d){
        direction.setDirection(d);
    }

    /**
     * Checks player collisions with debris.
     */
    public void DebrisCollisions() {
        Rectangle playerBounds = player.getBounds();
        ArrayList<Debris> debrisList = enemyManager.getDebris();

        for (Debris debris : debrisList) {
            if (!debris.isHit() && debris.getBounds().intersects(playerBounds)) {
                debris.setHit(true);
                player.hitDebris(scoreSystem);
                stunTime = gameTimer.elapsedActiveSeconds() + STUN_DURATION;
                stunned = true;
            }
        }
    }

    /**
     * Checks for collisions between the player and rewards.
     */
    public void RewardCollisions() {
        Rectangle playerBounds = player.getBounds();
        ArrayList<Reward> rewards = rewardManager.getRewards();

        for (Reward reward : rewards) {
            if (!reward.isCollected() && reward.getBounds().intersects(playerBounds)) {
                reward.setCollected(true);

                if (reward.getType() == Reward.RewardType.KID) {
                    player.collectChild(scoreSystem);
                } else if (reward.getType() == Reward.RewardType.BELONGING) {
                    player.collectBelonging(scoreSystem);
                }
            }
        }

        winGameScreen();
    }

    /**
     * Displays the win screen if the game is won.
     */
    public boolean winGameScreen() {
        return gameState.getCurrentGameState() == GameStateSelector.GameStates.GameWon;
    }

    /**
     * Displays the loss screen if the game is over.
     */
    public boolean loseGameScreen() {
        return gameState.getCurrentGameState() == GameStateSelector.GameStates.GameOver;
    }

    /**
     * Toggles the pause state of the game.
     */
    public void togglePause() {
        if (gameState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning) {
            return;
        }

        paused = !paused;
        if (paused) {
            gameTimer.pause();
        } else {
            gameTimer.resume();
        }
        repaint();
    }
}
