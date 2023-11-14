package shopping.json;

import com.fasterxml.jackson.core.JsonProcessingException;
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

  private final TypeReference<Map<LocalDateTime, List<Item>>> typeRef = new TypeReference<Map<LocalDateTime, List<Item>>>() {};

  //Instance of ObjectMapper\\
  private final ObjectMapper itemMapper = new ObjectMapper();

  //Paths to Item.json and Receipt.json\\
  private static final  String itemPath = "/shopping/fxutil/target/classes/shopping/util/Item.json";

  private static final  String receiptPath =
          "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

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
    SimpleModule simpleModule = new SimpleModule();
    simpleModule.addKeyDeserializer(LocalDateTime.class, new ItemDeserializer());
    itemMapper.registerModule(simpleModule);

    return itemMapper.readValue(file, typeRef);
  }

  /**
     * Modifies ObjectMapper so that it recognizes
     * LocalDateTime as a serializable key, ready for the Map to use.
     */
  @Override
  public LocalDateTime deserializeKey(String s,
      DeserializationContext deserializationContext)  {
    return LocalDateTime.parse(s);
  }

  /**
     * Method meant for returning contents of
     * Item.json as an array of Item objects.
     *
     * @param file file to be deserialized
     * @return itemList contents of file represented as an Item[] array
     */
  public Item[] getItems(final File file) throws IOException {
    return itemMapper.readValue(file, Item[].class);
  }
  /**
   * Method meant for returning contents of
   * Item.json as an array of Item objects.
   *
   * @param json file to be deserialized
   * @return itemList contents of file represented as an Item[] array
   */
  public Item[] getItemsFromString(final String json) throws IOException {
    return itemMapper.readValue(json, Item[].class);
  }

  /**
   * Method meant for returning contents of
   * Item.json as an array of Item objects.
   *
   * @param map file to be deserialized
   * @return itemList contents of file represented as an Item[] array
   */
  public String writeMapToString(final Map<LocalDateTime, List<Item>> map) throws JsonProcessingException {
    return itemMapper.writerWithDefaultPrettyPrinter()
              .writeValueAsString(map);
  }

  /**
   * Method meant for returning contents of
   * Item.json as an array of Item objects.
   *
   * @param json file to be deserialized
   * @return itemList contents of file represented as an Item[] array
   */
  public Map<LocalDateTime, List<Item>> writeStringToMap(final String json) throws JsonProcessingException {
    SimpleModule simpleModule = new SimpleModule();
    simpleModule.addKeyDeserializer(LocalDateTime.class, new ItemDeserializer());
    itemMapper.registerModule(simpleModule);

    return itemMapper.readValue(json, typeRef);
  }
}
