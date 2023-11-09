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

  //Attributes\\
  private Item item1;
  private Item item2;
  private Item item3;
  private Item item4;
  private ShoppingCart firstCart;
  private ShoppingCart secondCart;
  private Map<LocalDateTime, List<Item>> sampleMap;
  private LocalDateTime firstTime;
  private LocalDateTime secondTime;
  private ItemDeserializer itemDeserializer;

  //Paths to user's current directory and ItemDeSerializeTest.json\\
  private String currentDirectory =
            new File(System.getProperty("user.dir")).getParent().toString();
  private String deserializePath =
          "/fxutil/src/main/resources/shopping/util/ItemDeserializeTest.json";
  private File deserializedFile = new File(currentDirectory + deserializePath);

  /**
     * Set up Map containing two ShoppingCart objects
     * to be used for all tests.
     *
     * @throws IOException due to failed I/O Operation
     */
  @BeforeEach
  public void setUp() throws IOException {

    firstTime = LocalDateTime.parse("2023-10-31T10:47:27.790694600");
    item1 = new Item(1, "White Test", 10.00,  "@", "mooo");
    item2 = new Item(2, "Black Test", 91.00,  "@", "hei");

    secondTime = LocalDateTime.parse("2023-10-31T10:47:27.790694604");
    item3 = new Item(3,  "Orange Test", 100.00,  "@",  "hallo");
    item4 = new Item(4, "Pink Test",  991.00, "@", "meow");
    firstCart = new ShoppingCart();
    firstCart.addItems(item1);
    firstCart.addItems(item2);
    secondCart = new ShoppingCart();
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
    Map<LocalDateTime, List<Item>> readMap = itemDeserializer.getItemList(deserializedFile);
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

    final Map<LocalDateTime, List<Item>> readMap = itemDeserializer.getItemList(deserializedFile);
    ShoppingCart thirdCart = new ShoppingCart();
    thirdCart.addItems(new Item(5, "Rainbow Test", 666.6, "@", "rawr"));
    ItemSerializer serializer = new ItemSerializer();
    serializer.setCartHash(sampleMap);

    File test2Path = new File(currentDirectory
            + "/fxutil/src/main/resources/shopping/util/ItemDeserializeTest2.json");
    serializer.writeToFile(thirdCart, test2Path);
    assertEquals(readMap.size() + 1, itemDeserializer.getItemList(test2Path).size());

  }

    /**
     * Makes a list, sampleList, of Item objects.
     * Test to check if list
     * read by ItemDeserializer contains the same Item objects as
     * sampleList.
     */
  @Test
    public void readItemsFilesForDisplay() throws IOException {

        List<Item> itemList = List.of(itemDeserializer.getItems(new File(currentDirectory
                + "/fxutil/src/main/resources/shopping/util/Item.json")));
        List<Item> sampleList = new ArrayList<>();
        sampleList.add(new Item(1,"Black Boots", 50.00, "Item1.jpeg", "grah"));
        sampleList.add(new Item(2,"White Shirt", 200.00, "Item2.jpeg", "fffj"));
        sampleList.add(new Item(3,"Yui'ki", 100.00, "Item3.jpeg", "fjf"));
    assertEquals(itemList.get(0).getId(), sampleList.get(0).getId());
    }
    }



