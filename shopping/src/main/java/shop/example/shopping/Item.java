package shop.example.shopping;

public class Item {
    private String name;
    private Double price;
    private String url;

    public Item(String name, Double price, String url) {
        this.name = name;
        this.url = url;
        this.price = price;
    }
    public String priceToString(){
        return   getPrice().toString();
    }

    public Double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    
}
