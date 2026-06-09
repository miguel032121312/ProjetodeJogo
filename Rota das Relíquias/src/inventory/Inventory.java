package inventory;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<String> items =
            new ArrayList<>();

    public void addItem(String item) {

        items.add(item);

        System.out.println(
                item + " coletado!");
    }

    public void showInventory() {

        System.out.println(
                "\n=== INVENTÁRIO ===");

        for (String item : items) {

            System.out.println(item);
        }
    }
}