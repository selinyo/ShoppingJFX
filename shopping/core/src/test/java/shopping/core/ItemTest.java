package shopping.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test Item class.
 */
class ItemTest {

  //Attributes\\
  private Item item1;
  private Item item2;
  private ShoppingCart cart;

  //Initialize test data\\
  @BeforeEach
  public void setUp() {
    item1 = new Item(1, "GooGoo", 1881.00, "@", "hehfhf");
    item2 = new Item(1, "GaaGaa", 919.00, "@", "siofdj");
    cart = new ShoppingCart();
    cart.addItems(item1);
    cart.addItems(item2);
  }

  //--------Test methods--------\\

  /**
   * Test the getPrice() method of the Item class by comparing the actual
   * price of item1 and item2 to their expected prices.
   */
  @Test
  void getPrice() {
    assertEquals(1881, item1.getPrice());
    assertEquals(919, item2.getPrice());
  }

  /**
   * Test the getName() method of the Item class by comparing the actual name
   * of item1 and item2 to their expected names.
   */
  @Test
  void getName() {
    assertEquals("GooGoo", item1.getName());
    assertEquals("GaaGaa", item2.getName());
  }

  /**
   * Test the getUrl() method of the Item class by comparing the actual URL of
   * item1 and item2 to their expected URLs.
   */
  @Test
  void getUrl() {
    assertEquals("@", item1.getUrl());
    assertEquals("@", item2.getUrl());
  }

  /**
   * Test the getId() method of the Item class by comparing the actual ID of
   * item1 and item2 to their expected IDs.
   */
  @Test
  void getId() {
    assertEquals(1, item1.getId());
    assertEquals(1, item2.getId());
  }

  /**
   * Test the priceToString() method of the Item class by comparing the string
   * representations of the prices of item1 and item2 to their expected values.
   */
  @Test
  void priceToString() {
    assertEquals("1881.0", item1.priceToString());
    assertEquals("919.0", item2.priceToString());
  }
}