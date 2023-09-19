package shop.example.shopping;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {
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
    }
    @Test
    void getPrice() {
        assertEquals(1881,item1.getPrice());
        assertEquals(919,item2.getPrice());
    }

    @Test
    void getName() {
        assertEquals("GooGoo",item1.getName());
        assertEquals("GaaGaa",item2.getName());
    }
    
}