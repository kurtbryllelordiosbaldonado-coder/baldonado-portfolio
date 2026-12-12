/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thecoffeecove;

/**
 *
 * @author user
 */

import java.awt.*;
import java.awt.event.KeyEvent;

public class Player {
    
    int x, y;
    int speed = 5;
    boolean up, down, left, right;
    boolean isInteracting;
    Drink heldDrink = null;
    int size = 64;
    Image sprite;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        sprite = GamePanel.loadImage("/res/player.png");
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_UP)    up    = true;
        if (key == KeyEvent.VK_DOWN)  down  = true;
        if (key == KeyEvent.VK_LEFT)  left  = true;
        if (key == KeyEvent.VK_RIGHT) right = true;
        if (key == KeyEvent.VK_E)     isInteracting = true;
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_UP)    up    = false;
        if (key == KeyEvent.VK_DOWN)  down  = false;
        if (key == KeyEvent.VK_LEFT)  left  = false;
        if (key == KeyEvent.VK_RIGHT) right = false;
    }

    public void update(double delta) {
        if (up)    y -= speed;
        if (down)  y += speed;
        if (left)  x -= speed;
        if (right) x += speed;
    }

    public boolean isNear(Object obj) {
        int ox = 0, oy = 0;
        if (obj instanceof Station s)  { ox = s.x; oy = s.y; }
        if (obj instanceof Customer c) { ox = c.x; oy = c.y; }
        if (obj instanceof TrashCan t) { ox = t.x; oy = t.y; }

        int dx = this.x - ox;
        int dy = this.y - oy;
        double dist = Math.sqrt(dx * dx + dy * dy);
        return dist < 60;
    }

    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x - size/2, y - size/2, size, size, null);
        } else {
            g2.setColor(Color.CYAN);
            g2.fillRect(x - size/2, y - size/2, size, size);
        }

        if (heldDrink != null) {
            if (heldDrink.isMixed) {
                g2.setColor(Color.GREEN);
            } else {
                g2.setColor(Color.ORANGE);
            }
            g2.fillOval(x - 8, y - size - 16, 16, 16);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 10));
            g2.drawString(heldDrink.toString(), x - 40, y - size - 20);
        }
    }
}