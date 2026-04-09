package org.example.GameScreens;

import javax.swing.*;
import java.awt.*;

/**
 * Class that represents the how to play screen, a static screen that shows the controls and instructions for the game
 */
public class HowToPlayScreen extends JPanel {

    private final Image backgroundImage;

    // Refractor this
    /**
     * Builds the How to Play Screen
     * @param parentFrame the parent JFrame to which this panel belongs
     * @param onBack the action to perform when the back button is pressed
     */
    public HowToPlayScreen(JFrame parentFrame, Runnable onBack) {
        setLayout(null);
        setPreferredSize(new Dimension(768, 768));

        backgroundImage = new ImageIcon("assets/play.png").getImage();

        ImageIcon menuIcon = new ImageIcon("assets/MenuButton.png");
        JButton menuButton = new JButton(menuIcon);

        menuButton.setBorderPainted(false);
        menuButton.setContentAreaFilled(false);
        menuButton.setFocusPainted(false);
        menuButton.setOpaque(false);

        int menuW = menuIcon.getIconWidth() * 3;
        int menuH = menuIcon.getIconHeight() * 3;

        int panelWidth = getPreferredSize().width;
        int panelHeight = getPreferredSize().height;

        int menuX = (panelWidth - menuW) / 2;
        int menuY = (panelHeight * 3 / 4) - (menuH / 2);

        menuButton.setBounds(menuX, menuY, menuW, menuH);
        menuButton.setIcon(new ImageIcon(menuIcon.getImage().getScaledInstance(menuW, menuH, Image.SCALE_SMOOTH)));

        menuButton.addActionListener(e -> onBack.run());

        add(menuButton);
    }

    /**
     * Paints the background image of the how to play screen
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