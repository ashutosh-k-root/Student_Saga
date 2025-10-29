package main;

import entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    // Game screen settings
    final int originalTileSize = 16; // Each tile is 16x16 pixels
    final int scale = 3;             // Scaling factor for larger tiles
    public final int tileSize = originalTileSize * scale; // Tile size is now 48x48 pixels
    final int maxScreenCol = 16;     // Max number of columns on the screen
    final int maxScreenRow = 12;     // Max number of rows on the screen
    final int screenWidth = tileSize * maxScreenCol; // Screen width is 768 pixels
    final int screenHeight = tileSize * maxScreenRow; // Screen height is 576 pixels

    // FPS (Frames Per Second)
    int FPS = 60;                     // Target frame rate
    KeyHandler keyH = new KeyHandler(); // Key handler for player movement
    Thread gameThread;                  // Game thread for running the game loop
    Player player = new Player(this,keyH); // Player object

    // Player's initial position and movement speed
    int playerX = 100; // Initial X position on screen
    int playerY = 100; // Initial Y position on screen
    int playerSpeed = 4; // Player movement speed

    // Constructor for the GamePanel class
    public GamePanel() {
        // Set the panel size to match the screen dimensions
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));

        // Set the background color of the game screen to black
        this.setBackground(Color.black);

        // Enable double buffering for smoother graphics rendering
        this.setDoubleBuffered(true);

        // Add the key listener for handling keyboard input
        this.addKeyListener(keyH);

        // Set focusable to true so that it can respond to keyboard input
        this.setFocusable(true);
    }

    // Method to start the game thread, initializing the Runnable interface
    public void startGameThread() {
        gameThread = new Thread(this); // Pass GamePanel itself to the thread
        gameThread.start(); // Start the game thread
    }

    // The game loop that keeps running while the game is active
    @Override
    public void run() {
        // DELTA/Accumulator Method for frame timing
        double drawInterval = 1000000000 / FPS; // Time between frames in nanoseconds
        double delta = 0; // Time accumulator
        long lastTime = System.nanoTime(); // Time of the last update
        long currentTime; // Current time for calculations
        long timer = 0; // Timer for FPS counting
        int drawCount = 0; // Frame count for FPS calculation

        while (gameThread != null) { // Main game loop
            // Track Time
            currentTime = System.nanoTime(); // Get current time
            delta += (currentTime - lastTime) / drawInterval; // Calculate delta time
            timer += (currentTime - lastTime); // Increment timer
            lastTime = currentTime; // Update last time

            if (delta >= 1) { // Check if it's time to update and draw
                // UPDATE: update game state, like player position
                update(); // Update player position based on input

                // DRAW: redraw the game screen with updated state
                repaint(); // Calls paintComponent() method to update visuals

                delta--; // Decrement delta
                drawCount++; // Increment draw count
            }
            if (timer >= 1000000000) { // Check for 1 second elapsed
                System.out.println("FPS: " + drawCount); // Print current FPS
                drawCount = 0; // Reset draw count for next second
                timer = 0; // Reset timer
            }
        }
    }

    // Update method for player movement based on key presses
    public void update() {
        player.update();
    }

    // Custom paint method to draw elements on the screen
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); // Clears the previous frame

        Graphics2D g2 = (Graphics2D) g; // Casts Graphics to Graphics2D for more control

        player.draw(g2);

        g2.dispose(); // Dispose of graphics context for memory efficiency
    }
}
