package shopping.core;

public class Item {
    private String name;

   private String description;
    private Double price;
    private String url;

    private int id;

    public Item(int id, String name, Double price, String url, String description) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.price = price;
       this.description = description;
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

   public String getDescription(){ return description; }

    
}
