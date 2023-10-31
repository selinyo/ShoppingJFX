package shopping.json;

import org.assertj.core.internal.bytebuddy.matcher.CollectionItemMatcher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemDeserializeTest {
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
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent().toString();
    private String deserializePath = "/fxutil/src/main/resources/shopping/util/ItemDeserializeTest.json";
    private File deserializedFile = new File(currentDirectory+deserializePath);
    //private Map<LocalTime, List<Item>> mapOfSerializedItems;
    @BeforeEach
    public void setUp() throws IOException {

        firstTime = LocalDateTime.parse("2023-10-31T10:47:27.790694600");
        item1 = new Item(1,"White Test",10.00, "@" ,"mooo");
        item2 = new Item(2,"Black Test",91.00, "@" ,"hei");

        secondTime = LocalDateTime.parse("2023-10-31T10:47:27.790694604");
        item3 = new Item(3, "Orange Test",100.00, "@", "hallo");
        item4 = new Item(4, "Pink Test", 991.00,"@", "meow");
        firstCart = new ShoppingCart();
        firstCart.addItems(item1);
        firstCart.addItems(item2);
        secondCart = new ShoppingCart();
        secondCart.addItems(item3);
        secondCart.addItems(item4);

        sampleMap = new LinkedHashMap<>();
        sampleMap.put(firstTime,firstCart.getItems());
        sampleMap.put(secondTime,secondCart.getItems());
        itemDeserializer = new ItemDeserializer();


    }
    @Test
    void checkIfReadFileIsMap() throws IOException {
        Map<LocalDateTime, List<Item>> readMap = itemDeserializer.getItemList(deserializedFile);

        assertEquals(sampleMap.getClass(), readMap.getClass());

    }
@Test
    void readFileAndTestForItems() throws IOException {
    Map<LocalDateTime, List<Item>> readMap = itemDeserializer.getItemList(deserializedFile);
    TreeMap<LocalDateTime, List<Item>> sortedMap =
            new TreeMap<LocalDateTime, List<Item>>(readMap);

            System.out.println(sortedMap.descendingMap());
            System.out.println(sampleMap);
            assertEquals(sortedMap.descendingMap(),readMap);


       }

@Test
    void readItemsFilesForDisplay() throws IOException {
        List<Item> itemList = List.of(itemDeserializer.getItems(new File(currentDirectory + "/fxutil/src/main/resources/shopping/util/Item.json")));
        List<Item> sampleList = new ArrayList<>();
        sampleList.add(new Item(1,"Black Boots", 50.00, "Item1.jpeg", "grah"));
    sampleList.add(new Item(2,"White Shirt", 200.00, "Item2.jpeg", "fffj"));
    sampleList.add(new Item(3,"Yui'ki", 100.00, "Item3.jpeg", "fjf"));

}

   }



