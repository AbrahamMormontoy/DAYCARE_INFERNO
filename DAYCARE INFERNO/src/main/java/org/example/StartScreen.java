package org.example;

import org.example.GameState.GameStateSelector;

import javax.swing.*;
import java.awt.*;

public class StartScreen extends JPanel {

    private final Image backgroundImage;

    public StartScreen(GameStateSelector gameState, JFrame parentFrame, Runnable onPlay) {
        setLayout(null);
        setPreferredSize(new Dimension(768, 768));

        backgroundImage = new ImageIcon("assets/StartScreen.jpeg").getImage();

        ImageIcon playIcon = new ImageIcon("assets/PlayButton.png");
        ImageIcon menuIcon = new ImageIcon("assets/MenuButton.png");
        ImageIcon quitIcon = new ImageIcon("assets/QuitButton.png");

        JButton playButton = new JButton(playIcon);
        JButton menuButton = new JButton(menuIcon);
        JButton quitButton = new JButton(quitIcon);

        for (JButton btn : new JButton[]{playButton, menuButton, quitButton}) {
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setOpaque(false);
        }

        int panelWidth = getPreferredSize().width;
        int panelHeight = getPreferredSize().height;

        int playW = playIcon.getIconWidth() * 3;
        int playH = playIcon.getIconHeight() * 3;
        int menuW = menuIcon.getIconWidth() * 3;
        int menuH = menuIcon.getIconHeight() * 3;
        int quitW = quitIcon.getIconWidth() * 3;
        int quitH = quitIcon.getIconHeight() * 3;

        int totalButtonWidth = playW + menuW + quitW;
        int gap = (panelWidth - totalButtonWidth) / 4;

        int playX = gap;
        int menuX = playX + playW + gap;
        int quitX = menuX + menuW + gap;
        int buttonY = panelHeight - playH - 40;

        playButton.setBounds(playX, buttonY, playW, playH);
        menuButton.setBounds(menuX, buttonY, menuW, menuH);
        quitButton.setBounds(quitX, buttonY, quitW, quitH);

        playButton.setIcon(new ImageIcon(playIcon.getImage().getScaledInstance(playW, playH, Image.SCALE_SMOOTH)));
        menuButton.setIcon(new ImageIcon(menuIcon.getImage().getScaledInstance(menuW, menuH, Image.SCALE_SMOOTH)));
        quitButton.setIcon(new ImageIcon(quitIcon.getImage().getScaledInstance(quitW, quitH, Image.SCALE_SMOOTH)));

        playButton.addActionListener(e -> onPlay.run());
        menuButton.addActionListener(e -> {}); // placeholder
        quitButton.addActionListener(e -> parentFrame.dispose());

        add(playButton);
        add(menuButton);
        add(quitButton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}