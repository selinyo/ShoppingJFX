package shopping.util;
import org.assertj.core.internal.bytebuddy.matcher.CollectionItemMatcher;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;
import shopping.ui.JsonManager;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class JsonManagerTest {
    private JsonManager manager;

    private String testDirectory = new File(System.getProperty("user.dir")).getParent().toString();
    private String testItemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    private String testReceiptPath = "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

    @BeforeEach
    public void setUp(){
        manager = new JsonManager();
    }

    @Test
    public void testPaths(){
        assertEquals(testItemPath, manager.getSerializer().getItemPath());
        assertEquals(testReceiptPath, manager.getDeserializer().getReceiptPath());
    }

    @Test
    public void checkIfFileFound(){
        System.out.println(manager.getJsonFile());
        Assertions.assertTrue(manager.getJsonFile().exists());


    }

}
