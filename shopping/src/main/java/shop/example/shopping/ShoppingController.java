package shop.example.shopping;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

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

        Item item1 = new Item("Hatt", ".",100);

        Item item2 = new Item("Tskjorte", "-",200);
        Item item3 = new Item("Kjole","2",300);

        ShoppingCart cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);

        TableView<Item> tableView = new TableView<Item>();
        tableView.setId("tableView");
        tableView.setLayoutX(ap.getWidth());
        tableView.setLayoutY(0);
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
        Label priceLabel = new Label();
        priceLabel.setId("priceLabel");
        priceLabel.setText("Total price:" + cart.getSumPrice());
        priceLabel.setMaxHeight(100);
        priceLabel.setMaxWidth(200);
        priceLabel.setLayoutX(ap.getWidth());
        priceLabel.setLayoutY(500);
        cartPopup.getContent().add(priceLabel);

        Button deleteButton = new Button();
        deleteButton.setId("deleteButton");
        deleteButton.setText("Delete that shit!");
        deleteButton.setMaxHeight(100);
        deleteButton.setMaxWidth(200);
        deleteButton.setLayoutX(ap.getWidth());
        deleteButton.setLayoutY(0);
        cartPopup.getContent().add(deleteButton);
        deleteButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Item selected = tableView.getSelectionModel().getSelectedItem();
                if(selected !=null){
                    cart.removeItems(selected);
                    tableView.refresh();
                    priceLabel.setText("Total price:" + cart.getSumPrice());

                }
            }
        });




    }
}