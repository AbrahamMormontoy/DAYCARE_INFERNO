package org.example;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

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
        loadSprites();
    }

    public void loadSprites(){
        playerFront = loadImg("assets/DWFront.png");
        //playerFront = cropImg("/assets/DWFront.png",0,0,49,58);
    }

    public BufferedImage cropImg(String s, int x, int y, int w, int h){
        BufferedImage img = loadImg(s);
        BufferedImage cImg = img.getSubimage(x, y, w, h);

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

    public void drawPlayer(Graphics2D g, int x, int y){
        //Graphics2D g2d = (Graphics2D) g;
        g.drawImage(playerFront,x,y,12,12,null);
    }

}