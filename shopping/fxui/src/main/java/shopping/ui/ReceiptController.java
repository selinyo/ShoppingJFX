package shopping.ui;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import javafx.application.Platform;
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
import shopping.json.ItemDeserializer;
import shopping.util.RestApiAccess;

/**
 * Controller for managing and displaying receipts in the application.
 */
public class ReceiptController {

  //Attributes\\
  @FXML
  public TableView receiptTable;
  @FXML
  public TableView selectedReceiptTable;
  @FXML
  public TableColumn receiptTableDate;
  @FXML
  public TableColumn receiptTableSum;
  @FXML
  public TableColumn selectedReceiptPrice;
  @FXML
  public TableColumn selectedReceiptName;
  @FXML
  public Text sumField;
  @FXML
  public Text dateField;
  @FXML
  private Button returnButton;

  //Instance of other classes\\
  private ShoppingCart newCart;

  private Boolean bool;


	//Getters and setters\\
  public TableView getReceiptTable() {
    return receiptTable;
  }
  public TableColumn getReceiptTableDate() {
    return receiptTableDate;
  }
  public TableView getSelectedReceiptTable() {
    return selectedReceiptTable;
  }
  public ShoppingCart getNewCart() {
    return newCart;
  }
  public ShoppingCart setNewCart(ShoppingCart cart) {
    return newCart = cart;
  }
  public Map<LocalDateTime, List<Item>> getMap() throws IOException, URISyntaxException, InterruptedException {
    RestApiAccess access = new RestApiAccess();
    if(!this.getBoolean()) {
      ItemDeserializer itemdes = new ItemDeserializer();
      final String currentDirectory = new File(System.getProperty("user.dir")).getParent();
      final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
      final File reciptFile = new File(currentDirectory + receiptPath);
      return itemdes.getItemList(reciptFile);
    } else {
      return access.getReceipts("/receipt");
  }
}

  public void setBoolean(Boolean bool) {
    this.bool = bool;
  }

  public Boolean getBoolean() {
    return this.bool;
  }

  //Path to current directory, Receipt.json and full filepath\\


  //Empty list
  private ObservableList<LocalDateTime> timeList = FXCollections.observableArrayList();


  /**
   * Initializes the receipt management view.
   * Populates the receipt TableView and related UI elements with data.
   *
   * @throws IOException If there is an issue with input/output operations.
   */
  public void initialize() throws IOException, URISyntaxException, InterruptedException {
    Platform.runLater(() -> {
      timeList.clear();
      try {
        timeList.addAll(getMap().keySet());
      } catch (IOException | URISyntaxException | InterruptedException e) {
        throw new RuntimeException(e);
      }

        ObservableList<ShoppingCart> receipts = FXCollections.observableArrayList();
      try {
        for (LocalDateTime x : getMap().keySet()) {
          ObservableList<Item> itemz = FXCollections.observableArrayList(getMap().get(x));
          ShoppingCart purchased = new ShoppingCart();
          purchased.setDate(x);
          purchased.setItemList(itemz);
          receipts.add(purchased);
        }
      } catch (IOException | URISyntaxException | InterruptedException e) {
        throw new RuntimeException(e);
      }
        receiptTableDate.setCellValueFactory(new PropertyValueFactory<LocalDateTime, Double>("date"));
      receiptTableSum.setCellValueFactory(new PropertyValueFactory<LocalDateTime, Double>("sumPrice"));
      receiptTable.setItems(receipts);

      receiptTable.refresh();


      ShoppingCart selectedReceipt = (ShoppingCart) receiptTable.getItems().get(0);
      ObservableList<Item> itemList = FXCollections.observableArrayList();
      itemList.addAll(selectedReceipt.getItems());

      selectedReceiptName.setCellValueFactory(new PropertyValueFactory<>("name"));
      selectedReceiptPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

      selectedReceiptTable.setItems(itemList);

      receiptTable.setOnMouseClicked(event -> {
        try {
          selectedReceiptDisplay((ShoppingCart) receiptTable.getSelectionModel().getSelectedItem());
        } catch (IOException | URISyntaxException | InterruptedException e) {
          throw new RuntimeException(e);
        }
      });
      dateField.setText("Date: " + selectedReceipt.getDate());
      sumField.setText(String.valueOf(selectedReceipt.getSumPrice()));
      selectedReceiptTable.refresh();});

  }

  /**
   * Displays a selected receipt's details in the user interface.
   *
   * @param cart          The ShoppingCart object representing the selected receipt to be displayed
   * @throws IOException     If there is an issue with the input/output operations.
   */
  public void selectedReceiptDisplay(ShoppingCart cart) throws IOException, URISyntaxException, InterruptedException {
    ObservableList<Item> itemList = FXCollections.observableArrayList();
    itemList.addAll(getMap().get(cart.getDate()));
    selectedReceiptTable.setItems(itemList);
    dateField.setText("Date: " + cart.getDate());
    sumField.setText(String.valueOf(cart.getSumPrice()));
    selectedReceiptTable.refresh();
  }

  /**
   * Initializes the Shopping.fxml view and switches to it.
   * Sets up the corresponding TableView and its values in the Shopping.fxml view.
   * Ensures the shopping cart remains consistent when switching views.
   *
   * @throws IOException If there is an issue with input/output operations.
   * @throws URISyntaxException If there is an issue with the URI syntax.
   */
  public void functionInitialize() throws IOException, URISyntaxException, InterruptedException {
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Shopping.fxml"));
    Parent root = fxmlLoader.load();
    ShoppingController controller = fxmlLoader.getController();
    Scene scene = new Scene(root);
    Stage stage = (Stage) returnButton.getScene().getWindow();
    stage.setScene(scene);
    stage.show();
    controller.setCart(this.getNewCart());
    controller.displayItems();
    controller.setBoolean(this.getBoolean());

    TableView tableView = controller.getCartTable();
    TableColumn itemCartColumn = controller.getItemCartColumn();
    itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
    TableColumn priceCartColumn = controller.getPriceCartColumn();
    priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    tableView.setItems(controller.getCart().getItems());
    controller.getSumLabel().setText(String.valueOf(controller.getCart().getSumPrice()));
    tableView.refresh();
  }
}
