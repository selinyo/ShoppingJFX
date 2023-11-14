package shopping.util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonManagerTest {

    //Paths to Item.json and Receipt.json, and instance of JsonManager\\
    private JsonManager manager;
    private String testItemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    private String testReceiptPath = "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

    @BeforeEach
    public void setUp(){
        manager = new JsonManager();
    }

    //--------Tests--------\\
    /**
     * Test that JsonManager can access the file paths
     * through the Serializer and Deserializer
     */
    @Test
    public void testPaths(){
        assertEquals(testItemPath, manager.getSerializer().getItemPath());
        assertEquals(testReceiptPath, manager.getDeserializer().getReceiptPath());
    }
}
