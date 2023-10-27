package shopping.json;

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

public class ItemSerializer{
    final private ObjectMapper ItemMapper = new ObjectMapper();

    final private static String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    public String getItemPath() {
        return itemPath;
    }

    final private static String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
    public String getReceiptPath() {
        return receiptPath;
    }


    public void setCartHash(Map<LocalTime, List<Item>> cartHash) {
        this.cartHash = cartHash;
    }

    public Map<LocalTime, List<Item>> getCartHash() {
        return this.cartHash;
    }

    @JsonSerialize(keyUsing = MapSerializer.class)
    public Map<LocalTime, List<Item>> cartHash = new HashMap<>();



    @JsonSerialize(keyUsing = MapSerializer.class)
    List<Item> itemList;

    @JsonSerialize(keyUsing = MapSerializer.class)
    LocalTime timeCheckout;




    public void writeToFile(ShoppingCart shoppingCart, File file) throws IOException {
            cartHash.put(timeCheckout.now(), shoppingCart.getItems());
            ItemMapper.writeValue(file, cartHash);
    }

    



}
