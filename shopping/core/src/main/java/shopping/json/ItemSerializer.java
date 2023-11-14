package shopping.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

import shopping.core.Item;
import shopping.core.ShoppingCart;

/**
 * Class for serializing JSON files.
 */
public class ItemSerializer {
  //Instance of ObjectMapper, and paths to Receipt.json and Item.json\\
  private final ObjectMapper itemMapper = new ObjectMapper();
  private static final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
  private static final String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";

  //Attributes initialized as Serializable keys for the ObjectMapper\\
  @JsonSerialize(keyUsing = MapSerializer.class)
  private List<Item> itemList;

  @JsonSerialize(keyUsing = MapSerializer.class)
  private LocalDateTime timeCheckout;

  @JsonSerialize(keyUsing = MapSerializer.class)
  private Map<LocalDateTime, List<Item>> cartHash = new HashMap<>();

  //Setter and getters\\
  public void setCartHash(Map<LocalDateTime, List<Item>> cartHash) {
    this.cartHash = cartHash;
  }

  public Map<LocalDateTime, List<Item>> getCartHash() {
    return this.cartHash;
  }

  public String getItemPath() {
    return itemPath;
  }

  public String getReceiptPath() {
    return receiptPath;
  }

  //--------Methods--------\\

  /**
   * Writes contents of @param shoppingcart
   * as a Map to provided JSON file.
   *
   * @param shoppingCart ShoppingCart object to be written to JSON file
   * @param file         file to be serialized
   */
  public void writeToFile(ShoppingCart shoppingCart, File file) throws IOException {
    LocalDateTime now = LocalDateTime.now();
    shoppingCart.setDate(now);
    cartHash.put(shoppingCart.getDate(), shoppingCart.getItems());
    itemMapper.writeValue(file, cartHash);
  }

  public void insertCartToMap(ShoppingCart cart){
    cartHash.put(cart.getDate(), cart.getItems());
  }

  /**
   * Writes contents of @param map to provided JSON file.
   *
   * @param map  Map to be written to JSON file
   * @param file file to be serialized
   * @throws IOException
   */
  public void writeMapToFile(Map<LocalDateTime, List<Item>> map, File file) throws IOException {
    cartHash.putAll(map);
    itemMapper.writeValue(file, cartHash);
  }

  public void writeItemFile(Item[] items, File file) throws IOException {
    itemMapper.writeValue(file, items);
  }
}
