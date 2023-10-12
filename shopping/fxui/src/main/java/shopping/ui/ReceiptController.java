package shopping;

import javafx.beans.property.Property;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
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
import javafx.scene.control.ListView;
import shopping.core.Item;
import shopping.core.Receipt;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.ui.JsonManager;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalTime;
import java.util.*;

public class ReceiptController  extends AnchorPane{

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

    ShoppingCart newCart;


    @FXML
    private AnchorPane background;

    final private JsonManager manager = new JsonManager();

    final private ItemDeserializer itemdes = manager.getDeserializer();

    public TableView getReceiptTable() {
        return receiptTable;
    }
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent();
    final private String itemPath = "/fxutil/target/classes/shopping//util/Item.json";
    private String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";

    private ObservableList<LocalTime> timeList = FXCollections.observableArrayList();


    final private File reciptFile = new File(currentDirectory+receiptPath);
    public Map<LocalTime, List<Item>> getMap() throws IOException {
        System.out.println(reciptFile);
        System.out.println(itemdes.getItemList(reciptFile));
        return itemdes.getItemList(reciptFile);
    };

    public void initialize() throws IOException {

        timeList.clear();
        timeList.addAll(getMap().keySet());

        ObservableList<Receipt> receipts = FXCollections.observableArrayList();
        for(LocalTime x: timeList){
            receipts.add(new Receipt(x,getMap().get(x).stream().mapToDouble(Item::getPrice).sum()));

        }
        receiptTableDate.setCellValueFactory(new PropertyValueFactory<LocalTime, Double>("time"));
        receiptTableSum.setCellValueFactory(new PropertyValueFactory<LocalTime,Double>("sum"));
        receiptTable.setItems(receipts);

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
        dateField.setText(String.valueOf("Date: "+selectedReceipt.getTime()));
        sumField.setText(String.valueOf(selectedReceipt.getSum()));
        selectedReceiptTable.refresh();



    }

    public void selectedReceiptDisplay(Receipt r) throws IOException {
       // Receipt selectedReceipt = (Receipt) receiptTable.getItems().get(0);
        ObservableList<Item> itemList = FXCollections.observableArrayList();
        itemList.addAll(getMap().get(r.getTime()));
        selectedReceiptTable.setItems(itemList);
        dateField.setText(String.valueOf("Date: "+r.getTime()));
        sumField.setText(String.valueOf(r.getSum()));
        selectedReceiptTable.refresh();
    }


    public void functionInitialize() throws IOException, URISyntaxException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/shopping/Shopping.fxml"));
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
        tableView.setItems((ObservableList<Item>) controller.getCart().getItems());
        controller.getSumLabel().setText(String.valueOf(controller.getCart().getSumPrice()));
        tableView.refresh();

    }

}