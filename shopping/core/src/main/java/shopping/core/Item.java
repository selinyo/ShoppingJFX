package shopping.core;

/**
 * Core data of items in a ShoppingCart.
 */
public class Item {

  //Attributes\\
  private String name;
  private String description;
  private String url;
  private Double price;
  private int id;

  //Constructors\\

  /**
   * Constructs an Item object with the specified attributes.
   *
   * @param id          The unique identifier for the item.
   * @param name        The name of the item.
   * @param price       The price of the item.
   * @param url         The URL or path to the item's image.
   * @param description The description of the item.
   */
  public Item(int id, String name, Double price, String url, String description) {
    this.id = id;
    this.name = name;
    this.url = url;
    this.price = price;
    this.description = description;
  }

  /**
   * Constructs an empty Item object. This constructor is typically used for
   * reading items from Item.JSON and displaying them.
   */
  public Item() {
    super();
  }

  //Getters and setters\\
  /**
   * Returns the price of the item as a string representation.
   *
   * @return The price of the item as a string.
   */
  public String priceToString() {
    return getPrice().toString();
  }

  /**
   * Retrieves the price of the item.
   *
   * @return The price of the item as a Double.
   */
  public Double getPrice() {
    return price;
  }

  /**
   * Retrieves the name of the item.
   *
   * @return The name of the item as a String.
   */
  public String getName() {
    return name;
  }

  /**
   * Retrieves the URL or path to the item's image.
   *
   * @return The URL or path to the item's image as a String.
   */
  public String getUrl() {
    return url;
  }

  /**
   * Retrieves the unique identifier of the item.
   *
   * @return The unique identifier of the item as an integer.
   */
  public int getId() {
    return id;
  }

  /**
   * Retrieves the description of the item.
   *
   * @return The description of the item as a String.
   */
  public String getDescription() {
    return description;
  }
}


