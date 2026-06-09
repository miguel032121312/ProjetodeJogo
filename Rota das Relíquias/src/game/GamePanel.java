package game;

import inventory.Inventory;
import pathfinding.BFS;
import tsp.TSP;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class GamePanel extends JPanel
        implements Runnable, KeyListener {

    private Thread gameThread;

    private final int WIDTH = 800;
    private final int HEIGHT = 600;

    private Player player =
            new Player();

    private Inventory inventory =
            new Inventory();

    private GameMap map =
            new GameMap();

    private ArrayList<Item> items =
            new ArrayList<>();

    // rota TSP

    private ArrayList<Point> route =
            new ArrayList<>();

    // caminho BFS

    private ArrayList<Point> bfsPath =
            new ArrayList<>();

    public GamePanel() {

        setPreferredSize(
                new Dimension(WIDTH, HEIGHT));

        setBackground(Color.BLACK);

        addKeyListener(this);

        setFocusable(true);

        createItems();

        startGameThread();
    }

    private void createItems() {

        items.add(new Item(200, 150, "Relíquia 1"));
        items.add(new Item(400, 300, "Relíquia 2"));
        items.add(new Item(600, 450, "Relíquia 3"));
    }

    public void startGameThread() {

        gameThread = new Thread(this);

        gameThread.start();
    }

    @Override
    public void run() {

        while (true) {

            checkCollisions();

            repaint();

            try {

                Thread.sleep(16);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }
    }

    public void checkCollisions() {

        for (Item item : items) {

            if (!item.collected &&
                    Math.abs(player.x - item.x) < 30 &&
                    Math.abs(player.y - item.y) < 30) {

                item.collected = true;

                inventory.addItem(item.name);

                inventory.showInventory();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // mapa

        map.draw(g);

        // jogador

        g.setColor(Color.BLUE);

        g.fillRect(player.x, player.y, 30, 30);

        // itens

        g.setColor(Color.YELLOW);

        for (Item item : items) {

            if (!item.collected) {

                g.fillOval(item.x, item.y, 20, 20);
            }
        }

        // rota inteligente BFS

        g.setColor(Color.RED);

        for (int i = 0;
             i < bfsPath.size() - 1;
             i++) {

            Point p1 = bfsPath.get(i);
            Point p2 = bfsPath.get(i + 1);

            g.drawLine(
                    p1.x + 15,
                    p1.y + 15,
                    p2.x + 15,
                    p2.y + 15);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int code = e.getKeyCode();

        int nextX = player.x;
        int nextY = player.y;

        if (code == KeyEvent.VK_W) {
            nextY -= player.speed;
        }

        if (code == KeyEvent.VK_S) {
            nextY += player.speed;
        }

        if (code == KeyEvent.VK_A) {
            nextX -= player.speed;
        }

        if (code == KeyEvent.VK_D) {
            nextX += player.speed;
        }

        // colisão com paredes

        if (!map.isColliding(nextX, nextY, 30, 30)) {

            player.x = nextX;
            player.y = nextY;
        }

        // tecla R ativa TSP + BFS

        if (code == KeyEvent.VK_R) {

            route =
                    TSP.calculateRoute(
                            player.x,
                            player.y,
                            items);

            bfsPath.clear();

            int currentX = player.x;
            int currentY = player.y;

            for (Point target : route) {

                ArrayList<Point> segment =
                        BFS.findPath(
                                currentX,
                                currentY,
                                target.x,
                                target.y,
                                map);

                bfsPath.addAll(segment);

                currentX = target.x;
                currentY = target.y;
            }

            System.out.println(
                    "Rota inteligente calculada!");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}