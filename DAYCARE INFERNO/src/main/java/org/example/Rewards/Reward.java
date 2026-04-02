package org.example.Rewards;

import java.awt.Graphics;
import java.awt.Rectangle;

import org.example.Visuals.Render;

/**
 * Reward system for the game in the map
*/
public class Reward {
    /** 
     * Rewards cayegory, either a kid or a belonging
     */
    public enum RewardType {
        KID,
        BELONGING
    }

    private int x;
    private int y;
    private int num;
    private RewardType type;
    private boolean collected;
    private int size;

    /***
     * Constructor for the reward in the map
     * @param x the x coordinate
     * @param y the y coordinate
     * @param type the type of the reward
     * @param size the size of the reward
     */
    public Reward(int x, int y, RewardType type, int size) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.collected = false;
        this.size = size; 
        this.num = (int)(Math.random()*3);
    }
    /** 
     * Collision bounds for the reward
     * @return rectangle representing the bounds of the reward
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size); // For now, rewards are 24x24, can adjust later if needed
    }

    /**
     * Draw the reward on the map
     * @param g the graphics object to draw on
     */
    public void draw(Graphics g) {
        //Graphics2D g2d = (Graphics2D) g;
        Render r = new Render();
        if (!collected) {
            if (type == RewardType.KID) {
                r.drawReward(g, x, y, RewardType.KID, num);
                //g.setColor(Color.PINK); // FOR NOW, KIDS ARE PINK REPLACE WITH ASSET LATER
            } else {
                r.drawReward(g, x, y, RewardType.BELONGING, num);
                //g.setColor(Color.YELLOW); // FOR NOW, BELONGINGS ARE YELLOW REPLACE WITH ASSET LATER
            }
            //g.fillRect(x, y, size, size);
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
     * @return x coordinate of the reward
     */
    public int getX() {
        return x;
    }

    /** 
     * @return y coordinate of the reward
     */
    public int getY() {
        return y;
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