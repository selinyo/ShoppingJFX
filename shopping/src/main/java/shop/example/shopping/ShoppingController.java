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

        Item item1 = new Item("Hatt", ".",100);

        Item item2 = new Item("Tskjorte", "-",200);
        Item item3 = new Item("Kjole","2",300);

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

        itemColumn.setCellValueFactory(new PropertyValueFactory<Item, Integer>("name"));
        amountsColumn.setCellValueFactory(new PropertyValueFactory<Item, Integer>("price"));

        tableView.getColumns().setAll(itemColumn, amountsColumn);
        tableView.setItems(cart.getItems());
        cartPopup.getContent().add(tableView);



    }
}