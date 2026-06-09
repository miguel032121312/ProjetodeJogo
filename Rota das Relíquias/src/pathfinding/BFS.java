package pathfinding;

import game.GameMap;

import java.awt.Point;
import java.util.*;

public class BFS {

    private static final int TILE_SIZE = 40;

    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 15;

    public static ArrayList<Point> findPath(
            int startX,
            int startY,
            int targetX,
            int targetY,
            GameMap map) {

        ArrayList<Point> path =
                new ArrayList<>();

        Queue<Point> queue =
                new LinkedList<>();

        HashMap<Point, Point> cameFrom =
                new HashMap<>();

        HashSet<Point> visited =
                new HashSet<>();

        Point start =
                new Point(
                        startX / TILE_SIZE,
                        startY / TILE_SIZE);

        Point target =
                new Point(
                        targetX / TILE_SIZE,
                        targetY / TILE_SIZE);

        queue.add(start);

        visited.add(start);

        int[][] directions = {

                {0, -1},
                {0, 1},
                {-1, 0},
                {1, 0}
        };

        while (!queue.isEmpty()) {

            Point current =
                    queue.poll();

            if (current.equals(target)) {

                break;
            }

            for (int[] dir : directions) {

                int nx = current.x + dir[0];
                int ny = current.y + dir[1];

                // limite do mapa

                if (nx < 0 ||
                        ny < 0 ||
                        nx >= MAP_WIDTH ||
                        ny >= MAP_HEIGHT) {

                    continue;
                }

                Point neighbor =
                        new Point(nx, ny);

                if (visited.contains(neighbor)) {

                    continue;
                }

                int px = nx * TILE_SIZE;
                int py = ny * TILE_SIZE;

                // colisão

                if (map.isColliding(
                        px,
                        py,
                        TILE_SIZE,
                        TILE_SIZE)) {

                    continue;
                }

                queue.add(neighbor);

                visited.add(neighbor);

                cameFrom.put(neighbor, current);
            }
        }

        // reconstruir caminho

        Point current = target;

        while (current != null &&
                !current.equals(start)) {

            path.add(0,
                    new Point(
                            current.x * TILE_SIZE,
                            current.y * TILE_SIZE));

            current =
                    cameFrom.get(current);
        }

        return path;
    }
}