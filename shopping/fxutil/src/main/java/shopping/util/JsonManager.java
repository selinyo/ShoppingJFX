package shopping.util;

import shopping.json.ItemDeserializer;
import shopping.json.ItemSerializer;

import java.io.File;

public class JsonManager {

    private String currentDirectory = System.getProperty("user.dir");
    private String resourcePath = "/src/main/resources/shopping/util/Item.json";
    private ItemSerializer serializer = new ItemSerializer();
    private ItemDeserializer deserializer = new ItemDeserializer();

    public ItemSerializer getSerializer() {
        return serializer;
    }

    public ItemDeserializer getDeserializer() {
        return deserializer;
    }

    public File getJsonFile(){
        return new File(currentDirectory+resourcePath);
    }





}