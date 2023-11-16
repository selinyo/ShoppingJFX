package shopping.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Class for testing JsonManager.java
 */
public class JsonManagerTest {

  //Paths to Item.json and Receipt.json, and instance of JsonManager\\
  private JsonManager manager = new JsonManager();
  private static final String testItemPath
          = "/fxutil/src/main/resources/shopping/util/Item.json";
  private static final String testReceiptPath
          = "/fxutil/src/main/resources/shopping/util/Receipt.json";


  //--------Tests--------\\
  /**
     * Test that JsonManager can access the file paths
     * through the Serializer and Deserializer
     */
  @Test
  public void testPaths() {
      assertEquals(testItemPath, manager.getSerializer().getItemPath());
      assertEquals(testReceiptPath, manager.getDeserializer().getReceiptPath());
  }
}
