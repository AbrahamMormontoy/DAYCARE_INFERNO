package org.example.Visuals;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

import org.example.MovingEntities.Enemy;
import org.example.MovingEntities.MovingEntityDirection.Direction;
import org.example.StationaryEntities.Rewards.Reward;

/**
 * Render class loads and draws images on map during gameplay
 */
public class Render extends JFrame {
    private BufferedImage playerFront;
    private BufferedImage playerBack;
    private BufferedImage playerLeft;
    private BufferedImage playerRight;

    private BufferedImage enemyFront;
    private BufferedImage enemyBack;
    private BufferedImage enemyLeft;
    private BufferedImage enemyRight;

    private BufferedImage floor;
    private BufferedImage wall;
    private BufferedImage debris;

    private ArrayList<BufferedImage> children = new ArrayList<>();
    private ArrayList<BufferedImage> belonging = new ArrayList<>();

    /**
     * constructor loads all sprite images when called by using the loadSprites method
     */
    public Render(){
        loadSprites();
    }

    /**
     * method loads all necessary images for gameplay by using loadImg method
     */
    public void loadSprites(){
        floor = loadImg("assets/Floor.png");
        wall = loadImg("assets/Wall.png");
        debris = loadImg("assets/debris.png");

        playerFront = loadImg("assets/DWFront.png");
        playerBack = loadImg("assets/DWBack.png");
        playerLeft = loadImg("assets/DWLeft.png");
        playerRight = loadImg("assets/DWRight.png");

        enemyFront = loadImg("assets/FireFront.png");
        enemyBack = loadImg("assets/FireBack.png");
        enemyLeft = loadImg("assets/FireLeft.png");
        enemyRight = loadImg("assets/FireRight.png");

        for(int i = 0; i < 3; i++){
            children.add(loadImg("assets/Child" + (i+1) + ".png"));
        }
        for(int i = 0; i < 3; i++){
            belonging.add(loadImg("assets/Belonging" + (i+1) + ".png"));
        }
    }

    /**
     * creates a BufferedImage and attaches an image file 
     * 
     * @param s file path to image as a string
     * @return the BufferedImage with the image specified by the string
     */
    public BufferedImage loadImg(String s){

        BufferedImage img = null;
        try {
            img = ImageIO.read(new File(s));
        } catch (IOException e) {
        }
    return img;
    }

    /**
     * draws floor 
     * 
     * @param g graphics2d object
     * @param x x-coordinate of the floor piece
     * @param y y-coordinate of the floor piece
     */
    public void drawFloor(Graphics2D g, int x, int y){
        g.drawImage(floor,x,y,12,12,null);
    }

    /**
     * draws wall
     * 
     * @param g graphics2d object
     * @param x x-coordinate of the wall piece
     * @param y y-coordinate of the wall piece
     */
    public void drawWall(Graphics2D g, int x, int y){
        g.drawImage(wall,x,y,12,12,null);
    }

    /**
     * draws debris
     * 
     * @param g graphics2d object
     * @param x x-coordinate of the debris piece
     * @param y y-coordinate of the debris piece
     */
    public void drawDebris(Graphics2D g, int x, int y){
        g.drawImage(debris,x,y,12,12,null);
    }

    // Refractor this function to make it smaller
    /**
     * draws Player 
     * 
     * @param g graphics2d object
     * @param x x-coordinate of the player
     * @param y y-coordinate of the player
     * @param d direction player is facing
     */
    public void drawPlayer(Graphics2D g, int x, int y, Direction d){

        switch (d){
            case Direction.Up: g.drawImage(playerBack,x,y,24,36,null);
            break;
            case Direction.Left: g.drawImage(playerLeft,x,y,24,36,null);
            break;
            case Direction.Right: g.drawImage(playerRight,x,y,24,36,null);
            break;
            default: g.drawImage(playerFront,x,y,24,36,null);
            break;
        }
    }

    /**
     * draws Enemy
     * 
     * @param g graphics2d object
     * @param enemy the enemy to be drawn for directions
     */
    public void drawEnemy(Graphics2D g, Enemy enemy){
        switch (enemy.getCurrentDirection()){
            case Direction.Up: g.drawImage(enemyBack,enemy.getX(),enemy.getY(),24,24,null);
            break;
            case Direction.Left: g.drawImage(enemyLeft,enemy.getX(),enemy.getY(),24,24,null);
            break;
            case Direction.Right: g.drawImage(enemyRight,enemy.getX(),enemy.getY(),24,24,null);
            break;
            default: g.drawImage(enemyFront,enemy.getX(),enemy.getY(),24,24,null);
            break;
        }
    }

    /**
     * draws Rewards
     * 
     * @param g graphics object
     * @param x x-coordinate of the reward
     * @param y y-coordinate of the reward
     * @param reward type of reward
     * @param i number value from 0-2 to choose a png
     */
    public void drawReward(Graphics g, int x, int y, Reward.RewardType reward, int i){
        if(i > 2 || i < 0){
            return;
        }
            if(reward == Reward.RewardType.KID){
                g.drawImage(children.get(i),x,y,24,24,null);
            }else if(reward == Reward.RewardType.BELONGING){
                g.drawImage(belonging.get(i),x,y,24,24,null);
            } 
        
        

    }

}