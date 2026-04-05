package org.example.GameScreens;

import org.example.MovingEntities.Enemy;
import org.example.StationaryEntities.Punishments.Debris;
import org.example.StationaryEntities.Rewards.Reward;
import org.example.Visuals.Render;

import java.awt.*;
import java.io.Serializable;

public class Painter implements Serializable {

    private final Map map;

    public Painter(Map map) {
        this.map = map;
    }

    void drawHUD(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Sans", Font.BOLD, 20));
        g2d.drawString("Time: " + map.getMapParameters().gameTimer.getRemainingTime() + "s", 30, 704);
        g2d.drawString("Score: " + map.getMapParameters().scoreSystem.getTotalScore(), 30, 750);
        g2d.drawString("Children Rescued: " + map.getMapParameters().scoreSystem.getKidsRescued(), 414, 704);
        g2d.drawString("Belongings Collected: " + map.getMapParameters().scoreSystem.getBelongingCollected(), 414, 750);
    }

    void drawEnemies(Render r, Graphics2D g2d) {
        for (Enemy enemy : map.getMapParameters().enemies) {
            r.drawEnemy(g2d, enemy);
        }
    }

    void drawDebris(Graphics2D g2d) {
        g2d.setColor(Color.GRAY);
        for (Debris debris : map.getMapParameters().debrisList) {
            if (!debris.isHit()) {
                g2d.fill(debris.getBounds());
            }
        }
    }

    void drawRectangle(Graphics2D g2d, Color orange, Rectangle roomData) {
        g2d.setColor(orange);
        g2d.fillRect(roomData.x, roomData.y, roomData.width, roomData.height);
    }

    void drawRewards(Graphics2D g2d) {
        for (Reward reward : map.getMapParameters().rewardManager.getRewards()) {
            if (!reward.isCollected()) {
                reward.draw(g2d);
            }
        }
    }

    void drawWalls(Render r, Graphics2D g2d) {
        for (Rectangle wall : map.getMapParameters().roomData.getWalls()) {
            for (int x = wall.x; x < wall.x + wall.width; x += Map.SQUARE_SIZE) {
                for (int y = wall.y; y < wall.y + wall.height; y += Map.SQUARE_SIZE) {
                    r.drawWall(g2d, x, y);
                }
            }
        }
    }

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