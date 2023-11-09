package shopping.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javafx.scene.text.Text;
import javafx.scene.control.Button;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.*;

public class ReceiptController extends AnchorPane{

    @FXML
    public TableView receiptTable;
    @FXML
    public TableColumn receiptTableDate;
    @FXML
    public TableColumn receiptTableSum;
    @FXML
    public TableView selectedReceiptTable;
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

    public ShoppingCart getNewCart() {
        return newCart;
    }
    public ShoppingCart setNewCart(ShoppingCart cart) {
        return newCart = cart;
    }

    private ShoppingCart newCart;


    @FXML
    private AnchorPane background;

    final private JsonManager manager = new JsonManager();

    final private ItemDeserializer itemdes = manager.getDeserializer();

    public TableView getReceiptTable() {
        return receiptTable;
    }
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent();

    private String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";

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

}