package org.example;

import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

import java.util.ArrayList;

import org.example.Rewards.Reward;

public class Render extends JFrame {
    private BufferedImage playerFront;
    private BufferedImage playerBack;
    private BufferedImage playerLeft;
    private BufferedImage playerRight;

    private BufferedImage enemyFront;
    private BufferedImage enemyBack;
    private BufferedImage enemyLeft;
    private BufferedImage enemyRight;

    private ArrayList<BufferedImage> children = new ArrayList<>();
    private ArrayList<BufferedImage> belonging = new ArrayList<>();

    public Render(){
        loadSprites();
    }

    public void loadSprites(){
        playerFront = loadImg("assets/DWFront.png");

        enemyFront = loadImg("assets/FireFront.png");

        for(int i = 0; i < 3; i++){
            children.add(loadImg("assets/Child" + (i+1) + ".png"));
        }
        for(int i = 0; i < 3; i++){
            belonging.add(loadImg("assets/Belonging" + (i+1) + ".png"));
        }
    }

    public BufferedImage loadImg(String s){

        BufferedImage img = null;
        try {
            img = ImageIO.read(new File(s));
        } catch (IOException e) {
        }
    return img;
    }

    public void drawPlayer(Graphics2D g, int x, int y){
        g.drawImage(playerFront,x,y,12,12,null);
    }

    public void drawEnemy(Graphics2D g, int x, int y){
        g.drawImage(enemyFront,x,y,12,12,null);
    }

    public void drawReward(Graphics g, int x, int y, Reward.RewardType reward, int i){
        if(reward == Reward.RewardType.KID){
            g.drawImage(children.get(i),x,y,12,12,null);
        }else if(reward == Reward.RewardType.BELONGING){
            g.drawImage(belonging.get(i),x,y,12,12,null);
        }

    }

}