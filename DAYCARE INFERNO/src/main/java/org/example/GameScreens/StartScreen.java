package org.example.GameScreens;

import org.example.GameState.GameStateSelector;

import javax.swing.*;
import java.awt.*;

/**
 * Class that represents the start screen of the game, with buttons to start the game, view the how to play screen, and quit the game
 */
public class StartScreen extends JPanel {

    private Image backgroundImage;

    // Refractor this 
    /**
     * Builds the Start Screen
     * @param gameState the game state selector to switch to the how to play screen 
     * @param parentFrame the parent JFrame to which this panel belongs
     * @param onPlay the action to perform when the play button is pressed
     */
    public StartScreen(GameStateSelector gameState, JFrame parentFrame, Runnable onPlay) {
        setLayout(null);
        setPreferredSize(new Dimension(768, 768));

        backgroundImage = new ImageIcon("assets/StartScreen.jpeg").getImage();

        ImageIcon playIcon = new ImageIcon("assets/PlayButton.png");
        ImageIcon howToPlayIcon = new ImageIcon("assets/HowToPlay.png");
        ImageIcon quitIcon = new ImageIcon("assets/QuitButton.png");

        JButton playButton = new JButton(playIcon);
        JButton howToPlayButton = new JButton(howToPlayIcon);
        JButton quitButton = new JButton(quitIcon);

        for (JButton btn : new JButton[]{playButton, howToPlayButton, quitButton}) {
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setOpaque(false);
        }

        int panelWidth = getPreferredSize().width;
        int panelHeight = getPreferredSize().height;

        int playW = playIcon.getIconWidth() * 3;
        int playH = playIcon.getIconHeight() * 3;
        int quitW = quitIcon.getIconWidth() * 3;
        int quitH = quitIcon.getIconHeight() * 3;

        int howToPlayH = playH;
        int howToPlayW = (howToPlayH * howToPlayIcon.getIconWidth()) / howToPlayIcon.getIconHeight();

        int totalButtonWidth = playW + howToPlayW + quitW;
        int gap = (panelWidth - totalButtonWidth) / 4;

        int playX = gap;
        int howToPlayX = playX + playW + gap;
        int quitX = howToPlayX + howToPlayW + gap;
        int buttonY = panelHeight - playH - 40;

        playButton.setBounds(playX, buttonY, playW, playH);
        howToPlayButton.setBounds(howToPlayX, buttonY, howToPlayW, howToPlayH);
        quitButton.setBounds(quitX, buttonY, quitW, quitH);

        playButton.setIcon(new ImageIcon(playIcon.getImage().getScaledInstance(playW, playH, Image.SCALE_SMOOTH)));
        howToPlayButton.setIcon(new ImageIcon(howToPlayIcon.getImage().getScaledInstance(howToPlayW, howToPlayH, Image.SCALE_SMOOTH)));
        quitButton.setIcon(new ImageIcon(quitIcon.getImage().getScaledInstance(quitW, quitH, Image.SCALE_SMOOTH)));

        playButton.addActionListener(e -> onPlay.run());
        howToPlayButton.addActionListener(e -> gameState.setCurrentGameState(GameStateSelector.GameStates.HowToPlay));
        quitButton.addActionListener(e -> System.exit(0));

        add(playButton);
        add(howToPlayButton);
        add(quitButton);
    }
    
    /**
     * Paints the background image of the start screen
     * @param g the Graphics object to paint on
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}