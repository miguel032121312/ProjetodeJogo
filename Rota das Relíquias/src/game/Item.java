package game;

public class Item {

    public int x;
    public int y;

    public boolean collected = false;

    public String name;

    public Item(int x, int y, String name) {

        this.x = x;
        this.y = y;
        this.name = name;
    }
}