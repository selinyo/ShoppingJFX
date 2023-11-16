package shopping.core;

import com.fasterxml.jackson.annotation.JsonValue;
import java.time.LocalDateTime;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Class for containing Item objects.
 */
public class ShoppingCart {

  //Attributes
  /**
   * The date and time when the shopping cart was added.
   */
  private LocalDateTime date;

  /**
   * Empty items list in the shopping cart.
   */
  private ObservableList<Item> items = FXCollections.observableArrayList();

  //Setters and getters
  /**
   * Sets the list of items in the shopping cart.
   *
   * @param list The new list of items to set.
   */
  public void setItemList(final ObservableList<Item> list) {
    this.items = list;
  }

  /**
   * Gets the list of items in the shopping cart.
   *
   * @return The list of items in the shopping cart.
   */
  public ObservableList<Item> getItems() {
    return this.items;
  }

  /**
     * Saves the date of when contents of ObservableList
     * has been purchased.
     *
     * @param time date of purchase
     */
  public void setDate(final LocalDateTime time) {
    this.date = time;
  }

  /**
     * Returns the date of when contents of ObservableList
     * has been purchased.
     *
     * @return LocalDateTime date of purchase
     */
  public LocalDateTime getDate() {
    return this.date;
  }

  /**
     * Returns sum of prices of all Items
     * in the ObservableList.
     *
     * @return double total price of all Item objects
     */
  public double getSumPrice() {
    return items.stream().mapToDouble(Item::getPrice).sum();
  }

  //--------Methods--------\\

  /**
     * Adds Item objects to ObservableList.
     *
     * @param item to be added to attribute items
     */
  public void addItems(final Item item) {
    items.add(item);
  }

  /**
     * Removes provided Item object from the
     * ObservableList, if it exists.
     *
     * @param item to be removed from attribute items
     */
  public void removeItems(final Item item) {
    if (!items.contains(item)) {
      return;
    }
    items.remove(item);
  }

  /**
     * Returns all items in ObservableList
     * as a String.
     *
     * @return String all Item objects in attribute items
     */
  @JsonValue
    public String cartItemsAsString() {
    StringBuilder allItems = new StringBuilder();
    for (Item x : items) {
      allItems.append(x.getName()).append(" ").append(x.getPrice()).append(" ");
    }
    return allItems.toString();
  }
}
