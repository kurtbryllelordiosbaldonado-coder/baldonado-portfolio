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

public class TrashCan {
    
    int x, y;
    int size = 48;
    Image sprite;

    public TrashCan(int x, int y) {
        this.x = x;
        this.y = y;
        sprite = GamePanel.loadImage("/res/trashcan.png");
    }

    public void interact(Player player) {
        if (player.heldDrink != null) {
            player.heldDrink = null;
            System.out.println("Drink thrown away!");
        }
    }

    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x - size/2, y - size/2, size, size, null);
        } else {
            g2.setColor(new Color(80, 80, 80));
            g2.fillRoundRect(x - size/2, y - size/2, size, size, 10, 10);
            g2.setColor(Color.WHITE);
            g2.drawString("🗑", x - 8, y + 6);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 9));
        g2.drawString("E: Trash", x - 15, y + size/2 + 12);
    }
}
