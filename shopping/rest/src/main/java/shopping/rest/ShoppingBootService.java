
package shopping.rest;

import org.springframework.stereotype.Service;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;

import java.io.IOException;

@Service
public class ShoppingBootService{


    private final String currentDirectory = System.getProperty("user.dir");
    private final String resourcePath = "/src/main/resources/shopping/rest/Item.json";

    private RestApiAccess serverConnection;


    public ShoppingBootService() throws IOException {
        JsonManager manager = new JsonManager();
        this.serverConnection = new RestApiAccess();
    }

    /*public Item[] writeItemstoApi(List<Item> list){


    }*/






}