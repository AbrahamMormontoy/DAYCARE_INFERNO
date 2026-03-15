package org.example;

import javax.swing.*;

import org.example.GameState.ScoreSystem;
import org.example.Rewards.Reward;
import org.example.Rewards.RewardManager;
import org.example.keyboardHandler;
import org.example.GameState.GameStateSelector;
import org.example.GameState.Timer;

import java.awt.*;
import java.util.ArrayList;

public class Map extends JPanel {

    private static final int PANEL_SIZE = 800;
    private static final int GRID_SIZE = 64;
    private static final int SQUARE_SIZE = PANEL_SIZE / GRID_SIZE;
    private static final int STEP = SQUARE_SIZE;
    private static final int PLAYER_WIDTH = SQUARE_SIZE;
    private static final int PLAYER_HEIGHT = SQUARE_SIZE;

    private RoomData roomData;
    private Player player;
    private RewardManager rewardManager;
    private GameStateSelector gameState;
    private ScoreSystem scoreSystem;
    private Timer gameTimer;
    private boolean paused = false;


    /**
     * Constructor for the Map class. Initializes the game components, sets up the game state, and starts the game loop.
     */
    public Map() {
        roomData = new RoomData(PANEL_SIZE);
        player = new Player(SQUARE_SIZE * 2, SQUARE_SIZE * 2);
        rewardManager = new RewardManager(PANEL_SIZE, PANEL_SIZE, SQUARE_SIZE, roomData.getWalls());
        gameState = new GameStateSelector();
        scoreSystem = new ScoreSystem(gameState);
        gameTimer = new Timer(gameState);
        
        /** Sets the dimensions of the panel, the focus of the panel and the key listener */
        setPreferredSize(new Dimension(PANEL_SIZE, PANEL_SIZE));
        setFocusable(true);
        addKeyListener(new keyboardHandler(this, STEP));

        gameState.setCurrentGameStateRunning();

        /**
         * This updates the game state, time, reward collisions and checks for win and lose every 100 milliseconds
         */
        new javax.swing.Timer(100, e -> {
            if (gameState.getCurrentGameState() == GameStateSelector.GameStates.GameRunning && !paused) {
                gameTimer.update();
                rewardManager.belongingInterval(PANEL_SIZE, PANEL_SIZE);
                RewardCollisions();
                loseGameScreen();
                winGameScreen();
            }
            repaint();
        }).start();
    }
 
    /**
     * Paint component to draw the game elements on the panel: rewards, player, walls, time and score (at this point)
     * @param g the Graphics object used for drawing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        /*int width = getWidth();
        int height = getHeight();
        int sqHeight = height / 64;
        int sqWidth = width / 64;

        super.paintComponent(g);
        RoomData room = new RoomData(width);*/

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.BLACK);
        for  (int i = 1; i <= GRID_SIZE; i++) {
            g2d.drawLine(0, i * SQUARE_SIZE, PANEL_SIZE, i * SQUARE_SIZE);
            g2d.drawLine(i * SQUARE_SIZE, 0, i * SQUARE_SIZE, PANEL_SIZE);
        }

        for (Rectangle wall : roomData.getWalls()) {
            g2d.fill(wall);
        }

        for (Reward reward : rewardManager.getRewards()) {
            if (!reward.isCollected()) {
                reward.draw(g2d);
            }
        }

        // Draw player
        g2d.setColor(Color.BLUE);
        g2d.fillRect(player.getX(), player.getY(), PLAYER_WIDTH, PLAYER_HEIGHT);

        // Draw time and score
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Sans", Font.BOLD, 18));
        g2d.drawString("Time: " + gameTimer.getRemainingTime() + "s", 30, 600);
        g2d.drawString("Score " + scoreSystem.getTotalScore(), 30, 650);
        g2d.drawString("Children Rescued " + scoreSystem.getKidsRescued(), 30, 700);
        g2d.drawString("Belongings Collected " + scoreSystem.getBelongingCollected(), 30, 750);
        
        // Draw pause message
        if (paused) {
            g2d.setFont(new Font("Sans", Font.BOLD, 18));
            g2d.drawString("Game Paused", PANEL_SIZE / 2 - 50, PANEL_SIZE / 2);
        }
    }

    /**
     * Method to move the player using the keyboard input and x and y values in the panel. This checks for collision with walls and the height and width limits
     * @param x the x value to move the player
     * @param y the y value to move the player
     */
    public void movePlayer(int x, int y) {
        if (gameState.getCurrentGameState() != GameStateSelector.GameStates.GameRunning || paused) {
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

        if (nextX < 0 || nextY < 0 || nextX + PLAYER_WIDTH > PANEL_SIZE || nextY + PLAYER_HEIGHT > PANEL_SIZE) return;

        player.setPosition(nextX, nextY);
        RewardCollisions();
        repaint();
    }


    /**
    * Checks for collisions between the player and rewards.
    * If a collision is detected reward is marked as collected and it checks the type of reward
    */
    public void RewardCollisions() {
        Rectangle playerBounds = player.getBounds();
        ArrayList<Reward> rewards = rewardManager.getRewards();

        for (Reward reward : rewards) {
            if (!reward.isCollected() && reward.getBounds().intersects(playerBounds)) {
                reward.setCollected(true);
                if (reward.getType() == Reward.RewardType.KID) {
                    scoreSystem.rewardForKid();
                } else if (reward.getType() == Reward.RewardType.BELONGING) {
                    scoreSystem.rewardForBelonging();
                }
            }
        }
        winGameScreen();
    }

    /**
     * Checks if the game state is Game Won and displays a message using JOptionPane
     */
    public void winGameScreen() {
        if (gameState.getCurrentGameState() == GameStateSelector.GameStates.GameWon) {
            JOptionPane.showMessageDialog(this, "Won Game");
            System.exit(0);
        }
    }

    /**
     * Checks if the game state is Game Over and displays a message using JOptionPane
     */
    public void loseGameScreen() {
        if (gameState.getCurrentGameState() == GameStateSelector.GameStates.GameOver) {
            JOptionPane.showMessageDialog(this, "Lose Game");
            System.exit(0);
        }
    }

    /**
     * Toggles the pause state of the game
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
