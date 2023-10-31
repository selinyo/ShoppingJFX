package shopping.core;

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
         item1 = new Item(1,"GooGoo",1881.00, "@" ,"hehfhf");
         item2 = new Item(1,"GaaGaa",919.00, "@" ,"siofdj");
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
    @Test
    void getUrl() {
        assertEquals("@",item1.getUrl());
        assertEquals("@",item2.getUrl());
    }
    @Test
    void getId() {
        assertEquals(1,item1.getId());
        assertEquals(1,item2.getId());
    }
    @Test
    void priceToString(){
        assertEquals("1881.0",item1.priceToString());
        assertEquals("919.0",item2.priceToString());
    }
    
}