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
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ItemDeserializer extends KeyDeserializer {


    final private ObjectMapper ItemMapper = new ObjectMapper();
    final private String itemPath = "/shopping/fxutil/target/classes/shopping//util/Item.json";

    public String getItemPath() {
        return itemPath;
    }

    final private String receiptPath = "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

    public String getReceiptPath() {
        return receiptPath;
    }


    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    public Map<LocalTime, List<Item>> cartMap = new HashMap<>();

    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    List<Item> itemList;

    @JsonDeserialize(keyUsing = ItemDeserializer.class)
    LocalTime timeCheckout;
    public String writeMapToString() throws JsonProcessingException {
        return   ItemMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(cartMap);
    }
    public Map<LocalTime, List<Item>> getItemList(File file) throws IOException {
       TypeReference<Map<LocalTime, List<Item>>> typeRef = new TypeReference<Map<LocalTime, List<Item>>>() {};
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addKeyDeserializer(LocalTime.class, new ItemDeserializer());
        ItemMapper.registerModule(simpleModule);
       Map<LocalTime, List<Item>> map = ItemMapper.readValue(file, typeRef);

       return map;
    }

    @Override
    public LocalTime deserializeKey(String s,
        DeserializationContext deserializationContext) throws IOException{
        return LocalTime.parse(s);
    }

    public Item[] getItems(File file) throws IOException {
        Item[] itemList = ItemMapper.readValue(file, Item[].class);
        return itemList;
    }


}
