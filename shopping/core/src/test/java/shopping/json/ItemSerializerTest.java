package shopping.json;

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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemSerializerTest {

    //Attributes\\
    private Item item1;
    private Item item2;
    private ShoppingCart cart;
    private ItemSerializer itemSerializer;

    //Paths to user's current directory and ItemSerializeTest.json\\
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent().toString();
    private String serializePath = "/fxutil/src/main/resources/shopping/util/ItemSerializeTest.json";
    private File serializedFile = new File(currentDirectory+serializePath);


    @BeforeEach
    public void setUp() throws IOException {
        item1 = new Item(1,"White Test",10.00, "@" , "adjnkadj");
        item2 = new Item(2,"Black Test",91.00, "@", "kjhfkjfh" );
        cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
        itemSerializer = new ItemSerializer();
        itemSerializer.writeToFile(cart,serializedFile);
    }

    //--------Tests--------\\
    /**
     * Test that checks that ItemSerializer can
     * access ItemSerializeTest.json.
     */
    @Test
    void writeToFile() throws IOException {

        assertTrue(Files.exists(serializedFile.toPath()));
    }

    /**
     * Test to see if the correct Item objects have been
     * successfully written to JSON file.
     */
    @Test
    void readFileAndTestForItems() throws IOException {

        Collection<List<Item>> SerializedCollection = itemSerializer.getCartHash().values();
        List<Item> serializedItems = SerializedCollection.iterator().next();

        List<String> nameList = cart.getItems().stream().map(x -> x.getName()).collect(Collectors.toList());
        List<String> serializedNames = serializedItems.stream().map(x -> x.getName()).collect(Collectors.toList());
        assertEquals(nameList,serializedNames);
    }
}





