package org.example;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.awt.Graphics;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Render extends JFrame {
    private BufferedImage playerFront;
    private BufferedImage playerBack;
    private BufferedImage playerLeft;
    private BufferedImage playerRight;

    private BufferedImage enemyFront;
    private BufferedImage enemyBack;
    private BufferedImage enemyLeft;
    private BufferedImage enemyRight;

    public Render(){
    }

    public void loadSprites(){
        playerFront = loadImg("assets/DWSpriteSheet.png");
        //playerFront = cropImg("/assets/DWSpriteSheet.png",0,0,49,58);
    }

    public BufferedImage cropImg(String s, int x, int y, int w, int h){
        BufferedImage img = loadImg(s);
        BufferedImage cImg = null;

        cImg = img.getSubimage(x, y, w, h);

        return cImg;
    }
    public BufferedImage loadImg(String s){

        BufferedImage img = null;
        try {
            img = ImageIO.read(new File(s));
        } catch (IOException e) {
        }
    return img;
    }

    public void drawPlayer(Graphics g){
        g.drawImage(playerFront,0,0,50,50,null);
    }

}