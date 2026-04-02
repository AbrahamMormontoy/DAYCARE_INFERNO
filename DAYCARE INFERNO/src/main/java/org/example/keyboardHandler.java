package org.example;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.example.GameScreens.Map;
import org.example.MovingEntityDirection.Direction;


/**
 * Handles the keyboard input for the game. Listens for key presses and releases.
 */
public class keyboardHandler extends KeyAdapter  {
    private Map map;
    private int step;
    
    /**
     * Constructor for the keyboard handler
     * @param map the map object to control the player's movement
     * @param step amount of pixels the player moves determined by the cell size
     */
    public keyboardHandler(Map map, int step) {
        this.map = map;
        this.step = step;
    }
    
    /**
     * Handles key press events to move the player in the corresponding direction.
     * Uses WASD or arrow keys for movement.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ESCAPE:
                map.togglePause();
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                map.updateDirection(Direction.Up);
                map.movePlayer(0, -step);
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                map.updateDirection(Direction.Down);
                map.movePlayer(0, step);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                map.updateDirection(Direction.Left);
                map.movePlayer(-step, 0);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                map.updateDirection(Direction.Right);
                map.movePlayer(step, 0);
                break;
            default:
                break;
        }
    }
        
    
    @Override
    public void keyReleased(KeyEvent e) {
        // Handle key release events
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    /*public void keyboardHandlerGameRunning(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                map.movePlayer(0, -step);
                break;
            case KeyEvent.VK_DOWN:
                map.movePlayer(0, step);
                break;
            case KeyEvent.VK_LEFT:
                map.movePlayer(-step, 0);
                break;
            case KeyEvent.VK_RIGHT:
                map.movePlayer(step, 0);
                break;
            default:
                break;
        }
    }*/

}
