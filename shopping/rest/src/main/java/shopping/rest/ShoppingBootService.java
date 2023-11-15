package shopping.rest;

import org.springframework.stereotype.Service;
import shopping.core.Item;
import shopping.json.ItemSerializer;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;
import shopping.core.ShoppingCart;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
@Service
public class ShoppingBootService{
  private static final String currentDirectory =  new File((System.getProperty("user.dir"))).getParent();
  private static final String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
  private static final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
  private RestApiAccess serverConnection;
  private JsonManager manager = new JsonManager();
  private Map<LocalDateTime, List<Item>> map;
  private Item[] items;

  private ItemSerializer serializer = manager.getSerializer();

  public ShoppingBootService(){

  }

  public Map<LocalDateTime, List<Item>> getReceiptMap() throws IOException {
    return manager.getDeserializer().getItemList(new File(currentDirectory + receiptPath));
  }
  public Map<LocalDateTime, List<Item>> getTestReceiptMap() throws IOException {
    return manager.getDeserializer().getItemList(new File(currentDirectory + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
  }


  public Item[] getDisplayItems() throws IOException {
    return manager.getDeserializer().getItems(new File(currentDirectory + itemPath));
  }

  public void writeReceipt(ShoppingCart cart) throws IOException {
    serializer.writeToFile(cart, new File(currentDirectory + receiptPath));
  }

  public void writeMapToReceipt(Map<LocalDateTime, List<Item>> map) throws IOException {
   serializer.writeMapToFile(map, new File(currentDirectory + receiptPath));
  }

  public void writeItemList(Item[] items) throws IOException {
    serializer.writeItemFile(items,new File(currentDirectory + itemPath));

  }

  public void writeTestReceipt(ShoppingCart cart) throws IOException {
    serializer.writeToFile(cart, new File(currentDirectory + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
  }
}