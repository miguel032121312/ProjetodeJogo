package tsp;

import game.Item;

import java.awt.Point;
import java.util.ArrayList;

public class TSP {

    public static ArrayList<Point> calculateRoute(
            int startX,
            int startY,
            ArrayList<Item> items) {

        ArrayList<Point> route =
                new ArrayList<>();

        ArrayList<Item> remaining =
                new ArrayList<>();

        // pega apenas itens não coletados

        for (Item item : items) {

            if (!item.collected) {

                remaining.add(item);
            }
        }

        if (remaining.isEmpty()) {

            return route;
        }

        int currentX = startX;
        int currentY = startY;

        // nearest neighbor

        while (!remaining.isEmpty()) {

            Item nearest = null;

            double shortest =
                    Double.MAX_VALUE;

            for (Item item : remaining) {

                double distance =
                        distance(
                                currentX,
                                currentY,
                                item.x,
                                item.y);

                if (distance < shortest) {

                    shortest = distance;

                    nearest = item;
                }
            }

            route.add(
                    new Point(
                            nearest.x,
                            nearest.y));

            currentX = nearest.x;
            currentY = nearest.y;

            remaining.remove(nearest);
        }

        return route;
    }

    private static double distance(
            int x1,
            int y1,
            int x2,
            int y2) {

        int dx = x2 - x1;
        int dy = y2 - y1;

        return Math.sqrt(dx * dx + dy * dy);
    }
}