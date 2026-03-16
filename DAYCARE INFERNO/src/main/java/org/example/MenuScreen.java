package org.example;

import org.example.GameState.GameStateSelector;

import javax.swing.*;
import java.awt.*;

public class MenuScreen extends JPanel {

    public enum MenuMode {
        GameOver,
        YouWin
    }

    private Image backgroundImage;

    public MenuScreen(MenuMode mode, GameStateSelector gameState, JFrame parentFrame) {
        setLayout(null);
        setPreferredSize(new Dimension(800, 600));

        String bgPath = (mode == MenuMode.GameOver) ? "assets/GameOver.png" : "assets/WinScreen.png";
        backgroundImage = new ImageIcon(bgPath).getImage();

        System.out.println("Working dir: " + System.getProperty("user.dir"));
        System.out.println("Background image width: " + backgroundImage.getWidth(null));
        System.out.println("Background image height: " + backgroundImage.getHeight(null));

        ImageIcon replayIcon = new ImageIcon("assets/ReplayButton.png");
        ImageIcon quitIcon = new ImageIcon("assets/QuitButton.png");
        ImageIcon menuIcon = new ImageIcon("assets/MenuButton.png");

        JButton replayButton = new JButton(replayIcon);
        JButton quitButton = new JButton(quitIcon);
        JButton menuButton = new JButton(menuIcon);

        for (JButton btn : new JButton[]{replayButton, quitButton, menuButton}) {
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setOpaque(false);
        }

        replayButton.setBounds(150, 400, replayIcon.getIconWidth(), replayIcon.getIconHeight());
        menuButton.setBounds(350, 400, menuIcon.getIconWidth(), menuIcon.getIconHeight());
        quitButton.setBounds(550, 400, quitIcon.getIconWidth(), quitIcon.getIconHeight());

        replayButton.addActionListener(e -> gameState.setCurrentGameStateRunning());
        menuButton.addActionListener(e -> gameState.setCurrentGameStateMainMenu());
        quitButton.addActionListener(e -> parentFrame.dispose());

        add(replayButton);
        add(menuButton);
        add(quitButton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        System.out.println("MenuScreen paintComponent called");
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}