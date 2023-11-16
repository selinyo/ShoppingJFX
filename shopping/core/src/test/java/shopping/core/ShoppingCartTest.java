package shopping.core;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test ShoppingCart class.
 */
class ShoppingCartTest {

  //Attributes

  /**
   * The first test item.
   */
  private Item item1;

  /**
   * The second test item.
   */
  private Item item2;

  /**
   * The ShoppingCart test item.
   */
  private ShoppingCart cart;

  //Magic numbers

  /**
   * The default price for the first item.
   */
  private static final double ITEM_ID = 188.00;

  /**
   * The default price for the second item.
   */
  private static final double ITEM_ID2 = 919.00;

  /**
   * The default price for the third item.
   */
  private static final double ITEM_ID3 = 200.00;


  /**
   * Check cart in addItemsTest().
   */
  private static final int NUM3 = 3;

  /**
   * The default price for the fourth item.
   */
  private static final double ITEM_ID4 = 20.0;

  /**
   * The default price for the fifth item.
   */
  private static final double ITEM_ID5 = 300.0;

  /**
   * Sum of ITEM_ID4 and ITEM_ID5.
   */
  private static final double ITEM_SUM = 320.0;

  //Initialize test data

  /**
   * Sets up the test environment by initializing test data.
   */
  @BeforeEach
  public void setUp() {
    item1 = new Item(1, "GooGoo", ITEM_ID, "@", "gooogo");
    item2 = new Item(1, "GaaGaa", ITEM_ID2, "@", "gaagaa");
    cart = new ShoppingCart();
    cart.addItems(item1);
    cart.addItems(item2);
  }


  /**
   * Test case for the {@link ShoppingCart#getItems()} method.
   */
  @Test
  void getItems() {
    List<Item> ting = new ArrayList<>();
    ting.add(item1);
    ting.add(item2);
    assertEquals(cart.getItems(), ting);
  }

  /**
   * Test case for the {@link ShoppingCart#addItems(Item)} method.
   */
  @Test
  void addItemsTest() {
    cart.addItems(new Item(1, "Skjørt", ITEM_ID3, "-", "--"));
    assertEquals(cart.getItems().size(), NUM3);
  }

  /**
   * Test case for the {@link ShoppingCart#removeItems(Item)} method.
   */
  @Test
  void removeItemsTest() {
    cart.removeItems(item1);
    assertEquals(cart.getItems().size(), 1);
  }

  /**
   * Test case for the {@link ShoppingCart#getSumPrice()} method.
   */
  @Test
  void getSumPriceTest() {
    ShoppingCart newCart = new ShoppingCart();
    Item item3 = new Item(1, "Tabi boots", ITEM_ID4, "@", "--");
    Item item4 = new Item(1, "Vivienne necklace", ITEM_ID5, "@", "---");
    newCart.addItems(item3);
    newCart.addItems(item4);
    assertEquals(ITEM_SUM, newCart.getSumPrice());
  }

  /**
   * Test case for the {@link ShoppingCart#cartItemsAsString()} method.
   */
  @Test
  void cartItemsAsStringTest()  {
    StringBuilder itemString = new StringBuilder();
    for (Item x : cart.getItems())  {
      itemString.append(x.getName()).append(" ")
              .append(x.getPrice()).append(" ");
    }
    assertEquals(itemString.toString(), cart.cartItemsAsString());
  }
}
