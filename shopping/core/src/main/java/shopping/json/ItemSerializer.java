package shopping.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import shopping.core.Item;
import shopping.core.ShoppingCart;

/**
 * Class for serializing JSON files.
 */
public class ItemSerializer {

  //Instance of ObjectMapper

  /**
   * ObjectMapper instance for deserialization.
   */
  private final ObjectMapper itemMapper = new ObjectMapper();


  // Paths to JSON files

  /**
   * Path to the JSON file containing items.
   */
  private static final String RECEIPT_PATH =
          "/fxutil/src/main/resources/shopping/util/Item.json";

  //Attributes initialized as Serializable keys for the ObjectMapper

  /**
   * Map representing the shopping cart with date-time
   * as the key and a list of items as the value.
   */
  @JsonSerialize(keyUsing = MapSerializer.class)
  private Map<LocalDateTime, List<Item>> cartHash = new HashMap<>();

  //Setter and getters

  /**
   * Sets the cart hash map.
   *
   * @param cartHashId The cart hash map to set.
   */
  public void setCartHash(final Map<LocalDateTime, List<Item>> cartHashId) {
    this.cartHash = cartHashId;
  }

  /**
   * Gets the cart hash map.
   *
   * @return The cart hash map.
   */
  public Map<LocalDateTime, List<Item>> getCartHash() {
    return this.cartHash;
  }

  /**
   * Gets the path to the JSON file containing items.
   *
   * @return The path to the item JSON file.
   */
  public String getItemPath() {
    return RECEIPT_PATH;
  }

  //--------Methods--------\\

  /**
   * Writes contents of @param shoppingCart.
   * as a Map to provided JSON file.
   *
   * @param shoppingCart ShoppingCart object to be written to JSON file
   * @param file         file to be serialized
   */
  public void writeToFile(final ShoppingCart shoppingCart, final File file)
          throws IOException {
    LocalDateTime now = LocalDateTime.now();
    shoppingCart.setDate(now);
    cartHash.put(shoppingCart.getDate(), shoppingCart.getItems());
    itemMapper.writeValue(file, cartHash);
  }

  /**
   * Inserts the contents of the provided {@code ShoppingCart}
   * object to the existing cartHash map.
   *
   * @param cart The ShoppingCart object to be inserted.
   */
  public void insertCartToMap(final ShoppingCart cart) {
    cartHash.put(cart.getDate(), cart.getItems());
  }

  /**
   * Writes contents of @param map to provided JSON file.
   *
   * @param map  Map to be written to JSON file
   * @param file file to be serialized
   * @throws IOException If an I/O error occurs during serialization.
   */
  public void writeMapToFile(final Map<LocalDateTime, List<Item>> map,
                             final File file) throws IOException {
    cartHash.putAll(map);
    itemMapper.writeValue(file, cartHash);
  }

  /**
   * Writes the contents of the provided array
   * of items to the provided JSON file.
   *
   * @param items The array of items to be written to the JSON file.
   * @param file  The file to be serialized.
   * @throws IOException If an I/O error occurs during serialization.
   */
  public void writeItemFile(final Item[] items,
                            final File file) throws IOException {
    itemMapper.writeValue(file, items);
  }
}
