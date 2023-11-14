package shopping.ui;

import static java.util.stream.Collectors.toList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

/**
 * Test class for testing all methods in ReceiptController.
 */
class ReceiptControllerTest extends ApplicationTest {

  //Attributes\\
  private ReceiptController controller;
  JsonManager manager = new JsonManager();

  //Path to current directory, Receipt.json and full filepath\\
  private final String currentDirectory = new File(System.getProperty("user.dir")).getParent();
  private static final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
  final File reciptFile = new File(currentDirectory + receiptPath);


  //Showing the application\\
  @Override
  public void start(final Stage stage) throws Exception {
    final FXMLLoader loader = new FXMLLoader(getClass().getResource("Receipt.fxml"));
    final Parent root = loader.load();
    this.controller = loader.getController();
    controller.setBoolean(false);
    stage.setScene(new Scene(root));
    stage.show();

  }

  //Getters and setters\\
  @Test
  void getNewCart() {
    WaitForAsyncUtils.waitForFxEvents();
    ShoppingCart cart = new ShoppingCart();
    assertNotNull(controller.setNewCart(cart));
  }

  @Test
  void setNewCart() {
    WaitForAsyncUtils.waitForFxEvents();
    ShoppingCart newCart = new ShoppingCart();
    controller.setNewCart(newCart);
    assertNotNull(controller.getNewCart());
  }

  @Test
  void getReceiptTable() throws IOException, URISyntaxException, InterruptedException {
    WaitForAsyncUtils.waitForFxEvents();
    TableView tb = controller.getReceiptTable();

    List<Integer> items = controller.getMap().values().stream().map(List::size).toList();
    assertEquals(items.size(), tb.getItems().size());
  }

  @Test
  void getReceiptTableDate() {
    WaitForAsyncUtils.waitForFxEvents();
    String dateId = "receiptTableDate";

    TableColumn tc = controller.getReceiptTableDate();

    assertEquals(dateId, tc.getId());
  }

  @Test
  void getSelectedReceiptTable() throws IOException, URISyntaxException, InterruptedException {
    WaitForAsyncUtils.waitForFxEvents();
    TableView tv = controller.getReceiptTable();

    clickOn(tv);

    WaitForAsyncUtils.waitForFxEvents();

    TableView.TableViewSelectionModel selectionModel = tv.getSelectionModel();
    TableView selectedReceiptTable = controller.getSelectedReceiptTable();
    ShoppingCart selectedCart = (ShoppingCart) selectionModel.getSelectedItem();
    controller.selectedReceiptDisplay(selectedCart);
    TableView selectedReceiptTable2 = controller.getSelectedReceiptTable();

    assertEquals(selectedReceiptTable, selectedReceiptTable2);
  }

  @Test
  void getMap() throws IOException, URISyntaxException, InterruptedException {
    WaitForAsyncUtils.waitForFxEvents();
    ItemDeserializer itemDeserializer = manager.getDeserializer();
    Map<LocalDateTime, List<Item>> correctMap = controller.getMap();
    Map<LocalDateTime, List<Item>> map = itemDeserializer.getItemList(reciptFile);
    List<List<Item>> names = map.values().stream().toList();
    List<List<Item>> names2 = correctMap.values().stream().toList();
    assertEquals(names.stream().map(List::size).collect(toList()),
            names2.stream().map(List::size).collect(toList()));
  }

  //--------Tests--------\\

  /**
   * Test that tableview is generated
   * and with equal size to numbers of items.
   * Verify that receipt(i) has the same date
   * as the controller receipt table view
   * cell date at index i.
   *
   * @throws IOException If there is an issue with input/output operations.
   */
  @Test
  void initialize() throws IOException, URISyntaxException, InterruptedException {
    WaitForAsyncUtils.waitForFxEvents();

    TableView tb = controller.getReceiptTable();

    List<Integer> items = controller.getMap().values().stream().map(List::size).toList();
    assertEquals(items.size(), tb.getItems().size());

    WaitForAsyncUtils.waitForFxEvents();

    ObservableList<ShoppingCart> receipts = FXCollections.observableArrayList();
    Map<LocalDateTime, List<Item>> map = controller.getMap();
    for (LocalDateTime x : map.keySet()) {
      ShoppingCart testPurchase = new ShoppingCart();
      testPurchase.setDate(x);
      receipts.add(testPurchase);
    }
    assertEquals(receipts.get(0).getDate().toString(),
            controller.getReceiptTableDate().getCellData(0).toString());
  }

  /**
   * Test whether the controller's selectedReceiptDisplay
   * method correctly populates the TableView for displaying
   * selected receipts with the expected items.
   * Checks that the expected and displayed item
   * has the same name and price.
   *
   * @throws IOException If there is an issue with input/output operations.
   */
  @Test
  void selectedReceiptDisplay() throws IOException, URISyntaxException, InterruptedException {
    WaitForAsyncUtils.waitForFxEvents();
    TableView tb = controller.getReceiptTable();

    clickOn(tb);

    WaitForAsyncUtils.waitForFxEvents();

    TableView.TableViewSelectionModel selectionModel = tb.getSelectionModel();
    TableView selectedReceiptTable = controller.getSelectedReceiptTable();

    ShoppingCart selectedCart = (ShoppingCart) selectionModel.getSelectedItem();
    controller.selectedReceiptDisplay(selectedCart);

    ObservableList displayedItems = selectedReceiptTable.getItems();
    ObservableList<Item> expectedItems = FXCollections.observableArrayList(selectedCart.getItems());

    for (int i = 0; i < expectedItems.size(); i++) {
      Item expectedItem = expectedItems.get(i);
      Item displayedItem = (Item) displayedItems.get(i);
      assertEquals(expectedItem.getName(), displayedItem.getName());
      assertEquals(expectedItem.getPrice(), displayedItem.getPrice());
    }
  }

  /**
   * Makes a new ShoppingCart cart and sets the current controller to this cart
   * with setNewCart(cart). Test and verify that the ShoppingCart
   * remains the same after clicking the returnButton.
   * Test and verifies Receipt.fxml to Shopping.fxml.
   */
  @Test
  void functionInitialize() {
    WaitForAsyncUtils.waitForFxEvents();
    ShoppingCart cart = new ShoppingCart();
    ShoppingCart cartReceipt = controller.setNewCart(cart);

    Button returnButton = lookup("#returnButton").query();
    clickOn(returnButton);

    WaitForAsyncUtils.waitForFxEvents();

    ShoppingCart shouldBeSameCart = controller.getNewCart();
    assertEquals(cartReceipt, shouldBeSameCart);
  }
}