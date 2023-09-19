package shop.example.shopping;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingControllerTest {
    private Item item1;
    private Item item2;
    private ShoppingCart cart;
    @BeforeEach
    public void setUp(){
        item1 = new Item("GooGoo", "@", 1881);
        item2 = new Item("GaaGaa", "@", 919);
        cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
        in
    }
    @Test
    void loginClick() {
    }

    @Test
    void showCart() {

    }
    @Test
    void deleteTableItem(){

    }
}