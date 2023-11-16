package shopping.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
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

  //Attributes

  /**
   * Type reference for deserializing maps with
   * LocalDateTime keys and lists of items as values.
   */
  private final TypeReference<Map<LocalDateTime, List<Item>>> typeRef =
          new TypeReference<>() {
          };

  //Instance of ObjectMapper

  /**
   * ObjectMapper instance for deserialization.
   */
  private final ObjectMapper itemMapper = new ObjectMapper();

  /**
   * Path to the JSON file containing receipts.
   */
  private static final String RECEIPT_PATH  =
          "/fxutil/src/main/resources/shopping/util/Receipt.json";

  //Getters

  /**
   * Gets the path to the JSON file containing receipts.
   *
   * @return The path to the receipt JSON file.
   */
  public String getReceiptPath() {
    return RECEIPT_PATH;
  }

  //--------Methods--------\\
  /**
     * Returns the contents of input JSON file as a Map,
     * with LocalDateTime as key and list of Item objects as values.
     *
     * @param file file to be deserialized
     * @return map file contents represented as a Map
     */
  public Map<LocalDateTime, List<Item>> getItemList(final File file)
          throws IOException {
    SimpleModule simpleModule = new SimpleModule();
    simpleModule.addKeyDeserializer(LocalDateTime.class,
            new ItemDeserializer());
    itemMapper.registerModule(simpleModule);

    return itemMapper.readValue(file, typeRef);
  }

  /**
     * Modifies ObjectMapper so that it recognizes
     * LocalDateTime as a serializable key, ready for the Map to use.
     */
  @Override
  public LocalDateTime deserializeKey(final String s,
      final DeserializationContext deserializationContext)  {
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
  public String writeMapToString(final Map<LocalDateTime, List<Item>> map)
          throws JsonProcessingException {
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
  public Map<LocalDateTime, List<Item>> writeStringToMap(final String json)
          throws JsonProcessingException {
    SimpleModule simpleModule = new SimpleModule();
    simpleModule.addKeyDeserializer(LocalDateTime.class,
            new ItemDeserializer());
    itemMapper.registerModule(simpleModule);

    return itemMapper.readValue(json, typeRef);
  }
}
