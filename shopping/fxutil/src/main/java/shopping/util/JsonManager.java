package shopping.util;

import shopping.json.ItemDeserializer;
import shopping.json.ItemSerializer;

import java.io.File;

public class JsonManager {

    private String currentDirectory = System.getProperty("user.dir");
    private String resourcePath = "/shopping/fxutil/src/main/resources/shopping/util/Item.json";
    private ItemSerializer serializer = new ItemSerializer();
    private ItemDeserializer deserializer = new ItemDeserializer();

    public ItemSerializer getSerializer() {
        return serializer;
    }

    public ItemDeserializer getDeserializer() {
        return deserializer;
    }


    public static void main(String[] args) {
        JsonManager jsonManager = new JsonManager();
        System.out.println(jsonManager.currentDirectory);
        System.out.println(jsonManager.resourcePath);
        System.out.println(new File(jsonManager.currentDirectory+jsonManager.resourcePath));

    }



}