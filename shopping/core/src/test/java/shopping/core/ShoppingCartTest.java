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
        item1 = new Item(1,"GooGoo", 180.50, "@", "gooogo");
        item2 = new Item(1,"GaaGaa", 900.90,"@" ,"gaagaa");
        cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
    }

    @Test
    void getItems() {
        List<Item> ting = new ArrayList<>();
        ting.add(item1);
        ting.add(item2);
        assertEquals(cart.getItems(), ting);
    }

    @Test
    void addItemsTest() {
        cart.addItems(new Item(1,"Skjørt", 10999.9, "-", "--"));
        assertEquals(cart.getItems().size(), 3);
    }

    @Test
    void removeItemsTest() {
        cart.removeItems(item1);
        assertEquals(cart.getItems().size(), 1);
    }

    @Test
    void getSumPriceTest() {
        ShoppingCart newCart = new ShoppingCart();
        Item item3 = new Item(1,"Tabi boots", 20.0, "@", "--");
        Item item4 = new Item(1,"Vivienne necklace", 300.0,"@","---" );
        newCart.addItems(item3);
        newCart.addItems(item4);
        assertEquals(320.0, newCart.getSumPrice());
    }
    @Test
    void cartItemsAsStringTest(){

        StringBuilder itemString = new StringBuilder();

        for (Item x : cart.getItems()){
            itemString.append(x.getName()).append(" ").append(x.getPrice()).append(" ");
        }
        assertEquals(itemString.toString(),cart.cartItemsAsString().toString());
    }

}