package shopping.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.KeyDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.*;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import javafx.util.converter.LocalTimeStringConverter;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.util.*;
import java.time.LocalTime;
public class ItemDeserializer extends KeyDeserializer {


    final private ObjectMapper ItemMapper = new ObjectMapper();

final public File itemJSONfile = new File("C:\\Users\\syedw\\IdeaProjects\\gr2306\\shopping\\fxutil\\src\\main\\resources\\shopping\\util\\Item.json");
    final public File receiptFile = new File("C:\\Users\\syedw\\IdeaProjects\\gr2306\\shopping\\fxutil\\src\\main\\resources\\shopping\\util\\Receipt.json");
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
       Map<LocalTime, List<Item>> map = ItemMapper.readValue(receiptFile, typeRef);

       return map;
    }

    @Override
    public LocalTime deserializeKey(String s,
                                    DeserializationContext deserializationContext) throws IOException {

        return LocalTime.parse(s);
    }

    public Item[] getItems() throws IOException {

        Item[] itemList = ItemMapper.readValue(itemJSONfile, Item[].class);
        return itemList;
    }
    public static void main(String[] args) throws IOException {
        ItemDeserializer deserializer = new ItemDeserializer();
        File file = new File("C:\\Users\\syedw\\IdeaProjects\\gr2306\\shopping\\fxutil\\src\\main\\resources\\shopping\\util\\Receipt.json");

        System.out.println(deserializer.getItemList(file));

        System.out.println(deserializer.getItemList(file).get(LocalTime.parse("15:08:31.023760200")).get(0).getPrice());
        for ( LocalTime key : deserializer.getItemList(file).keySet() ) {
            System.out.println( key );
        }
        System.out.println(List.of(deserializer.getItems()));
    }





}
