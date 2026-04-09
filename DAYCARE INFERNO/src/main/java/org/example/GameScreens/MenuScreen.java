package org.example.GameScreens;

import org.example.GameState.GameStateSelector;

import javax.swing.*;
import java.awt.*;

/**
 * Class that represents the menu screen of the game, which is shown when the game is over or when the player wins, with buttons to replay, go to the main menu, or quit
 */
public class MenuScreen extends JPanel {

    /**
     * Enum that represents if win or loss menu displayed
     */
    public enum MenuMode {
        GameOver,
        YouWin
    }

    private final Image backgroundImage;

    /**
     * Constructor for the MenuScreen class.
     * @param mode menu mode game over or you win
     * @param gameState current game state
     * @param parentFrame active frame object
     * @param onReplay action to perform when replay button is clicked
     * @param onMenu action to perform when menu button is clicked
     */
    public MenuScreen(MenuMode mode, GameStateSelector gameState, JFrame parentFrame, Runnable onReplay, Runnable onMenu) {
        setLayout(null);
        setPreferredSize(new Dimension(768, 768));

        String bgPath = (mode == MenuMode.GameOver) ? "assets/GameOver.png" : "assets/WinScreen.png";
        backgroundImage = new ImageIcon(bgPath).getImage();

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

        int panelWidth = getPreferredSize().width;
        int panelHeight = getPreferredSize().height;
        int quarterDown = panelHeight / 4;
        int buttonY = 400 + quarterDown;

        int replayW = replayIcon.getIconWidth() * 3;
        int replayH = replayIcon.getIconHeight() * 3;
        int menuW = menuIcon.getIconWidth() * 3;
        int menuH = menuIcon.getIconHeight() * 3;
        int quitW = quitIcon.getIconWidth() * 3;
        int quitH = quitIcon.getIconHeight() * 3;

        int totalButtonWidth = replayW + menuW + quitW;
        int gap = (panelWidth - totalButtonWidth) / 4;

        int replayX = gap;
        int menuX = replayX + replayW + gap;
        int quitX = menuX + menuW + gap;

        replayButton.setBounds(replayX, buttonY, replayW, replayH);
        menuButton.setBounds(menuX, buttonY, menuW, menuH);
        quitButton.setBounds(quitX, buttonY, quitW, quitH);

        replayButton.setIcon(new ImageIcon(replayIcon.getImage().getScaledInstance(replayW, replayH, Image.SCALE_SMOOTH)));
        menuButton.setIcon(new ImageIcon(menuIcon.getImage().getScaledInstance(menuW, menuH, Image.SCALE_SMOOTH)));
        quitButton.setIcon(new ImageIcon(quitIcon.getImage().getScaledInstance(quitW, quitH, Image.SCALE_SMOOTH)));

        replayButton.addActionListener(e -> onReplay.run());
        menuButton.addActionListener(e -> onMenu.run());
        quitButton.addActionListener(e -> System.exit(0));

        add(replayButton);
        add(menuButton);
        add(quitButton);
    }

    /**
     * Paints the background image of the menu screen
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