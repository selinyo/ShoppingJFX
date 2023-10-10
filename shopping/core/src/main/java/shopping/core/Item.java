package shopping.core;

public class Item {
    private String name;
    private Double price;
    private String url;

    private int id;

    public Item(int id, String name, Double price, String url) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.price = price;
    }

    public Item(){
        super();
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

    public int getId(){ return id; }

    
}
