package shopping.rest;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemSerializer;
import shopping.util.JsonManager;

/**
 * Class containing methods that is used by
 * ShoppingBootController.java. The client class, RestApiAccess utilizes
 * the methods in this class through the controller.
 */

@Service
public class ShoppingBootService {

  //Paths to user's current directory, Item.json and Receipt.json
  private static final String currentDirectory
          = new File((System.getProperty("user.dir"))).getParent();
  private static final String itemPath
          = "/fxutil/src/main/resources/shopping/util/Item.json";
  private static final String receiptPath
          = "/fxutil/src/main/resources/shopping/util/Receipt.json";

  //Instances of JsonManager and ItemSerializer
  private final JsonManager manager = new JsonManager();
  private final ItemSerializer serializer = manager.getSerializer();

  public ShoppingBootService() {}

  /**
   * Gets the Map with ShoppingCart object contents.
   *
   * @return Map from the ItemDeserializer
   * @throws IOException if IOException is caught
   */
  public Map<LocalDateTime, List<Item>> getReceiptMap() throws IOException {
    return manager.getDeserializer().getItemList(new File(currentDirectory + receiptPath));
  }

  /**
   * Gets the Map with ShoppingCart object contents from the test JSON file.
   *
   * @return Map from the ItemDeserializer
   * @throws IOException if IOException is caught
   */
  public Map<LocalDateTime, List<Item>> getTestReceiptMap() throws IOException {
    return manager.getDeserializer().getItemList(new File(currentDirectory
            + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
  }

  /**
   * Gets the Item objects to be displayed in the application.
   *
   * @return array of Item objects
   * @throws IOException if IOException is caught
   */
  public Item[] getDisplayItems() throws IOException {
    return manager.getDeserializer().getItems(new File(currentDirectory + itemPath));
  }

  /**
   * Updates JSON file with a new ShoppingCart object.
   *
   * @param cart ShoppingCart object to be inserted into collection of receipts
   * @throws IOException if IOException is caught
   */
  public void writeReceipt(ShoppingCart cart) throws IOException {
    serializer.writeToFile(cart, new File(currentDirectory + receiptPath));
  }

  /**
   * Updates JSON file with a new Map.
   *
   * @param map Map containing ShoppingCart object to be inserted into collection of receipts
   * @throws IOException if IOException is caught
   */
  public void writeMapToReceipt(Map<LocalDateTime, List<Item>> map) throws IOException {
    serializer.writeMapToFile(map,
           new File(currentDirectory + receiptPath));
  }

  /**
   * Method for sending a POST request
   * to post Item objects for display to the server.
   *
   * @param items array of Items to be displayed
   * @throws IOException if IOException is caught
   */
  public void writeItemList(Item[] items) throws IOException {
    serializer.writeItemFile(items,
            new File(currentDirectory + itemPath));
  }

  /**
   * Method for updating test JSON file with a new ShoppingCart object.
   *
   * @param cart ShoppingCart to be inserted to the test JSON file containing receipts
   * @throws IOException if IOException is caught
   */
  public void writeTestReceipt(ShoppingCart cart) throws IOException {
    serializer.writeToFile(cart, new File(currentDirectory
            + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
  }
}