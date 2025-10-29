package entity;

import main.GamePanel;
import main.KeyHandler;

import java.awt.*;

public class Player extends Entity {

    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp , KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDefaultValues();
    }
    public void setDefaultValues(){
        x = 100;
        y = 100;
        speed = 4;
    }
    public void update(){
        if (keyH.upPressed) { // If up key is pressed
            y -= speed; // Move player up
        } else if (keyH.downPressed) { // If down key is pressed
            y += speed; // Move player down
        } else if (keyH.leftPressed) { // If left key is pressed
            x -= speed; // Move player left
        } else if (keyH.rightPressed) { // If right key is pressed
            x += speed; // Move player right
        }
    }
    public void draw(Graphics2D g2){
        g2.setColor(Color.white); // Set drawing color to white
        g2.fillRect(x, y, gp.tileSize, gp.tileSize); // Draw player as a white square
    }
}
