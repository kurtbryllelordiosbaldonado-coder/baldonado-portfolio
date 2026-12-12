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

public class Station {
    
    String type;
    int x, y;
    int size = 64;
    Image sprite;

    public Station(String type, int x, int y) {
        this.type = type;
        this.x = x;
        this.y = y;
        switch (type) {
            case "COFFEE"  -> sprite = GamePanel.loadImage("/res/station_coffee.png");
            case "MILK"    -> sprite = GamePanel.loadImage("/res/station_milk.png");
            case "ICE"     -> sprite = GamePanel.loadImage("/res/station_ice.png");
            case "SYRUP"   -> sprite = GamePanel.loadImage("/res/station_syrup.png");
            case "SUGAR"   -> sprite = GamePanel.loadImage("/res/station_sugar.png");
            case "CREAM"   -> sprite = GamePanel.loadImage("/res/station_cream.png");
            case "VANILLA" -> sprite = GamePanel.loadImage("/res/station_vanilla.png");
            case "CARAMEL" -> sprite = GamePanel.loadImage("/res/station_caramel.png");
            case "MATCHA"  -> sprite = GamePanel.loadImage("/res/station_matcha.png");
            case "COCOA"   -> sprite = GamePanel.loadImage("/res/station_cocoa.png");
            case "COUNTER" -> sprite = GamePanel.loadImage("/res/counter.png");
        }
    }

    public void interact(Player player) {
        if (type.equals("COUNTER")) {
            if (player.heldDrink == null) {
                player.heldDrink = new Drink();
                System.out.println("Picked up empty cup!");
            } else if (!player.heldDrink.isMixed
                       && !player.heldDrink.ingredients.isEmpty()) {
                player.heldDrink.mix();
                System.out.println("Drink mixed and ready!");
            } else if (player.heldDrink.isMixed) {
                System.out.println("Drink is already ready to serve!");
            }
        } else {
            if (player.heldDrink != null && !player.heldDrink.isMixed) {
                player.heldDrink.addIngredient(type);
                System.out.println("Added: " + type);
            } else if (player.heldDrink == null) {
                System.out.println("Get a cup from the counter first!");
            } else if (player.heldDrink.isMixed) {
                System.out.println("Drink is already mixed! Deliver it!");
            }
        }
    }

    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x - size/2, y - size/2, size, size, null);
        } else {
            switch (type) {
                case "COFFEE"  -> g2.setColor(new Color(139, 69, 19));
                case "MILK"    -> g2.setColor(Color.WHITE);
                case "ICE"     -> g2.setColor(Color.CYAN);
                case "SYRUP"   -> g2.setColor(Color.PINK);
                case "SUGAR"   -> g2.setColor(Color.WHITE);
                case "CREAM"   -> g2.setColor(new Color(255, 253, 208));
                case "VANILLA" -> g2.setColor(new Color(245, 222, 179));
                case "CARAMEL" -> g2.setColor(new Color(193, 110, 30));
                case "MATCHA"  -> g2.setColor(new Color(100, 180, 50));
                case "COCOA"   -> g2.setColor(new Color(101, 67, 33));
                case "COUNTER" -> g2.setColor(Color.BLACK);
                default        -> g2.setColor(Color.GRAY);
            }
            g2.fillRect(x - size/2, y - size/2, size, size);
        }

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 11));
        g2.drawString(type, x - size/2 + 4, y + 4);

        if (type.equals("COUNTER")) {
            g2.setColor(Color.YELLOW);
            g2.setFont(new Font("Arial", Font.PLAIN, 9));
            g2.drawString("E: Get Cup / Mix", x - size/2, y + 18);
        }
    }
}