package shopping.json;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalTime;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

class ItemSerializerTest {

    private Item item1;
    private Item item2;
    private ShoppingCart cart;
    private ItemSerializer itemSerializer;
    private ItemDeserializer itemDeserializer;
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent().toString();
    private String serializePath = "/fxutil/src/main/resources/shopping/util/ItemSerializeTest.json";
    private File serializedFile = new File(currentDirectory+serializePath);
    //private Map<LocalTime, List<Item>> mapOfSerializedItems;
    private List<Item> serializedItems;
    @BeforeEach
    public void setUp() throws IOException {
        System.out.println(currentDirectory);
        item1 = new Item(1,"White Test",10.00, "@" , "adjnkadj");
        item2 = new Item(2,"Black Test",91.00, "@", "kjhfkjfh" );
        cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
        itemSerializer = new ItemSerializer();
        itemDeserializer = new ItemDeserializer();
        itemSerializer.writeToFile(cart,serializedFile);
        System.out.println();
    }

    @Test
    void writeToFile() throws IOException {
             assertTrue(Files.exists(serializedFile.toPath()));
    }

    @Test
    void readFileAndTestForItems() throws IOException {


        Collection<List<Item>> SerializedCollection = itemSerializer.getCartHash().values();
        List<Item> serializedItems = SerializedCollection.iterator().next();

        List<String> nameList = cart.getItems().stream().map(x -> x.getName()).collect(Collectors.toList());
        List<String> serializedNames = serializedItems.stream().map(x -> x.getName()).collect(Collectors.toList());
        assertEquals(nameList,serializedNames);


    }

}





