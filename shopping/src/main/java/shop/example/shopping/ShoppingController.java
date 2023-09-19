package shop.example.shopping;

import javafx.event.EventType;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.HashMap;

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
        cart.removeItems(item2);


        TableView<Item> tableView = new TableView();
        TableColumn<Item, Integer> itemColumn = new TableColumn<>();
        cart.getCartItems();

        System.out.println(cart.getPrice());
        for(int x = 0; x < cart.getCartItems().size(); x++){


        }


    }
}