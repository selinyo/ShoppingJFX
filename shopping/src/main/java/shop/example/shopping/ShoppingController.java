package shop.example.shopping;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ShoppingController {
    @FXML
    public MenuBar menuBar;
    @FXML
    public ImageView iconId;
    @FXML
    private Button loginButton;
    @FXML
    private Button cartButton;

    @FXML
    private Pane allPane;

    @FXML private AnchorPane ap;



    @FXML
    public void displayItems() throws IOException {
        ItemReader reader = new ItemReader();
        List<Item> itemList = reader.getItems();
        for(Item x : itemList){
            Pane itemPane = new Pane();
            Button addButton = new Button("Legg til i Kurv");
            Label imageLabel = new Label(x.getName());
            Label priceLabel= new Label(x.priceToString());
            String urlString = x.getUrl();
            System.out.println(urlString.substring(3));
            ImageView itemImage = new ImageView(urlString.substring(3));
            itemPane.getChildren().add(imageLabel);
            itemPane.getChildren().add(itemImage);
            itemPane.getChildren().add(priceLabel);
            itemPane.getChildren().add(addButton);
            ap.getChildren().add(itemPane);
        }
    }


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

        Item item1 = new Item("Hatt", 100.0, ".");

        Item item2 = new Item("Tskjorte",200.0, "-");
        Item item3 = new Item("Kjole",300.0,"2");

        ShoppingCart cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);

        TableView<Item> tableView = new TableView<Item>();
        tableView.setId("tableView");
        tableView.setLayoutX(ap.getWidth());
        tableView.setLayoutY(0);
        TableColumn<Item, Double> itemColumn = new TableColumn<>();
        TableColumn<Item, Double> amountsColumn = new TableColumn<>();
       ;
        HashMap<Item, Double> cartHash = cart.getCartItems();
        // use fully detailed type for Map.Entry<String, String>

        itemColumn.setCellValueFactory(new PropertyValueFactory<Item, Double>("name"));
        amountsColumn.setCellValueFactory(new PropertyValueFactory<Item, Double>("price"));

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

    public static void main(String[] args) throws IOException {

    }

    public void loginClick(ActionEvent actionEvent) {

    }
}