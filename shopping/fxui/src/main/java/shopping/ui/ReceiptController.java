package shopping.ui;

import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.util.RestApiAccess;

/**
 * Controller for managing and displaying receipts in the application.
 */
public class ReceiptController {

  //Attribute
  /**
   * Displays all receipts in the form of a TableView.
   */
  @FXML
  private TableView<ShoppingCart> receiptTable;

  /**
   * Displays the date, item names and prices,
   * and sum of the selected receipt from receiptTable.
   */
  @FXML
  private TableView<Item> selectedReceiptTable;

  /**
   * Displays the date and time of the receipt in the tableView receiptTable.
   */
  @FXML
  private TableColumn<LocalDateTime, Double> receiptTableDate;

  /**
   * Displays the sum of the receipt in the tableView receiptTable.
   */
  @FXML
  private TableColumn<LocalDateTime, Double> receiptTableSum;

  /**Displays the price of each item in the selectedReceiptTable.*/
  @FXML
  private TableColumn<Item, String> selectedReceiptPrice;

  /**
   * Displays the name of each item in the selectedReceiptTable.
   */
  @FXML
  private TableColumn<Item, String> selectedReceiptName;

  /**
   * Displays the sum of the selected receipt.
   */
  @FXML
  private Text sumField;

  /**
   * Displays the date of the selected receipt.
   */
  @FXML
  private Text dateField;

  /**
   * Switches the scene back to Shopping.fxml.
   */
  @FXML
  private Button returnButton;

  //Instance of other classes
  /**
   * Stores the content of the ShoppingCart from the Shopping.fxml scene,
   * to keep it for the user.
   */
  private ShoppingCart newCart;

  /**
   * Gives access to REST Api server, to fetch JSON file,
   * in the form of HTTP request and response.
   */
  private final RestApiAccess access = new RestApiAccess();

  /**
   * Formatter for presenting the LocalDateTime, to make it more user-friendly.
   */
  private final DateTimeFormatter formatter
          = DateTimeFormatter.ofPattern("yyyy/MM/dd hh:mm");

  /**
   * Constructor that throws IOException,
   * as is required because RestApiAccess constructor throws IOException.
   */
  public ReceiptController() {  }

  //Getters and setters
  /**
   * Getter for receiptTable.
   *
   * @return receiptTable
   */
  public TableView<ShoppingCart> getReceiptTable() {
    return receiptTable;
  }

  /**
   * Getter for receiptTableDate.
   *
   * @return receiptTableDate
   */
  public TableColumn<LocalDateTime, Double> getReceiptTableDate() {
    return receiptTableDate;
  }

  /**
   * Getter for selectedReceiptTable.
   *
   * @return selectedReceiptTable
   */
  public TableView<Item> getSelectedReceiptTable() {
    return selectedReceiptTable;
  }

  /**
   * Getter for newCart.
   *
   * @return newCart
   */
  public ShoppingCart getNewCart() {
    return newCart;
  }

  /**
   * Setter for newCart.
   *
   * @param cart The shopping cart from the "Shopping.fxml" scene to be set.
   * @return The updated shopping cart (newCart)
   *         after setting the provided cart.
   */
  public ShoppingCart setNewCart(final ShoppingCart cart) {
    newCart = cart;
    return newCart;
  }

  /**
   * Getter for accessing map to receipts from REST api.
   *
   * @return A map where keys are LocalDateTime
   *         timestamps and values are lists of items
   * @throws IOException If an I/O error occurs while
   *                     communicating with the REST API.
   * @throws URISyntaxException If the URI syntax is incorrect.
   * @throws InterruptedException If the operation is interrupted
   *                              while waiting for the result.
   */
  public Map<LocalDateTime, List<Item>> getMap()
          throws IOException, URISyntaxException, InterruptedException {
    return access.getReceipts("/receipt");
  }

  /**
   * Initializes the receipt management view.
   * Populates the receipt TableView and related UI elements with data.
   *
   * @throws IOException If there is an issue with input/output operations.
   */
  public void initialize()
          throws IOException, URISyntaxException, InterruptedException {
    ObservableList<ShoppingCart> receipts
            = FXCollections.observableArrayList();

    for (LocalDateTime x : getMap().keySet()) {
      ObservableList<Item> items
              = FXCollections.observableArrayList(getMap().get(x));
      ShoppingCart purchased = new ShoppingCart();
      purchased.setDate(x);
      purchased.setItemList(items);
      receipts.add(purchased);
    }

    receiptTableDate.setCellValueFactory(new PropertyValueFactory<>("date"));
    receiptTableSum.setCellValueFactory(
            new PropertyValueFactory<>("sumPrice"));
    receiptTable.setItems(receipts);
    receiptTable.refresh();

    ShoppingCart selectedReceipt = receiptTable.getItems().get(0);
    ObservableList<Item> itemList = FXCollections.observableArrayList();
    itemList.addAll(selectedReceipt.getItems());

    selectedReceiptName.setCellValueFactory(
            new PropertyValueFactory<>("name"));
    selectedReceiptPrice.setCellValueFactory(
            new PropertyValueFactory<>("price"));

    selectedReceiptTable.setItems(itemList);

    receiptTable.setOnMouseClicked(event -> {
      try {
        selectedReceiptDisplay(
                receiptTable.getSelectionModel().getSelectedItem());
      } catch (IOException | URISyntaxException | InterruptedException e) {
        throw new RuntimeException(e);
      }
    });
    dateField.setText("Date: " + selectedReceipt.getDate().format(formatter));
    sumField.setText(String.valueOf(selectedReceipt.getSumPrice()));
    selectedReceiptTable.refresh();
  }

  /**
   * Displays a selected receipt's details in the user interface.
   *
   * @param cart The ShoppingCart object representing
   *             the selected receipt to be displayed.
   *
   * @throws IOException If there is an issue with the input/output operations.
   */
  public void selectedReceiptDisplay(final ShoppingCart cart)
          throws IOException, URISyntaxException, InterruptedException {
    ObservableList<Item> itemList = FXCollections.observableArrayList();
    itemList.addAll(getMap().get(cart.getDate()));
    selectedReceiptTable.setItems(itemList);
    dateField.setText("Date: " + cart.getDate().format(formatter));
    sumField.setText(String.valueOf(cart.getSumPrice()));
    selectedReceiptTable.refresh();
  }

  /**
   * Initializes the Shopping.fxml view and switches to it.
   * Sets up the corresponding TableView
   * and its values in the Shopping.fxml view.
   * Ensures the shopping cart remains consistent when switching views.
   *
   * @throws IOException If there is an issue with input/output operations.
   * @throws URISyntaxException If there is an issue with the URI syntax.
   */
  public void functionInitialize()
          throws IOException, URISyntaxException, InterruptedException {
    FXMLLoader fxmlLoader
            = new FXMLLoader(getClass().getResource("Shopping.fxml"));
    Parent root = fxmlLoader.load();
    ShoppingController controller = fxmlLoader.getController();
    Scene scene = new Scene(root);
    Stage stage = (Stage) returnButton.getScene().getWindow();
    stage.setScene(scene);
    stage.show();
    controller.setCart(this.getNewCart());
    controller.displayItems();

    TableView<Item> tableView = controller.getCartTable();
    TableColumn<Item, String> itemCartColumn = controller.getItemCartColumn();
    itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
    TableColumn<Item, Double> priceCartColumn = controller.getPriceCartColumn();
    priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    tableView.setItems(controller.getCart().getItems());
    controller.getSumLabel()
            .setText(String.valueOf(controller.getCart().getSumPrice()));
    tableView.refresh();
  }
}
