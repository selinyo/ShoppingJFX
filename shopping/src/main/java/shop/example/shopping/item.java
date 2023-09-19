package shop.example.shopping;

import java.util.HashMap;

public class item {
    private int price;
    private int itemId;
    private char itemType;

    private HashMap<Integer, Character> items = new HashMap<Integer, Character>();

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public char getItemType() {
        return itemType;
    }

    public void setItemType(char itemType) {
        this.itemType = itemType;
    }
}
