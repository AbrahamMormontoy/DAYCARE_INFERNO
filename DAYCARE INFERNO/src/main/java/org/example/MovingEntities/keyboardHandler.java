package org.example.MovingEntities;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import org.example.GameScreens.Map;
import org.example.MovingEntities.MovingEntityDirection.Direction;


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
    
    // Improve the switch case stament and if too
    /**
     * Handles key press events to move the player in the corresponding direction.
     * Uses WASD or arrow keys for movement.
     */
    @Override
public void keyPressed(KeyEvent e) {

    Direction direction = null;
    int dx = 0;
    int dy = 0;

    switch (e.getKeyCode()) {

        case KeyEvent.VK_ESCAPE:
            map.togglePause();
            return;

        case KeyEvent.VK_UP:
        case KeyEvent.VK_W:
            direction = Direction.Up;
            dy = -step;
            break;

        case KeyEvent.VK_DOWN:
        case KeyEvent.VK_S:
            direction = Direction.Down;
            dy = step;
            break;

        case KeyEvent.VK_LEFT:
        case KeyEvent.VK_A:
            direction = Direction.Left;
            dx = -step;
            break;

        case KeyEvent.VK_RIGHT:
        case KeyEvent.VK_D:
            direction = Direction.Right;
            dx = step;
            break;

        default:
            return;
    }

    // Apply movement once (no duplication)
    map.updateDirection(direction);
    map.movePlayer(dx, dy);
}
        
    
    @Override
    public void keyReleased(KeyEvent e) {
        // Handle key release events
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

}
