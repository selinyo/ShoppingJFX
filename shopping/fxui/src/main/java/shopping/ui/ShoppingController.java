package shopping.ui;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.ui.ReceiptController;
import shopping.util.JsonManager;


import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

public class ShoppingController extends AnchorPane {

    public Text getSumLabel() {
        return sumLabel;
    }

    public void setSumLabel(Text sumLabel) {
        this.sumLabel = sumLabel;
    }

    public Text sumLabel;
   // ReceiptController receiptController;

    @FXML
    public TableView<Item> cartTable;
    //private Stage stage;
    @FXML
    public Button deleteButton;

    @FXML
    private Button cartButton;

    public ShoppingCart getCart() {
        return cart;
    }

    public void setCart(ShoppingCart cart) {
        this.cart = cart;
    }

    private ShoppingCart cart = new ShoppingCart();

    @FXML
    private TableColumn<Item,String> itemCartColumn;
    @FXML
    private TableColumn<Item, Double> priceCartColumn;

    @FXML
    private FlowPane shopContent;

    @FXML
    private Button historyButton;

    @FXML
    private AnchorPane ap;

    public JsonManager getManager() {
        return manager;
    }

    public void setManager(JsonManager manager) {
        this.manager = manager;
    }

    private JsonManager manager = new JsonManager();

    private String currentDirectory = new File(System.getProperty("user.dir")).getParent();
    final private static String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    private String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";

    @FXML
    public void displayItems() throws IOException, URISyntaxException {
        System.out.println(currentDirectory);
        System.out.println(new File(currentDirectory + receiptPath));
        manager.getSerializer().setCartHash(manager.getDeserializer().getItemList(new File(currentDirectory+receiptPath)));
        ItemDeserializer deserializer = manager.getDeserializer();

        List<Item> itemList = List.of(deserializer.getItems(new File(currentDirectory+itemPath)));

        int y = 1;

        for(Item x : itemList){
            System.out.println(x.getUrl());
            Pane itemPane = new Pane();
            Popup popup = new Popup();
            popup.setAutoHide(true);


            itemPane.setId(x.getName().replaceAll("\\s", ""));
                Button addButton = new Button("Legg til i Kurv");
                addButton.setId(String.valueOf(x.getId()));

                addButton.setOnAction(e -> addButtonHandler(x));
                Label imageLabel = new Label(x.getName());
                    imageLabel.setText(x.getName());

                Label priceLabel= new Label(x.priceToString());

            String urlString = x.getUrl();
            System.out.println(getClass().getResource("/shopping/images/"+urlString));
                URL resourceUrl = new URL(getClass().getResource("/shopping/images/")+urlString);
                    String mainPath = resourceUrl.toURI().toString();


            ImageView itemImage = new ImageView(mainPath);
            itemImage.setId(x.getUrl().replace(".",""));
                itemImage.setFitWidth(175);
                itemImage.setFitHeight(175);
// egen CSS stylesheet for å legge til alle disse attributtene

             popup.setX(500);
             popup.setY(300);
             TextArea desc = new TextArea();
             ImageView popImg = new ImageView(itemImage.getImage());
             popImg.setFitHeight(80);
             popImg.setFitWidth(80);
            popImg.setX(200);
            popImg.setY(30);

             desc.setPrefHeight(200);
             desc.setPrefWidth(300);
             desc.setText(x.getName() + "\n" + x.getPrice() +"kr" + "\n" + x.getDescription());
             desc.setEditable(false);
             //desc.getChildren().addAll(text, itemImage);

             popup.getContent().addAll(desc, popImg);
                itemImage.setOnMouseEntered(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        itemImage.setCursor(Cursor.HAND);
                    }
                });
                itemImage.setOnMouseClicked(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        if (!popup.isShowing()){
                            popup.show(itemImage.getScene().getWindow());
                        }
                    }
                });

            y++;

            addButton.setLayoutX(itemImage.getLayoutX());
                addButton.setLayoutY(itemImage.getLayoutY());
            imageLabel.setLayoutX(itemImage.getLayoutX() + itemImage.getFitWidth()/2 );
                imageLabel.setLayoutY(itemImage.getLayoutY()+ itemImage.getFitHeight());
            priceLabel.setLayoutX(itemImage.getLayoutX());
                priceLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());

            itemPane.getChildren().addAll(itemImage,imageLabel,addButton,priceLabel);

            shopContent.getChildren().add(itemPane);

            deleteButton.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent actionEvent) {
                    Item selected = cartTable.getSelectionModel().getSelectedItem();
                    if(selected !=null){
                        getCart().removeItems(selected);
                        cartTable.refresh();
                        sumLabel.setText(String.valueOf(getCart().getSumPrice()));
                    }
                }
            });

        }
    }

    public TableView<Item> getCartTable() {
        return cartTable;
    }

    public void setCartTable(TableView<Item> cartTable) {
        this.cartTable = cartTable;
    }

    public TableColumn<Item, String> getItemCartColumn() {
        return itemCartColumn;
    }

    public void setItemCartColumn(TableColumn<Item, String> itemCartColumn) {
        this.itemCartColumn = itemCartColumn;
    }

    public TableColumn<Item, Double> getPriceCartColumn() {
        return priceCartColumn;
    }

    public void setPriceCartColumn(TableColumn<Item, Double> priceCartColumn) {
        this.priceCartColumn = priceCartColumn;
    }

    public void addButtonHandler(Item s){
        getCart().addItems(s);
        itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        cartTable.setItems((ObservableList<Item>) getCart().getItems());
        cartTable.refresh();
        sumLabel.setText(String.valueOf(getCart().getSumPrice()));
    }




    public void changeWindow(ActionEvent actionEvent) throws IOException, URISyntaxException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Receipt.fxml"));
        Parent root = fxmlLoader.load();
        ReceiptController controller = fxmlLoader.getController();
        Scene scene = new Scene(root);
        Stage stage = (Stage) historyButton.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
        controller.setNewCart(this.getCart());

    }

    public void checkout(ActionEvent actionEvent) throws IOException {
        try {
            ShoppingCart payCart = new ShoppingCart();
            manager.getSerializer().writeToFile(cart, new File(currentDirectory+receiptPath));
            cart = payCart;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        cartTable.setItems(cart.getItems());
        cartTable.refresh();

        Alert a = new Alert(Alert.AlertType.NONE);
        a.setTitle("Payment finished");
        a.setContentText("Thank you for the purchase! Click Shopping History to see previous receipt");
    }
}