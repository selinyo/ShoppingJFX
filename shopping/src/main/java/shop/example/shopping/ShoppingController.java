package shop.example.shopping;

import javafx.beans.Observable;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.util.Callback;

import java.util.HashMap;
import java.util.Map;

public class ShoppingController {
    @FXML
    private Button loginButton;
    @FXML
    private Button cartButton;

    @FXML
    private Pane allPane;
    @FXML
    protected void loginClick() {
        loginButton.setText("WOEUIIII!");
    }
    @FXML private AnchorPane ap;
    //Stage stage = ap.getScene().getWindow();

    @FXML
    protected void showCart(){
        Stage stage = (Stage) cartButton.getScene().getWindow();
        //Makes label for popups, and sets its text and style.
        //as well as drawing out content and adding it to popup
        Label cartLabel = new Label("ZA WORDLO");
        Popup cartPopup = new Popup();

        cartLabel.setStyle(" -fx-background-color: white");
        cartPopup.getContent().add(cartLabel);
        // set size of label so popup will accomodate
        cartLabel.setMinWidth(400);
        cartLabel.setMinHeight(540);
        cartLabel.setLayoutX(ap.getWidth());
        cartLabel.setLayoutY(0);
        cartPopup.show(stage);
        cartPopup.setAutoHide(true);

        Item item1 = new Item("Hatt", ".");

        Item item2 = new Item("Tskjorte", "-");
        Item item3 = new Item("Kjole","2");

        ShoppingCart cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);

        TableView<Item> tableView = new TableView<Item>();
        tableView.setLayoutX(960);
        tableView.setLayoutY(500);
        TableColumn<Item, Integer> itemColumn = new TableColumn<>();
        TableColumn<Item, Integer> amountsColumn = new TableColumn<>();
       ;
        HashMap<Item, Integer> cartHash = cart.getCartItems();
        // use fully detailed type for Map.Entry<String, String>
        ObservableList<Item> items = FXCollections.observableArrayList(cartHash.keySet());
       // ObservableList<Integer> litems = FXCollections.observableArrayList(cartHash.values());

        cartHash.keySet().forEach(item -> itemColumn.setCellValueFactory(new PropertyValueFactory<Item,Integer>("name")));

        cartHash.keySet().forEach(key -> amountsColumn.setCellValueFactory(new PropertyValueFactory<Item,Integer>("price")));
        TableColumn<Item,Integer> amountCol = new TableColumn<Item,Integer>("Amounts");
        TableColumn<Map.Entry<String, String>, String> column2 = new TableColumn<>("Value");

        tableView.getColumns().add(itemColumn);
        tableView.getColumns().add(amountsColumn);
        cartPopup.getContent().add(tableView);


    }
}