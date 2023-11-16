package shopping.json;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

/**
* Test class for ItemDeserializer.java.
*/
public class ItemDeserializeTest {

  //Attributes
  /**
   * Represents a map containing LocalDateTime keys and lists of Item values,
   * used as a sample for testing deserialization.
   */
  private Map<LocalDateTime, List<Item>> sampleMap;

  /**
   * Represents an instance of the ItemDeserializer
   * class used for testing deserialization.
   */
  private ItemDeserializer itemDeserializer;

  //Paths to user's current directory and ItemDeSerializeTest.json

  /**
   * Represents the path to the user's current directory.
   * Obtained by retrieving the parent directory of
   * the current working directory.
   */
  private final String currentDirectory =
          new File(System.getProperty("user.dir")).getParent();

  /**
   * Represents the path to the JSON file used for testing item deserialization.
   * The file is expected to be located at the specified location.
   */
  private final String deserializePath =
          "/fxutil/src/main/resources/shopping/util/ItemDeserializeTest.json";

  /**
   * Represents a File object referring to the deserialization file.
   * The file is constructed by combining the current
   * directory and the deserialize path.
   */
  private final File deserializedFile =
          new File(currentDirectory + deserializePath);

  //Magic numbers
  /**
   * The default price for the first item.
   */
  private static final double ITEM_ID = 10.00;
  /**
   * The default price for the second item.
   */
  private static final double ITEM_ID2 = 91.00;
  /**
   * The default price for the third item.
   */
  private static final double ITEM_ID3 = 100.00;
  /**
   * The default price for the fourth item.
   */
  private static final double ITEM_ID4 = 991.00;

  /**
   * The default price for the fifth item.
   */
  private static final double ITEM_ID5 = 666.66;
  /**
   * The default price for the sixth item.
   */
  private static final double ITEM_ID6 = 50.00;
  /**
   * The default price for the seventh item.
   */
  private static final double ITEM_ID7 = 200.00;
  /**
   * The default price for the eight item.
   */
  private static final double ITEM_ID8 = 100.00;

  /**
   * Used in readFileAndTestForItems()
   * because Item id is 5.
   */
  private static final int ITEM5 = 5;

  /**
   * Used in readItemsFilesForDisplay()
   * because Item id is 3.
   */
  private static final int ITEM3 = 3;

  //Initialize test data
  /**
     * Set up Map containing two ShoppingCart objects
     * to be used for all tests.
     */
  @BeforeEach
  public void setUp() {
    final Item item1 = new Item(1, "White Test", ITEM_ID, "@", "mooo");
    final Item item2 = new Item(2, "Black Test", ITEM_ID2, "@", "hei");
    final Item item3 = new Item(3, "Orange Test", ITEM_ID3, "@", "hallo");
    final Item item4 = new Item(4, "Pink Test", ITEM_ID4, "@", "meow");

    final LocalDateTime firstTime = LocalDateTime
            .parse("2023-10-31T10:47:27.790694600");
    final LocalDateTime secondTime = LocalDateTime
            .parse("2023-10-31T10:47:27.790694604");

    ShoppingCart firstCart = new ShoppingCart();
    firstCart.addItems(item1);
    firstCart.addItems(item2);
    ShoppingCart secondCart = new ShoppingCart();
    secondCart.addItems(item3);
    secondCart.addItems(item4);

    sampleMap = new LinkedHashMap<>();
    sampleMap.put(firstTime, firstCart.getItems());
    sampleMap.put(secondTime, secondCart.getItems());
    itemDeserializer = new ItemDeserializer();
  }

  //--------Tests--------\\

  /**
     * Test to see if output of deserializing JSON file
     * is of object type Map.
     *
     * @throws IOException due to failed I/O Operation
     */
  @Test
    public void checkIfReadFileIsMap() throws IOException {
    Map<LocalDateTime, List<Item>> readMap =
            itemDeserializer.getItemList(deserializedFile);
    assertEquals(sampleMap.getClass(), readMap.getClass());
  }

  /**
   * Test to see if ItemDeserializer can read
   * an updated version of sampleMap.
   *
   * @throws IOException due to failed I/O Operation
   */
  @Test
  public void readFileAndTestForItems() throws IOException {
    final Map<LocalDateTime, List<Item>> readMap =
            itemDeserializer.getItemList(deserializedFile);
    ShoppingCart thirdCart = new ShoppingCart();
    thirdCart.addItems(new Item(ITEM5, "Rainbow Test", ITEM_ID5, "@", "rawr"));
    ItemSerializer serializer = new ItemSerializer();
    serializer.setCartHash(sampleMap);
    File test2Path = new File(currentDirectory
            + "/fxutil/src/main/"
                  + "resources/shopping/util/ItemDeserializeTest2.json");
    serializer.writeToFile(thirdCart, test2Path);
    assertEquals(readMap.size() + 1,
            itemDeserializer.getItemList(test2Path).size());
  }

  /**
   * Makes a list, sampleList, of Item objects.
   * Test to check if list
   * read by ItemDeserializer contains the same Item objects as
   * sampleList.
   *
   * @throws IOException due to failed I/O Operation
   */
  @Test
  public void readItemsFilesForDisplay() throws IOException {
    List<Item> itemList;
    itemList = List.of(itemDeserializer.getItems(new File(currentDirectory
            + "/fxutil/src/main/resources/"
            + "shopping/util/Item.json")));
    List<Item> sampleList = new ArrayList<>();
    sampleList.add(new Item(1, "Black Boots", ITEM_ID6, "Item1.jpeg", "grah"));
    sampleList.add(new Item(2, "White Shirt", ITEM_ID7, "Item2.jpeg", "fffj"));
    sampleList.add(new Item(ITEM3, "Yui'ki", ITEM_ID8, "Item3.jpeg", "fjf"));
    assertEquals(itemList.get(0).getId(), sampleList.get(0).getId());
  }
}



