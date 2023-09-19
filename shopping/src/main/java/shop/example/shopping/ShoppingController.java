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

        ShoppingCart cart = new ShoppingCart();
        item item1 = new item();
            item1.setItemId(1);
        item item2 = new item();
            item1.setItemId(2);
        item item3 = new item();
            item1.setItemId(3);
        item1.setPrice(123);
        item2.setPrice(500);
        item3.setPrice(400);

        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item2);
        cart.addItems(item3);

        TableView<item> tableView = new TableView();
        TableColumn<item, int>
        System.out.println(cart.getPrice());
        for(int x = 0; x < cart.getCartItems().size(); x++){

        }


    }
}