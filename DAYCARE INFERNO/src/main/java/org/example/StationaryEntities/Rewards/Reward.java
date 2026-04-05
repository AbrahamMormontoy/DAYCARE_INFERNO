package org.example.StationaryEntities.Rewards;

import java.awt.Graphics;
import java.awt.Rectangle;

import org.example.StationaryEntities.StationaryEntity;
import org.example.Visuals.Render;

/**
 * Reward system for the game in the map
*/
public class Reward extends StationaryEntity{
    /** 
     * Rewards category, either a kid or a belonging
     */
    public enum RewardType {
        KID,
        BELONGING
    }

    private final int num;
    private final RewardType type;
    private boolean collected;

    /***
     * Constructor for the reward in the map
     * @param x the x coordinate
     * @param y the y coordinate
     * @param type the type of the reward
     * @param size the size of the reward
     */
    public Reward(int x, int y, RewardType type, int size) {
        super(x, y, size);
        this.type = type;
        this.collected = false;
        this.num = (int)(Math.random()*3);
    }
    
    /** 
     * Collision bounds for the reward
     * @return rectangle representing the bounds of the reward
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    /**
     * Draw the reward on the map
     * @param g the graphics object to draw on
     */
    public void draw(Graphics g) {
        Render r = new Render();
        if (!collected) {
            if (type == RewardType.KID) {
                r.drawReward(g, x, y, RewardType.KID, num);
            } else {
                r.drawReward(g, x, y, RewardType.BELONGING, num);
            }
        }
    }

    /**
     * set the reward as collected or not
     * @param collected true or false if collected or not
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    /** 
     * @return the type of the reward
     */
    public RewardType getType() {
        return type;
    }

    /** 
     * @return if reward was collected or not
     */
    public boolean isCollected() {
        return collected;
    }
}