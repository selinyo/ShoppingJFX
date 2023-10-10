package shopping.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemSerializer {
    final private ObjectMapper ItemMapper = new ObjectMapper();
   // private Map<LocalTime, List<Item>> cartMap = new HashMap<>();

    File file = new File("C:\\Users\\syedw\\IdeaProjects\\gr2306\\shopping\\fxutil\\src\\main\\resources\\shopping\\util\\Receipt.json");

    @JsonSerialize(keyUsing = MapSerializer.class)
    public Map<LocalTime, List<Item>> cartHash = new HashMap<>();

    @JsonSerialize(keyUsing = MapSerializer.class)
    List<Item> itemList;

    @JsonSerialize(keyUsing = MapSerializer.class)
    LocalTime timeCheckout;




    public void writeToFile(ShoppingCart shoppingCart) throws IOException {
            cartHash.put(timeCheckout.now(), shoppingCart.getItems());
            ItemMapper.writeValue(file, cartHash);
    }

    public static void main(String[] args) throws IOException {
        ItemSerializer serializer = new ItemSerializer();
        File file = new File("C:\\Users\\syedw\\IdeaProjects\\gr2306\\shopping\\fxutil\\src\\main\\resources\\shopping\\util\\Receipt.json");



        Item item1 = new Item(1,"Yuki", 50.00, "nno");
        Item item2 = new Item(9,"Yuki", 99.00, "nno");

        Item item3 = new Item(5,"Yuki", 23.00, "nno");

        Item item4 = new Item(1,"Wahib", 50.00, "nno");
        Item item5 = new Item(9,"Wahib", 99.00, "nno");

        Item item6 = new Item(5,"Wahib", 23.00, "nno");

        ShoppingCart cart = new ShoppingCart();

        ShoppingCart cart1 = new ShoppingCart();


        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);
        serializer.writeToFile(cart);
        //System.out.println(mapper.cartHash);


        cart1.addItems(item4);
        cart1.addItems(item5);
        cart1.addItems(item6);
        serializer.writeToFile(cart1);
    }



}
