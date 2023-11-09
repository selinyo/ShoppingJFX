package shopping.util;

import shopping.json.ItemDeserializer;
import shopping.json.ItemSerializer;

/**
 * Class for containing ItemSerializer and ItemDeserializer.
 */
public class JsonManager {
  //Path to Item.json and current directory of user\\
  /*private String currentDirectory = System.getProperty("user.dir");
  private String resourcePath = "/src/main/resources/shopping/util/Item.json";*/

  //Instances of ItemSerializer and ItemDeserializer\\
  private ItemSerializer serializer = new ItemSerializer();
  private ItemDeserializer deserializer = new ItemDeserializer();

  //Getters\\
  public ItemSerializer getSerializer() {
    return serializer;
  }

  public ItemDeserializer getDeserializer() {
    return deserializer;
  }
}