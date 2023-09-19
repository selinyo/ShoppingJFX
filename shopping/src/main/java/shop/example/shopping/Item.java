package shop.example.shopping;

public class Item {

    private String name;
    private int price;
    private String url;
    public Item(String name, String url, int price) {
        this.name = name;
        this.url = url;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}
