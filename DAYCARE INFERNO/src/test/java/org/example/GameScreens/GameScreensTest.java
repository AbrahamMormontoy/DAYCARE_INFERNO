package org.example.GameScreens;

import org.example.GameState.GameStateSelector;
import org.example.GameState.GameStateSelector.GameStates;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UI tests for StartScreen, HowToPlayScreen, and MenuScreen.
 * Verifies component structure, preferred sizing, and button callback wiring.
 */
public class GameScreensTest {

    private GameStateSelector gameState;

    @BeforeEach
    void setUp() {
        gameState = new GameStateSelector();
    }

    /**
     * StartScreen should have exactly 3 child components (Play, HowToPlay, Quit).
     */
    @Test
    void testStartScreenHasThreeButtons() {
        JFrame frame = new JFrame();
        StartScreen screen = new StartScreen(gameState, frame, () -> {});
        assertEquals(3, screen.getComponentCount(),
                "StartScreen should contain exactly 3 buttons");
        frame.dispose();
    }

    /**
     * StartScreen preferred size should be 768x768.
     */
    @Test
    void testStartScreenPreferredSize() {
        JFrame frame = new JFrame();
        StartScreen screen = new StartScreen(gameState, frame, () -> {});
        assertEquals(new Dimension(768, 768), screen.getPreferredSize(),
                "StartScreen preferred size should be 768x768");
        frame.dispose();
    }

    /**
     * Clicking the Play button should invoke the onPlay callback.
     */
    @Test
    void testStartScreenPlayCallbackFires() {
        JFrame frame = new JFrame();
        boolean[] called = {false};
        StartScreen screen = new StartScreen(gameState, frame, () -> called[0] = true);

        JButton playButton = (JButton) screen.getComponent(0);
        playButton.doClick();

        assertTrue(called[0], "onPlay callback should fire when Play button is clicked");
        frame.dispose();
    }

    /**
     * Clicking the HowToPlay button should set the game state to HowToPlay.
     */
    @Test
    void testStartScreenHowToPlayButtonSetsState() {
        JFrame frame = new JFrame();
        StartScreen screen = new StartScreen(gameState, frame, () -> {});

        JButton howToPlayButton = (JButton) screen.getComponent(1);
        howToPlayButton.doClick();

        assertEquals(GameStates.HowToPlay, gameState.getCurrentGameState(),
                "HowToPlay button should set state to HowToPlay");
        frame.dispose();
    }

    /**
     * HowToPlayScreen should have exactly 1 child component (the back button).
     */
    @Test
    void testHowToPlayScreenHasOneButton() {
        JFrame frame = new JFrame();
        HowToPlayScreen screen = new HowToPlayScreen(frame, () -> {});
        assertEquals(1, screen.getComponentCount(),
                "HowToPlayScreen should contain exactly 1 button");
        frame.dispose();
    }

    /**
     * HowToPlayScreen preferred size should be 768x768.
     */
    @Test
    void testHowToPlayScreenPreferredSize() {
        JFrame frame = new JFrame();
        HowToPlayScreen screen = new HowToPlayScreen(frame, () -> {});
        assertEquals(new Dimension(768, 768), screen.getPreferredSize(),
                "HowToPlayScreen preferred size should be 768x768");
        frame.dispose();
    }

    /**
     * Clicking the back button should invoke the onBack callback.
     */
    @Test
    void testHowToPlayScreenBackCallbackFires() {
        JFrame frame = new JFrame();
        boolean[] called = {false};
        HowToPlayScreen screen = new HowToPlayScreen(frame, () -> called[0] = true);

        JButton backButton = (JButton) screen.getComponent(0);
        backButton.doClick();

        assertTrue(called[0], "onBack callback should fire when Menu button is clicked");
        frame.dispose();
    }

    /**
     * MenuScreen in GameOver mode should have exactly 3 buttons (Replay, Menu, Quit).
     */
    @Test
    void testMenuScreenGameOverHasThreeButtons() {
        JFrame frame = new JFrame();
        MenuScreen screen = new MenuScreen(
                MenuScreen.MenuMode.GameOver, gameState, frame, () -> {}, () -> {});
        assertEquals(3, screen.getComponentCount(),
                "MenuScreen should contain exactly 3 buttons");
        frame.dispose();
    }

    /**
     * MenuScreen in YouWin mode should also have exactly 3 buttons.
     */
    @Test
    void testMenuScreenYouWinHasThreeButtons() {
        JFrame frame = new JFrame();
        MenuScreen screen = new MenuScreen(
                MenuScreen.MenuMode.YouWin, gameState, frame, () -> {}, () -> {});
        assertEquals(3, screen.getComponentCount(),
                "MenuScreen (YouWin) should contain exactly 3 buttons");
        frame.dispose();
    }

    /**
     * MenuScreen preferred size should be 768x768.
     */
    @Test
    void testMenuScreenPreferredSize() {
        JFrame frame = new JFrame();
        MenuScreen screen = new MenuScreen(
                MenuScreen.MenuMode.GameOver, gameState, frame, () -> {}, () -> {});
        assertEquals(new Dimension(768, 768), screen.getPreferredSize(),
                "MenuScreen preferred size should be 768x768");
        frame.dispose();
    }

    /**
     * Clicking the Replay button should invoke the onReplay callback.
     */
    @Test
    void testMenuScreenReplayCallbackFires() {
        JFrame frame = new JFrame();
        boolean[] called = {false};
        MenuScreen screen = new MenuScreen(
                MenuScreen.MenuMode.GameOver, gameState, frame, () -> called[0] = true, () -> {});

        JButton replayButton = (JButton) screen.getComponent(0);
        replayButton.doClick();

        assertTrue(called[0], "onReplay callback should fire when Replay button is clicked");
        frame.dispose();
    }

    /**
     * Clicking the Menu button should invoke the onMenu callback.
     */
    @Test
    void testMenuScreenMenuCallbackFires() {
        JFrame frame = new JFrame();
        boolean[] called = {false};
        MenuScreen screen = new MenuScreen(
                MenuScreen.MenuMode.GameOver, gameState, frame, () -> {}, () -> called[0] = true);

        JButton menuButton = (JButton) screen.getComponent(1);
        menuButton.doClick();

        assertTrue(called[0], "onMenu callback should fire when Menu button is clicked");
        frame.dispose();
    }
}
