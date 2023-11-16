package shopping.json;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

class ItemSerializerTest {

  //Attributes

  /**
   * The ShoppingCart used for testing serialization.
   */
  private ShoppingCart cart;

  /**
   * The ItemSerializer instance used for serialization.
   */
  private ItemSerializer itemSerializer;

  //Paths to user's current directory
  /**
   * The path to the user's current directory.
   */
  private final String currentDirectory =
          new File(System.getProperty("user.dir")).getParent();

  //Path to ItemSerializeTest.json
  /**
   * The path to the JSON file used for testing Item serialization.
   */
  private final String serializePath =
            "/fxutil/src/main/resources/shopping/util/ItemSerializeTest.json";
  /**
   * The File object representing the serialized JSON file.
   */
  private final File serializedFile = new
          File(currentDirectory + serializePath);

  //Magic numbers
  /**
   * The default price for the first item.
   */
  private static final double ITEM_ID = 10.00;
  /**
   * The default price for the second item.
   */
  private static final double ITEM_ID2 = 91.00;

  //Initialize test data
  /**
   * Sets up the test environment by initializing test data.
   */
  @BeforeEach
  public void setUp() throws IOException {
    Item item1 = new Item(1, "White Test", ITEM_ID, "@", "adjnkadj");
    Item item2 = new Item(2, "Black Test", ITEM_ID2, "@", "kjhfkjfh");
    cart = new ShoppingCart();
    cart.addItems(item1);
    cart.addItems(item2);
    itemSerializer = new ItemSerializer();
    itemSerializer.writeToFile(cart, serializedFile);
  }

  //--------Tests--------\\

  /**
   * Test that checks that ItemSerializer can
   * access ItemSerializeTest.json.
   */
  @Test
  void writeToFile() {
    assertTrue(Files.exists(serializedFile.toPath()));
  }

  /**
   * Test to see if the correct Item objects have been
   * successfully written to JSON file.
   */
  @Test
  void readFileAndTestForItems() {
    Collection<List<Item>> serializedCollection =
            itemSerializer.getCartHash().values();
    List<Item> serializedItems = serializedCollection.iterator().next();

    List<String> nameList = cart.getItems().stream().map(Item::getName)
            .collect(Collectors.toList());
    List<String> serializedNames = serializedItems.stream().map(Item::getName)
            .collect(Collectors.toList());
    assertEquals(nameList, serializedNames);
  }
}





