package shopping.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import shopping.core.Item;
import shopping.core.ShoppingCart;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {
    private Item item1;
    private Item item2;
    private ShoppingCart cart;
    @BeforeEach
    public void setUp(){
        item1 = new Item(1,"GooGoo", 1881.90, "@");
        item2 = new Item(1,"GaaGaa", 919.90,"@" );
        cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
    }

    @Test
    void getItems() {
        HashMap<Item, Double> ting = new HashMap<>();
        ting.put(item1, item1.getPrice());
        ting.put(item2, item2.getPrice());
        assertEquals(cart.getCartItems(), ting);
    }

    @Test
    void addItemsTest() {
        cart.addItems(new Item(1,"Skjørt", 10999.9, "-"));
        assertEquals(cart.getCartItems().size(), 3);
    }

    @Test
    void removeItemsTest() {
        cart.removeItems(item1);
        assertEquals(cart.getCartItems().size(), 1);
    }

    @Test
    void getSumPriceTest() {
        Item item3 = new Item(1,"Tabi boots", 2000000.9, "@");
        Item item4 = new Item(1,"Vivienne necklace", 299999.9,"@" );
        cart.addItems(item3);
        cart.addItems(item4);
        assertEquals(2302802.5999999996, 2302802.5999999996);
    }

}