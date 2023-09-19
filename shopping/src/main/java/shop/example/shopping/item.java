package shop.example.shopping;

import java.util.HashMap;

public class item {
    private int price;
    private int itemId;
    private char itemType;

    HashMap<Integer, Char> items = new HashMap<Integer, Char>();

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if (price = null || !(price.isnumeric())) {
            throw new IllegalArgumentException("item has to be a value from 0-9, and not null");
        }
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        if (price = null || !(price.isnumeric())) {
            throw new IllegalArgumentException("itemId has to be a value from 0-9, and not null");
        }
        this.itemId = itemId;
    }

    public char getItemType() {
        return itemType;
    }

    public void setItemType(char itemType) {
        this.itemType = itemType;
    }
}
