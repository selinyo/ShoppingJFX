package shopping.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test Item class.
 */
class ItemTest {

  //Attributes

  /**
   * The first test item.
   */
  private Item item1;

  /**
   * The second test item.
   */
  private Item item2;

  //Magic numbers

  /**
   * The default price for the first item.
   */
  private static final double ITEM_ID = 188.00;

  /**
   * The default price for the second item.
   */
  private static final double ITEM_ID2 = 919.00;

  //Initialize test data

  /**
   * Sets up the test environment by initializing test data.
   */
  @BeforeEach
  public void setUp() {
    item1 = new Item(1, "GooGoo", ITEM_ID, "@", "hehfhf");
    item2 = new Item(1, "GaaGaa", ITEM_ID2, "@", "siofdj");
    ShoppingCart cart = new ShoppingCart();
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
    assertEquals(ITEM_ID, item1.getPrice());
    assertEquals(ITEM_ID2, item2.getPrice());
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
