package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Create a new JFrame window
        JFrame window = new JFrame();

        // Set the operation to close the program when the window is closed
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Prevent the window from being resized
        window.setResizable(false);

        // Set the title of the window
        window.setTitle("Bhai Yaha Kya Ho Rha Hain");

        // Create an instance of GamePanel (the game screen)
        GamePanel gamePanel = new GamePanel();

        // Add the gamePanel to the window
        window.add(gamePanel);

        // Pack the window to fit the components (gamePanel) inside
        window.pack();

        // Center the window on the screen
        window.setLocationRelativeTo(null);

        // Start the game loop in the GamePanel
        gamePanel.startGameThread();

        // Make the window visible so we can see it
        window.setVisible(true);
    }
}
