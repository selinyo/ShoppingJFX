package shopping.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import shopping.core.Item;

/**
 * Class for deserializing JSON files.
 */
public class ItemDeserializer extends KeyDeserializer {
  //Attributes\\
  /**
     * Attributes that need to be defined as custom Serializer keys
     * so that the ObjectMapper can read them.
     */
  @JsonDeserialize(keyUsing = ItemDeserializer.class)
    private Map<LocalDateTime, List<Item>> cartMap;

  @JsonDeserialize(keyUsing = ItemDeserializer.class)
    private List<Item> itemList;

  @JsonDeserialize(keyUsing = ItemDeserializer.class)
    private LocalDateTime timeCheckout;

  //Instance of ObjectMapper\\
  private final ObjectMapper itemMapper = new ObjectMapper();

  //Paths to Item.json and Receipt.json\\
  private static final  String itemPath = "/fxutil/target/classes/shopping/util/Item.json";

  private static final  String receiptPath =
          "/fxutil/src/main/resources/shopping/util/Receipt.json";

  //Getters\\
  public String getReceiptPath() {
    return receiptPath;
  }

  public String getItemPath() {
    return itemPath;
  }

  //--------Methods--------\\
  /**
     * Returns the contents of input JSON file as a Map,
     * with LocalDateTime as key and list of Item objects as values.
     *
     * @param file file to be deserialized
     * @return map file contents represented as a Map
     */
  public Map<LocalDateTime, List<Item>> getItemList(File file) throws IOException {
    TypeReference<Map<LocalDateTime, List<Item>>> typeRef
            = new TypeReference<Map<LocalDateTime, List<Item>>>(){};
    SimpleModule simpleModule = new SimpleModule();
    simpleModule.addKeyDeserializer(LocalDateTime.class, new ItemDeserializer());
    itemMapper.registerModule(simpleModule);
    Map<LocalDateTime, List<Item>> map = itemMapper.readValue(file, typeRef);

    return map;
  }

  /**
     * Modifies ObjectMapper so that it recognizes
     * LocalDateTime as a serializable key, ready for the Map to use.
     */
  @Override
  public LocalDateTime deserializeKey(String s,
      DeserializationContext deserializationContext) throws IOException {
    return LocalDateTime.parse(s);
  }

  /**
     * Method meant for returning contents of
     * Item.json as an array of Item objects.
     *
     * @param file file to be deserialized
     * @return itemList contents of file represented as an Item[] array
     */
  public Item[] getItems(File file) throws IOException {
    Item[] itemList = itemMapper.readValue(file, Item[].class);
    return itemList;
  }
}
