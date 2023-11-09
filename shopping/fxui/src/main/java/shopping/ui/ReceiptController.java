package shopping.ui;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalTime;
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
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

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
  ShoppingCart newCart;
  final JsonManager manager = new JsonManager();
  final ItemDeserializer itemdes = manager.getDeserializer();

  //Getters and setters\\

  public ShoppingCart getNewCart() {
    return newCart;
  }

  public ShoppingCart setNewCart(ShoppingCart cart) {
    return newCart = cart;
  }

  public Map<LocalTime, List<Item>> getMap() throws IOException {
    return itemdes.getItemList(reciptFile);
  }

  //Path to current directory, Receipt.json and full filepath\\
  private final String currentDirectory = new File(System.getProperty("user.dir")).getParent();
  private final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";
  final File reciptFile = new File(currentDirectory + receiptPath);

  //Empty list
  private ObservableList<LocalTime> timeList = FXCollections.observableArrayList();

  /**
   * Initializes the receipt management view.
   * Populates the receipt TableView and related UI elements with data.
   *
   * @throws IOException If there is an issue with input/output operations.
   */
  public void initialize() throws IOException {
    timeList.clear();
    timeList.addAll(getMap().keySet());

    ObservableList<Receipt> receipts = FXCollections.observableArrayList();
    for (LocalTime x : timeList) {
      receipts.add(new Receipt(x, getMap().get(x).stream().mapToDouble(Item::getPrice).sum()));
    }

    private ShoppingCart newCart;

    receiptTable.refresh();

    Receipt selectedReceipt = (Receipt) receiptTable.getItems().get(0);
    ObservableList<Item> itemList = FXCollections.observableArrayList();
    itemList.addAll(getMap().get(selectedReceipt.getTime()));

    selectedReceiptName.setCellValueFactory(new PropertyValueFactory<>("name"));
    selectedReceiptPrice.setCellValueFactory(new PropertyValueFactory<>("price"));

    selectedReceiptTable.setItems(itemList);

    receiptTable.setOnMouseClicked(event -> {
      try {
        selectedReceiptDisplay((Receipt) receiptTable.getSelectionModel().getSelectedItem());
      } catch (IOException e) {
        throw new RuntimeException(e);
      }
    });
    dateField.setText(String.valueOf("Date: " + selectedReceipt.getTime()));
    sumField.setText(String.valueOf(selectedReceipt.getSum()));
    selectedReceiptTable.refresh();
  }

  /**
   * Displays a selected receipt's details in the user interface.
   *
   * @param receipt          The Receipt object representing the selected receipt to be displayed
   * @throws IOException     If there is an issue with the input/output operations.
   */
  public void selectedReceiptDisplay(Receipt receipt) throws IOException {
    ObservableList<Item> itemList = FXCollections.observableArrayList();
    itemList.addAll(getMap().get(receipt.getTime()));
    selectedReceiptTable.setItems(itemList);
    dateField.setText(String.valueOf("Date: " + receipt.getTime()));
    sumField.setText(String.valueOf(receipt.getSum()));
    selectedReceiptTable.refresh();
  }

    private ObservableList<LocalDateTime> timeList = FXCollections.observableArrayList();


    final private File receiptFile = new File(currentDirectory+receiptPath);
    public Map<LocalDateTime, List<Item>> getMap() throws IOException {
        return itemdes.getItemList(receiptFile);
    };

    public void initialize() throws IOException {

        timeList.clear();
        timeList.addAll(getMap().keySet());

        ObservableList<ShoppingCart> receipts = FXCollections.observableArrayList();
        for(LocalDateTime x: getMap().keySet()){
            ObservableList<Item> itemz = FXCollections.observableArrayList(getMap().get(x));
            ShoppingCart purchased = new ShoppingCart();
            purchased.setDate(x);
            purchased.setItemList(itemz);
            receipts.add(purchased);
        }
        receiptTableDate.setCellValueFactory(new PropertyValueFactory<LocalDateTime, Double>("date"));
        receiptTableSum.setCellValueFactory(new PropertyValueFactory<LocalDateTime,Double>("sumPrice"));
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
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        dateField.setText("Date: "+selectedReceipt.getDate());
        sumField.setText(String.valueOf(selectedReceipt.getSumPrice()));
        selectedReceiptTable.refresh();

    }

    public void selectedReceiptDisplay(ShoppingCart cart) throws IOException {
       // Receipt selectedReceipt = (Receipt) receiptTable.getItems().get(0);
        ObservableList<Item> itemList = FXCollections.observableArrayList();
        itemList.addAll(cart.getItems());
        selectedReceiptTable.setItems(itemList);
        dateField.setText("Date: "+cart.getDate());
        sumField.setText(String.valueOf(cart.getSumPrice()));
        selectedReceiptTable.refresh();
    }


    public void functionInitialize() throws IOException, URISyntaxException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Shopping.fxml"));
        Parent root = fxmlLoader.load();
        ShoppingController controller = fxmlLoader.getController();
        Scene scene = new Scene(root);
        Stage stage = (Stage) returnButton.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
        controller.setCart
                (this.getNewCart());
        controller.displayItems();

        TableView tableView = controller.getCartTable();
        TableColumn itemCartColumn = controller.getItemCartColumn();
        itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        TableColumn priceCartColumn = controller.getPriceCartColumn();
        priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        tableView.setItems(controller.getCart().getItems());
        controller.getSumLabel().setText(String.valueOf(controller.getCart().getSumPrice()));
        tableView.refresh();

    }

    TableView tableView = controller.getCartTable();
    TableColumn itemCartColumn = controller.getItemCartColumn();
    itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
    TableColumn priceCartColumn = controller.getPriceCartColumn();
    priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    tableView.setItems((ObservableList<Item>) controller.getCart().getItems());
    controller.getSumLabel().setText(String.valueOf(controller.getCart().getSumPrice()));
    tableView.refresh();
  }
}