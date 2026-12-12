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
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.imageio.ImageIO;

public class GamePanel extends JPanel implements Runnable {

    static final int TILE = 48;
    static final int COLS = 16;
    static final int ROWS = 12;
    static final int WIDTH  = TILE * COLS;
    static final int HEIGHT = TILE * ROWS;

    Player player;
    ArrayList<Customer> customers;
    ArrayList<Station>  stations;
    TrashCan trashCan;

    Image background;

    static String[][] DRINK_MENU = {
        {"COFFEE"},
        {"COFFEE", "MILK"},
        {"COFFEE", "ICE"},
        {"COFFEE", "MILK", "ICE"},
        {"COFFEE", "SYRUP"},
        {"COFFEE", "MILK", "SYRUP"},
        {"COFFEE", "ICE", "SYRUP"},
        {"COFFEE", "MILK", "SYRUP", "ICE"},
        {"MILK"},
        {"MILK", "ICE"},
        {"MILK", "SYRUP"},
        {"MILK", "SYRUP", "ICE"},
        {"MATCHA"},
        {"MATCHA", "MILK"},
        {"MATCHA", "MILK", "ICE"},
        {"COCOA", "MILK"},
        {"COCOA", "MILK", "ICE"},
        {"COFFEE", "CARAMEL", "MILK"},
        {"COFFEE", "VANILLA", "MILK", "ICE"},
        {"COFFEE", "SUGAR", "CREAM"},
    };

    int score = 0;
    boolean gameRunning = true;
    Thread gameThread;

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.DARK_GRAY);
        setDoubleBuffered(true);

        player = new Player(WIDTH / 2, HEIGHT / 2);
        customers = new ArrayList<>();
        stations  = new ArrayList<>();

        background = loadImage("/res/background.png");
        trashCan = new TrashCan(500, 450);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                player.keyPressed(e);
            }
            public void keyReleased(KeyEvent e) {
                player.keyReleased(e);
            }
        });
        setFocusable(true);

        setupStations();
        spawnCustomer();

        SwingUtilities.invokeLater(() -> requestFocusInWindow());
    }

    void setupStations() {
        stations.add(new Station("COFFEE",  100, 80));
        stations.add(new Station("MILK",    220, 80));
        stations.add(new Station("ICE",     340, 80));
        stations.add(new Station("SYRUP",   460, 80));
        stations.add(new Station("SUGAR",   580, 80));
        stations.add(new Station("CREAM",   100, 160));
        stations.add(new Station("VANILLA", 220, 160));
        stations.add(new Station("CARAMEL", 340, 160));
        stations.add(new Station("MATCHA",  460, 160));
        stations.add(new Station("COCOA",   580, 160));
        stations.add(new Station("COUNTER", 310, 450));
    }

    void spawnCustomer() {
        int x = 500 + (int)(Math.random() * 100);
        int y = 200 + (int)(Math.random() * 300);
        customers.add(new Customer(x, y));
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void run() {
        double FPS = 60;
        double drawInterval = 1_000_000_000 / FPS;
        long lastTime = System.nanoTime();

        while (gameRunning) {
            long now = System.nanoTime();
            double delta = (now - lastTime) / drawInterval;
            lastTime = now;

            update(delta);
            repaint();

            try { Thread.sleep(16); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    void update(double delta) {
        player.update(delta);

        for (int i = customers.size() - 1; i >= 0; i--) {
            Customer c = customers.get(i);
            c.update(delta);

            if (c.patience <= 0) {
                score -= 50;
                if (score < 0) score = 0;
                customers.remove(i);
                spawnCustomer();
            }
        }

        checkInteractions();
        checkDelivery();
    }

    void checkInteractions() {
        if (!player.isInteracting) return;
        player.isInteracting = false;

        for (Station s : stations) {
            if (player.isNear(s)) {
                s.interact(player);
                break;
            }
            
             if (player.isNear(trashCan)) {
        trashCan.interact(player);
        return;
        }
        }
    }

    void checkDelivery() {
        if (player.heldDrink == null) return;

        if (!player.heldDrink.isReady()) return;

        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            if (player.isNear(c) && !c.served) {
                boolean correct = c.order.matches(player.heldDrink);

                if (correct) {
                    score += 100;
                    customers.remove(i);
                    player.heldDrink = null;
                    spawnCustomer();
                    break;
                } else {
                    System.out.println("Wrong drink! Check the order!");
                }
            }
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        if (background != null) {
            g2.drawImage(background, 0, 0, WIDTH, HEIGHT, null);
        }

        for (Station s  : stations)  s.draw(g2);
        for (Customer c : customers) c.draw(g2);
        player.draw(g2);
        trashCan.draw(g2);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Score: " + score, 10, 25);
        g2.dispose();
        
    }

    public static Image loadImage(String path) {
        try {
            return ImageIO.read(GamePanel.class.getResourceAsStream(path));
        } catch (Exception e) {
            try {
                return ImageIO.read(new java.io.File("res" + path));
            } catch (Exception e2) {
                System.out.println("Could not load image: " + path);
                return null;
            }
        }
    }
}