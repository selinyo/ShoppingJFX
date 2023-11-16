package shopping.util;

import shopping.json.ItemDeserializer;
import shopping.json.ItemSerializer;

/**
 * Class for containing ItemSerializer and ItemDeserializer.
 */
public class JsonManager {

  //Instances of ItemSerializer and ItemDeserializer\\
  private final ItemSerializer serializer = new ItemSerializer();
  private final ItemDeserializer deserializer = new ItemDeserializer();

  //Getters\\
  public ItemSerializer getSerializer() {
    return serializer;
  }

  public ItemDeserializer getDeserializer() {
    return deserializer;
  }
}