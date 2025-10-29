package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    // Boolean flags to track which keys are pressed
    public boolean upPressed, downPressed, leftPressed, rightPressed;

    // Method that is called when a key is typed (not used in this class)
    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Method that is called when a key is pressed down
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode(); // Get the key code of the pressed key

        // Check which key is pressed and update the corresponding flag
        if (code == KeyEvent.VK_W) {
            upPressed = true; // Set upPressed to true when 'W' is pressed
        }
        if (code == KeyEvent.VK_S) {
            downPressed = true; // Set downPressed to true when 'S' is pressed
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = true; // Set leftPressed to true when 'A' is pressed
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = true; // Set rightPressed to true when 'D' is pressed
        }
    }

    // Method that is called when a key is released
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode(); // Get the key code of the released key

        // Check which key is released and update the corresponding flag
        if (code == KeyEvent.VK_W) {
            upPressed = false; // Reset upPressed to false when 'W' is released
        }
        if (code == KeyEvent.VK_S) {
            downPressed = false; // Reset downPressed to false when 'S' is released
        }
        if (code == KeyEvent.VK_A) {
            leftPressed = false; // Reset leftPressed to false when 'A' is released
        }
        if (code == KeyEvent.VK_D) {
            rightPressed = false; // Reset rightPressed to false when 'D' is released
        }
    }
}
