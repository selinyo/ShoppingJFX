package shopping.ui;

import static java.lang.Double.parseDouble;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.testfx.api.FxAssert.verifyThat;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.control.TableViewMatchers;
import org.testfx.util.WaitForAsyncUtils;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;

/**
 * Test class for testing all methods in ShoppingController.
 */
class ShoppingControllerTest extends ApplicationTest {

  //Attributes
  /**
   * The controller for handling shoppingController
   * related functionality.
   */
  private ShoppingController controller;

  /**
   * JSON manager for handling JSON operations.
   */
  private JsonManager manager;


  //Path to current directory
  /**
   * The path to the current directory.
   */
  private final String currentDirectory = new File(
          System.getProperty("user.dir")).getParent();

  //Path to Item.json
  /**
   * The path to Item.json file.
   */
  private final String itemPath =
          "/fxutil/src/main/resources/shopping/util/Item.json";

  //Magic numbers
  /**
   * The default price for the item in addButtonHandler().
   */
  private static final double ITEM_ID = 300.00;

  //Showing the application
  /**
   * Initializes and displays the main stage of the application.
   * This method is automatically called when the JavaFX application starts.
   *
   * @param stage The primary stage for the application.
   * @throws Exception If an error occurs during the initialization of
   *                    the stage. This exception is allowed to propagate
   *                    up to the JavaFX platform, where it will be
   *                    caught and reported.
   */
  @Override
  public void start(final Stage stage) throws Exception {
    final FXMLLoader loader = new FXMLLoader(
            getClass().getResource("Shopping.fxml"));
    final Parent root = loader.load();
    this.controller = loader.getController();
    this.manager = controller.getManager();
    Scene scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
    controller.displayItems();
  }

  //Getters and setters
  /**
   * Test for the getSumLabel method.
   * Verifies that the sum label updates correctly after
   * interacting with the cart.
   * Compares the sum price calculated from the
   * ShoppingCart with the value from the sum label.
   */
  @Test
  void getSumLabel() {
    WaitForAsyncUtils.waitForFxEvents();
    clickOn("#1");
    WaitForAsyncUtils.waitForFxEvents();
    double price = controller.getCart().getSumPrice();
    double updatePrice = parseDouble(controller.getSumLabel().getText());
    assertEquals(price, updatePrice);
  }

  /**
   * Test for the getCart method.
   * Verifies that the getCart method returns a non-null ShoppingCart.
   */
  @Test
  void getCart() {
    WaitForAsyncUtils.waitForFxEvents();
    assertNotNull(controller.getCart());
  }

  /**
   * Test for the setCart method.
   * Verifies that the setCart method sets a
   * new ShoppingCart and getCart returns a non-null value.
   */
  @Test
  void setCart() {
    WaitForAsyncUtils.waitForFxEvents();
    ShoppingCart newCart = new ShoppingCart();
    controller.setCart(newCart);
    assertNotNull(controller.getCart());
  }

  /**
   * Test for the getCartTable method.
   * Verifies that the TableView remains the
   * same after interacting with it (e.g., clicking on an item).
   */
  @Test
  void getCartTable() {
    WaitForAsyncUtils.waitForFxEvents();
    TableView<Item> tb = controller.getCartTable();
    clickOn("#3");
    WaitForAsyncUtils.waitForFxEvents();
    TableView<Item> updatedTb = controller.getCartTable();
    assertEquals(tb, updatedTb);
  }

  /**
   * Test for the getItemCartColumn method.
   * Verifies that the TableColumn has the correct ID.
   */
  @Test
  void getItemCartColumn() {
    WaitForAsyncUtils.waitForFxEvents();
    String itemCartId = "itemCartColumn";

    TableColumn<Item, String> tb = controller.getItemCartColumn();

    assertEquals(itemCartId, tb.getId());
  }

  /**
   * Test for the getPriceCartColumn method.
   * Verifies that the TableColumn has the correct ID.
   */
  @Test
  void getPriceCartColumn() {
    WaitForAsyncUtils.waitForFxEvents();
    String itemCartId = "priceCartColumn";

    TableColumn<Item, Double> tb = controller.getPriceCartColumn();

    assertEquals(itemCartId, tb.getId());
  }

  //--------Tests--------\\

  /**Test that controller generates the correct JSON items as well images.
   *
   * @throws IOException when there is an issue reading the item data.
   */
  @Test
  public void displayItems() throws IOException {
    ItemDeserializer deserializer = manager.getDeserializer();
    List<Item> items = List.of(deserializer.getItems(
            new File(currentDirectory + itemPath)));

    WaitForAsyncUtils.waitForFxEvents();

    for (Item x : items) {
      String itemUrl = x.getUrl().replace(".", "");
      Node img = lookup("#" + itemUrl).query();
      WaitForAsyncUtils.waitForFxEvents();
      WaitForAsyncUtils.waitForFxEvents();
      assertEquals(itemUrl, img.getId());
    }
  }

  /**
   * Test adding an item to the cart and verifying the change in the cart table.
   */
  @Test
  void addButtonHandler() {
    WaitForAsyncUtils.waitForFxEvents();
    clickOn("#3");
    WaitForAsyncUtils.waitForFxEvents();
    verifyThat("#cartTable",
            TableViewMatchers.containsRow("B. loafers", ITEM_ID));
  }

  /**
   * Test handling an item in the cart, simulating a click and deletion.
   */
  @Test
  void handle() {
    WaitForAsyncUtils.waitForFxEvents();

    clickOn("#1");
    WaitForAsyncUtils.waitForFxEvents();

    TableView<Item> tb = controller.getCartTable();
    TableColumn<Item, String> tbc = controller.getItemCartColumn();
    tb.getSelectionModel().clearAndSelect(0, tbc);

    clickOn(tb);
    WaitForAsyncUtils.waitForFxEvents();

    clickOn("#deleteButton");
    List<Item> deleteList = tb.getItems();

    assertEquals(0, deleteList.size());
  }

  /**
   * Test changing the window to the shopping history
   * and ensuring the date field is present.
   */
  @Test
  void changeWindow() {
    WaitForAsyncUtils.waitForFxEvents();

    Button historyButton = lookup("#historyButton").query();
    clickOn(historyButton);

    Text txt = lookup("#dateField").query();

    assertNotNull(txt);
  }

  /**
   * Test the checkout process, simulating adding items to the cart
   * and checking the item count after checkout.
   */
  @Test
  void checkout() {
    WaitForAsyncUtils.waitForFxEvents();
    clickOn("#2");
    clickOn("#3");

    int item = controller.getCart().getItems().size();
    Button checkout = lookup("#cartButton").query();
    clickOn(checkout);
    WaitForAsyncUtils.waitForFxEvents();
    int itemAfter = controller.getCartTable().getItems().size();
    assertEquals(item - 2, itemAfter);
  }

  @Test
  void sortChoice() throws IOException {
    WaitForAsyncUtils.waitForFxEvents();

    ItemDeserializer deserializer = manager.getDeserializer();
    File itemFile = new File(currentDirectory + itemPath);
    Item[] itemsArray = deserializer.getItems(itemFile);
    final List<Item> itemsDisplay = Arrays.stream(itemsArray).toList();
    List<Item> unsortedList = new ArrayList<>(List.of(itemsArray));

    ComboBox<String> comboBox = lookup("#sortComboBox").query();

    clickOn(comboBox);

    new FxRobot().clickOn("Low to high");

    String selectedItem = comboBox.getSelectionModel().getSelectedItem();

    if ("Alphabetically".equals(selectedItem)) {
      unsortedList.sort(Comparator.comparing(Item::getName));
    } else {
      unsortedList.sort((a, b) -> {
        double aprice = a.getPrice();
        double bprice = b.getPrice();
        return "High to low".equals(selectedItem)
                ? Double.compare(bprice, aprice)
                : Double.compare(aprice, bprice);
      });
    }
    assertNotEquals(itemsDisplay, unsortedList);
  }

  /**
   * Test for searching items based on user input
   * and ensuring the correct matching results.
   *
   * @throws InterruptedException
   *         when there is an issue with thread interruption.
   * @throws IOException          when there is an issue reading item data.
   * @throws URISyntaxException   when there is an issue with the URI syntax.
   */
  @Test
  void searchFromInput() throws
          InterruptedException, IOException, URISyntaxException {
    WaitForAsyncUtils.waitForFxEvents();

    TextField textfield = lookup("#searchInput").query();

    clickOn(textfield).write("Jean");
    String input = textfield.getText();
    System.out.println(input);

    RestApiAccess access = new RestApiAccess();
    final List<Item> itemList = List.of(access.getDisplayItems("/items"));
    List<String> matchItems = itemList.stream().map(Item::getName).toList();
    System.out.println(matchItems);

    assertTrue(matchItems.stream().anyMatch(item -> item.contains(input)));
    assertFalse(matchItems.stream().noneMatch(item -> item.contains(input)));
  }

  /**
   * Test for closing the description pane and ensuring its visibility status.
   */
  @Test
  void closeDescPane() {
    WaitForAsyncUtils.waitForFxEvents();
    FlowPane pane = lookup("#shopContent").query();
    System.out.println(pane.getChildren());
    Node node = pane.getChildren().get(0);
    System.out.println(node);
    clickOn(node);
    WaitForAsyncUtils.waitForFxEvents();
    assertTrue(controller.getDescPane().isVisible());
    assertTrue(lookup("#descPane").query().isVisible());
    Button btn = lookup("#descCloseButton").query();
    clickOn(btn);
    WaitForAsyncUtils.waitForFxEvents();
    assertFalse(lookup("#descPane").query().isVisible());
  }

  /**
   * Test updating the description pane when an item is clicked.
   */
  @Test
  void updateDescPane() {
    WaitForAsyncUtils.waitForFxEvents();
    FlowPane pane = lookup("#shopContent").query();
    Node node = pane.getChildren().get(0);
    clickOn(node);
    WaitForAsyncUtils.waitForFxEvents();
    assertTrue(controller.getDescPane().isVisible());
    assertTrue(lookup("#descPane").query().isVisible());
  }
}
