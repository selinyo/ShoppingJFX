package shopping.core;

/**
 * Represents core data of items in a ShoppingCart.
 */
public class Item {

  //Attributes

  /**
   * The name of the item.
   */
  private String name;

  /**
   * The description of the item.
   */
  private String description;

  /**
   * The URL or path to the item's image.
   */
  private String url;

  /**
   * The price of the item.
   */
  private Double price;

  /**
   * The unique identifier for the item.
   */
  private int id;

  //Constructors

  /**
   * Constructs an Item object with the specified attributes.
   *
   * @param idId          The unique identifier for the item.
   * @param nameId        The name of the item.
   * @param priceId       The price of the item.
   * @param urlId         The URL or path to the item's image.
   * @param descriptionId The description of the item.
   */
  public Item(final int idId,
              final String nameId,
              final Double priceId,
              final String urlId,
              final String descriptionId) {
    this.id = idId;
    this.name = nameId;
    this.url = urlId;
    this.price = priceId;
    this.description = descriptionId;
  }

  /**
   * Default constructor for the Item class.
   */
  public Item() {
    super();
  }

  //Getters and setters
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


