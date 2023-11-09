package shopping.core;

import com.fasterxml.jackson.annotation.JsonValue;
import java.time.LocalDateTime;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Class for containing Item objects.
 */
public class ShoppingCart {

  //Attributes\\
  private LocalDateTime date;
  private Double sumPrice;
  private ObservableList<Item> items = FXCollections.observableArrayList();

  //Setters and getters\\
  public void setItemList(ObservableList<Item> list) {
    this.items = list;
  }

  public ObservableList<Item> getItems() {
    return this.items;
  }

  /**
     * Saves the date of when contents of ObservableList
     * has been purchased.
     *
     * @param time date of purchase
     */
  public void setDate(LocalDateTime time) {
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
    this.sumPrice = items.stream().mapToDouble(Item::getPrice).sum();
    return this.sumPrice;
  }

  //--------Methods--------\\

  /**
     * Adds Item objects to ObservableList.
     *
     * @param item to be added to attribute items
     */
  public void addItems(Item item) {
    items.add(item);
  }

  /**
     * Removes provided Item object from the
     * ObservableList, if it exists.
     *
     * @param item to be removed from attribute items
     */
  public void removeItems(Item item) {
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
