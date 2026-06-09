package game;

import java.awt.*;

public class GameMap {

    // paredes/obstáculos

    private Rectangle[] walls = {

            new Rectangle(150, 100, 100, 40),
            new Rectangle(300, 250, 200, 40),
            new Rectangle(550, 150, 40, 200)
    };

    public void draw(Graphics g) {

        // chão

        g.setColor(new Color(40, 40, 40));

        g.fillRect(0, 0, 800, 600);

        // grid opcional

        g.setColor(new Color(60, 60, 60));

        for (int x = 0; x < 800; x += 40) {

            g.drawLine(x, 0, x, 600);
        }

        for (int y = 0; y < 600; y += 40) {

            g.drawLine(0, y, 800, y);
        }

        // obstáculos

        g.setColor(Color.GRAY);

        for (Rectangle wall : walls) {

            g.fillRect(
                    wall.x,
                    wall.y,
                    wall.width,
                    wall.height);
        }
    }

    public boolean isColliding(int x, int y, int width, int height) {

        Rectangle playerBounds =
                new Rectangle(x, y, width, height);

        for (Rectangle wall : walls) {

            if (playerBounds.intersects(wall)) {

                return true;
            }
        }

        return false;
    }

    public Rectangle[] getWalls() {

        return walls;
    }
}
