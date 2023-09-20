package shop.example.shopping;

public class Item {
    private String name;
    private String url;

    public Item(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    
}
