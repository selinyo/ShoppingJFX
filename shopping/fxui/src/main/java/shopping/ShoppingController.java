package shopping;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.ui.JsonManager;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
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

    private ShoppingCart cart = new ShoppingCart();

    @FXML
    private Pane allPane;

    @FXML
    private FlowPane shopContent;

    @FXML private AnchorPane ap;

    private JsonManager manager = new JsonManager();
    private String currentDirectory = new File(System.getProperty("user.dir")).getParent();
    private String itemPath = manager.getDeserializer().getItemPath();
    @FXML
    public void displayItems() throws IOException, URISyntaxException {
        ItemDeserializer deserializer = manager.getDeserializer();
        System.out.println(currentDirectory);
        System.out.println(new File(currentDirectory+deserializer.getItemPath()));
        List<Item> itemList = List.of(deserializer.getItems(new File(currentDirectory+itemPath)));

        int y = 1;

        for(Item x : itemList){
            System.out.println(x.getUrl());
            Pane itemPane = new Pane();
                Button addButton = new Button("Legg til i Kurv");
                addButton.setOnAction(e -> addButtonHandler(x));
                Label imageLabel = new Label(x.getName());
                    imageLabel.setText(x.getName());

                Label priceLabel= new Label(x.priceToString());

            String urlString = x.getUrl();
            System.out.println(getClass().getResource("images/"+urlString));
                URL resourceUrl = new URL(getClass().getResource("images/")+urlString);
                    String mainPath = resourceUrl.toURI().toString();


            ImageView itemImage = new ImageView(mainPath);
                itemImage.setFitWidth(350);
                itemImage.setFitHeight(200);
                itemImage.setLayoutX(y*350);
                itemImage.setLayoutY(350);
            y++;

            addButton.setLayoutX(itemImage.getLayoutX());
                addButton.setLayoutY(itemImage.getLayoutY());
            imageLabel.setLayoutX(itemImage.getLayoutX() + itemImage.getFitWidth()/2 );
                imageLabel.setLayoutY(itemImage.getLayoutY()-30);
            priceLabel.setLayoutX(itemImage.getLayoutX());
                priceLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());

            itemPane.getChildren().addAll(itemImage,imageLabel,addButton,priceLabel);

            ap.getChildren().add(itemPane);

        }
    }

    public void addButtonHandler(Item s){
        cart.addItems(s);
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


        TableView<Item> tableView = new TableView<Item>();
        tableView.setId("tableView");
        tableView.setLayoutX(ap.getWidth());
        tableView.setLayoutY(0);
        TableColumn<Item, Double> itemColumn = new TableColumn<>();
        TableColumn<Item, Double> amountsColumn = new TableColumn<>();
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
        System.out.printf("hei");
    }

    public void loginClick(ActionEvent actionEvent) {

    }
}