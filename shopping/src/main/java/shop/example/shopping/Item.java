package shop.example.shopping;

public class Item {

    private String name;
    private double price;
    private String url;
    public Item(String name, String url, double price) {
        this.name = name;
        this.url = url;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}
