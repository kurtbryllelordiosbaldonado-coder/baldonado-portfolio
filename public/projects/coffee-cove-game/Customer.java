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

public class Customer {
    
    int x, y;
    Order order;
    boolean served = false;
    float patience = 100;
    float patienceDrain = 0.05f;
    Image sprite;

    public Customer(int x, int y) {
        this.x = x;
        this.y = y;

        String[] randomDrink = GamePanel.DRINK_MENU[
            (int)(Math.random() * GamePanel.DRINK_MENU.length)
        ];
        this.order = new Order(randomDrink);

        int spriteNum = (int)(Math.random() * 9) + 1;
        sprite = GamePanel.loadImage("/res/customer" + spriteNum + ".png");
    } 

    public void update(double delta) {
        if (!served) {
            patience -= patienceDrain;
        }
        if (patience <= 0) {
            patience = 0;
        }
    }

    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x - 32, y - 32, 64, 64, null);
        } else {
            g2.setColor(Color.YELLOW);
            g2.fillOval(x - 16, y - 16, 32, 32);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 10));
        g2.drawString(order.toString(), x - 30, y - 40);

        int barW = 50;
        g2.setColor(Color.RED);
        g2.fillRect(x - barW/2, y - 55, barW, 6);
        g2.setColor(Color.GREEN);
        g2.fillRect(x - barW/2, y - 55, (int)(barW * patience / 100f), 6);
    }
}