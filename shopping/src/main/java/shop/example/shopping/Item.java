package shop.example.shopping;

public class Item {
    private string name;
    private string url;

    public Item(string name, string url) {
        this.name = name;
        this.url = url;
    }

    public string getName() {
        return name;
    }

    public string getUrl() {
        return url;
    }
}
