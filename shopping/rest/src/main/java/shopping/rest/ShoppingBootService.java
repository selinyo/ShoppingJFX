
package shopping.rest;

import org.springframework.stereotype.Service;
import shopping.core.Item;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;

@Service
public class ShoppingBootService{


    private final String currentDirectory = System.getProperty("user.dir");
    private final String resourcePath = "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

    private RestApiAccess serverConnection;

    private JsonManager manager = new JsonManager();

    ItemDeserializer deserializer =   manager.getDeserializer();
    public ShoppingBootService() throws IOException {
        JsonManager manager = new JsonManager();
        this.serverConnection = new RestApiAccess();
    }

    public String postReceipt() throws IOException {
       Map<LocalDateTime, List<Item>> map = deserializer.getItemList(new File(currentDirectory + resourcePath));
       return deserializer.writeMapToString(map);

    }
    public Map<LocalDateTime,List<Item>> getReceipt() throws IOException {

        return deserializer.getItemList(new File(currentDirectory + resourcePath));

    }






}