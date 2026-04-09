package org.example.GameScreens;

import org.example.MovingEntities.Enemy;
import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Rewards.Reward;
import org.example.Visuals.Render;

import java.awt.*;
import java.io.Serializable;

/**
 * Class that handles all the drawing for the game, including the rooms, walls, enemies, rewards, debris, and HUD text
 */
public class Painter implements Serializable {

    private final Map map;

    /**
     * Basic constructor
     * @param map the currently in-use map
     */
    public Painter(Map map) {
        this.map = map;
    }

    /**
     * Draws all the HUD text for the key variables
     * @param g2d graphics engine
     */
    void drawHUD(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Sans", Font.BOLD, 20));
        g2d.drawString("Time: " + map.getMapParameters().gameTimer.getRemainingTime() + "s", 30, 704);
        g2d.drawString("Score: " + map.getMapParameters().scoreSystem.getTotalScore(), 30, 750);
        g2d.drawString("Children Rescued: " + map.getMapParameters().scoreSystem.getKidsRescued(), 414, 704);
        g2d.drawString("Belongings Collected: " + map.getMapParameters().scoreSystem.getBelongingCollected(), 414, 750);
    }

    /**
     * Renders and draws all enemies
     * @param r
     * @param g2d
     */
    void drawEnemies(Render r, Graphics2D g2d) {
        for (Enemy enemy : map.getMapParameters().enemies) {
            r.drawEnemy(g2d, enemy);
        }
    }

    /**
     * Renders and draws all debris
     * @param g2d
     */
    void drawDebris(Graphics2D g2d) {
        for (Debris debris : map.getMapParameters().debrisList) {
            if (!debris.isHit()) {
                debris.draw(g2d);
            }
        }
    }

    /**
     * Draws a generic rectangle in some color
     * @param g2d
     * @param color chosen color
     * @param roomData primitive map data
     */
    void drawRectangle(Graphics2D g2d, Color color, Rectangle roomData) {
        g2d.setColor(color);
        g2d.fillRect(roomData.x, roomData.y, roomData.width, roomData.height);
    }

    /**
     * Draws all currently active rewards
     * @param g2d
     */
    void drawRewards(Graphics2D g2d) {
        for (Reward reward : map.getMapParameters().rewardManager.getRewards()) {
            if (!reward.isCollected()) {
                reward.draw(g2d);
            }
        }
    }

    /**
     * Renders and draws all walls
     * @param r
     * @param g2d
     */
    void drawWalls(Render r, Graphics2D g2d) {
        for (Rectangle wall : map.getMapParameters().roomData.getWalls()) {
            for (int x = wall.x; x < wall.x + wall.width; x += Map.SQUARE_SIZE) {
                for (int y = wall.y; y < wall.y + wall.height; y += Map.SQUARE_SIZE) {
                    r.drawWall(g2d, x, y);
                }
            }
        }
    }

    /**
     * Renders and draws all rooms
     * @param r
     * @param g2d
     */
    void drawRooms(Render r, Graphics2D g2d) {
        for (Rectangle room : map.getMapParameters().roomData.getRooms()) {
            for (int x = room.x; x < room.x + room.width; x += Map.SQUARE_SIZE) {
                for (int y = room.y; y < room.y + room.height; y += Map.SQUARE_SIZE) {
                    r.drawFloor(g2d, x, y);
                }
            }
        }
    }
}