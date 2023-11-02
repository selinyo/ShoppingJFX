package shopping.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.module.SimpleModule;
import shopping.core.Item;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ItemDeserializer extends KeyDeserializer {


    final private ObjectMapper ItemMapper = new ObjectMapper();
    final static private String itemPath = "/fxutil/target/classes/shopping/util/Item.json";

    public String getItemPath() {
        return itemPath;
    }

    final  static String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";

    public String getReceiptPath() {
        return receiptPath;
    }


    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    public Map<LocalDateTime, List<Item>> cartMap = new HashMap<>();

    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    List<Item> itemList;

    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    LocalDateTime timeCheckout;
    public String writeMapToString() throws JsonProcessingException {
        return   ItemMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(cartMap);
    }
    public Map<LocalDateTime, List<Item>> getItemList(File file) throws IOException {
       TypeReference<Map<LocalDateTime, List<Item>>> typeRef = new TypeReference<Map<LocalDateTime, List<Item>>>() {};
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addKeyDeserializer(LocalDateTime.class, new ItemDeserializer());
        ItemMapper.registerModule(simpleModule);
       Map<LocalDateTime, List<Item>> map = ItemMapper.readValue(file, typeRef);

       return map;
    }

    @Override
    public LocalDateTime deserializeKey(String s,
        DeserializationContext deserializationContext) throws IOException{
        return LocalDateTime.parse(s);
    }

    public Item[] getItems(File file) throws IOException {
        Item[] itemList = ItemMapper.readValue(file, Item[].class);
        return itemList;
    }


}
