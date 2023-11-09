package shopping.ui;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ShoppingController {

    //Attributes\\
    @FXML
    private FlowPane shopContent;
    @FXML
    public Text sumLabel;
    @FXML
    public Button deleteButton, cartButton, historyButton;
    @FXML
    public TableView<Item> cartTable;
    @FXML
    private TableColumn<Item, String> itemCartColumn;
    @FXML
    private TableColumn<Item, Double> priceCartColumn;
    @FXML
    private ComboBox<String> sortComboBox;

    //Path to current directory, Item.json and Receipt.json \\
    private final String currentDirectory = new File(System.getProperty("user.dir")).getParent();
    final private static String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    private final String receiptPath = "/fxutil/src/main/resources/shopping/util/Receipt.json";

    //Instance of ShoppingCart.java and JsonManager.java\\
    private ShoppingCart cart = new ShoppingCart();
    private final JsonManager manager = new JsonManager();

    //Setters and getters\\
    public void setCart(ShoppingCart cart) {
        this.cart = cart;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public Text getSumLabel() {
        return sumLabel;
    }

    public TableView<Item> getCartTable() {
        return cartTable;
    }

    public TableColumn<Item, String> getItemCartColumn() {
        return itemCartColumn;
    }

    public TableColumn<Item, Double> getPriceCartColumn() {
        return priceCartColumn;
    }

    public JsonManager getManager() {
        return manager;
    }

    //--------Methods--------\\
    /**
     * Reads items from Item.JSON
     * and displays them.
     */
    @FXML
    public void displayItems() throws IOException, URISyntaxException {
        manager.getSerializer().setCartHash(manager.getDeserializer().getItemList(new File(currentDirectory+receiptPath)));
        ItemDeserializer deserializer = manager.getDeserializer();

        List<Item> itemList = List.of(deserializer.getItems(new File(currentDirectory+itemPath)));

        int y = 1;

        for(Item x : itemList) {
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

            Label priceLabel = new Label(x.priceToString());

            String urlString = x.getUrl();
            System.out.println(getClass().getResource("/shopping/images/" + urlString));
            URL resourceUrl = new URL(getClass().getResource("/shopping/images/") + urlString);
            String mainPath = resourceUrl.toURI().toString();

            ImageView itemImage = new ImageView(mainPath);
            itemImage.setId(x.getUrl().replace(".", ""));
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
            desc.setText(x.getName() + "\n" + x.getPrice() + "kr" + "\n" + x.getDescription());
            desc.setEditable(false);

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
                    if (!popup.isShowing()) {
                        popup.show(itemImage.getScene().getWindow());
                    }
                }
            });

            y++;

            addButton.setLayoutX(itemImage.getLayoutX());
            addButton.setLayoutY(itemImage.getLayoutY());
            imageLabel.setLayoutX(itemImage.getLayoutX() + itemImage.getFitWidth() / 2);
            imageLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());
            priceLabel.setLayoutX(itemImage.getLayoutX());
            priceLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());

            itemPane.getChildren().addAll(itemImage, imageLabel, addButton, priceLabel);

            shopContent.getChildren().add(itemPane);
            y++;
        }
    }

    /**
     * Generates new Pane with
     * add button, price label, item image and
     * image label. Displays pop up
     * description of item after clicked.
     */
    private Pane createItemPane(Item x) throws URISyntaxException, IOException {
        Pane itemPane = new Pane();
        Popup popup = createPopup(x);

        itemPane.setId(x.getName().replaceAll("\\s", ""));
        Button addButton = addToCartButton(x);
        Label priceLabel = createPriceLabel(x);
        Label imageLabel = createImageLabel(x);

        ImageView itemImage = createItemImageView(x);
        itemImage.setOnMouseClicked(event -> showPopup(popup, itemImage));
        itemImage.setOnMouseEntered(event -> itemImage.setCursor(Cursor.HAND));

        addButton.setLayoutX(itemImage.getLayoutX());
        addButton.setLayoutY(itemImage.getLayoutY());
        imageLabel.setLayoutX(itemImage.getLayoutX() + itemImage.getFitWidth() / 2);
        imageLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());
        priceLabel.setLayoutX(itemImage.getLayoutX());
        priceLabel.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight());

        itemPane.getChildren().addAll(itemImage, imageLabel, addButton, priceLabel);

        return itemPane;
    }

    /**
     * Generates add button to items.
     * Redirects to addButtonHandler(x)
     * when add button is clicked.
     */
    private Button addToCartButton(Item x) {
        Button addButton = new Button("Legg til i handlekurv");
        addButton.setId(String.valueOf(x.getId()));
        addButton.setOnAction(e -> addButtonHandler(x));

        return addButton;
    }

    /**
     * Generates label
     * to item and sets
     * item name to it.
     */
    private Label createImageLabel(Item x) {
        Label imageLabel = new Label(x.getName());
        imageLabel.setText(x.getName());

        return imageLabel;
    }

    /**
     * Generates label
     * with item price.
     */
    private Label createPriceLabel(Item x) {
        return new Label(x.priceToString());
    }

    /**
     * Generates ImageView
     * with item image.
     */
    private ImageView createItemImageView(Item x) throws URISyntaxException, IOException {
        String urlString = x.getUrl();
        URL resourceUrl = new URL(getClass().getResource("/shopping/images/") + urlString);
        String mainPath = resourceUrl.toURI().toString();

        ImageView itemImage = new ImageView(mainPath);
        itemImage.setId(x.getUrl().replace(".", ""));
        itemImage.setFitWidth(175);
        itemImage.setFitHeight(175);

        return itemImage;
    }

    /**
     * Creates and displays
     * new pop up window with
     * item name, price, description
     * and image.
     */
    private Popup createPopup(Item x) throws MalformedURLException, URISyntaxException {
        Popup popup = new Popup();
        popup.setAutoHide(true);
        popup.setX(500);
        popup.setY(300);

        String urlString = x.getUrl();
        URL resourceUrl = new URL(getClass().getResource("/shopping/images/") + urlString);
        String mainPath = resourceUrl.toURI().toString();

        TextArea desc = new TextArea();
        ImageView popImg = new ImageView(mainPath);
        popImg.setFitHeight(80);
        popImg.setFitWidth(80);
        popImg.setX(200);
        popImg.setY(30);

        desc.setPrefHeight(200);
        desc.setPrefWidth(300);
        desc.setText(x.getName() + "\n" + x.getPrice() + "kr" + "\n" + x.getDescription());
        desc.setEditable(false);

        popup.getContent().addAll(desc, popImg);

        return popup;
    }

    /**
     * Checks if pop up is not showing,
     * and displays if not.
     */
    private void showPopup(Popup popup, ImageView itemImage) {
        if (!popup.isShowing()) {
            popup.show(itemImage.getScene().getWindow());
        }
    }

    /**
     * Deletes selected
     * item from tableview
     * and current ShoppingCart.
     * Refreshes tableview,
     * and updates the
     * total price.
     */
    public void delete() {
        Item selected = cartTable.getSelectionModel().getSelectedItem();
        if (selected!=null) {
            getCart().removeItems(selected);
            cartTable.refresh();
            sumLabel.setText(String.valueOf(getCart().getSumPrice()));
        }
    }

    /**
     * Adds new item to
     * current cart and tableview.
     * Updates the total
     * price.
     */
    public void addButtonHandler(Item s) {
        getCart().addItems(s);
        itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        cartTable.setItems((ObservableList<Item>) getCart().getItems());
        cartTable.refresh();
        sumLabel.setText(String.valueOf(getCart().getSumPrice()));
    }

    /**
     * Loads and switches to Receipt.fxml when
     * "Shopping history" is clicked.
     * Updates ReceiptController to the
     * correct cart.
     */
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

    /**
     * Generates a new ShoppingCart
     * and writes items in current cart to Receipt.json.
     * Throws information alert after completed purchase.
     * Throws warning alert if trying to purchase an empty cart.
     * Refreshes tableview after purchase.
     */
    public void checkout() throws IOException {
        if (!getCart().getItems().isEmpty()) {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle("Payment complete");
            a.setHeaderText("Thank you for the purchase!");
            a.setContentText("Click " + "\"Shopping history\"" + " to see previous receipt");
            a.show();
            ShoppingCart payCart = new ShoppingCart();
            manager.getSerializer().writeToFile(cart, new File(currentDirectory+receiptPath));
            cart = payCart;
        } else {
            Alert a2 = new Alert(Alert.AlertType.WARNING);
            a2.setTitle("Cart is empty");
            a2.setHeaderText("Cannot complete purchase because cart is empty");
            a2.setContentText("");
            a2.show();
        }

        cartTable.setItems(cart.getItems());
        cartTable.refresh();
        sumLabel.setText("0.00");
    }

    public void sortChoice() throws IOException, URISyntaxException {
      ItemDeserializer deserializer = manager.getDeserializer();
      List<Item> unsortedList = new ArrayList<>(List.of(deserializer.getItems(new File(currentDirectory + itemPath))));

      String selectedItem = sortComboBox.getSelectionModel().getSelectedItem();

      if ("Alphabetically".equals(selectedItem)) {
        unsortedList.sort(Comparator.comparing(Item::getName));
      } else {
        unsortedList.sort((a, b) -> {
          double A = a.getPrice();
          double B = b.getPrice();
          return "High to low".equals(selectedItem) ? Double.compare(B, A) : Double.compare(A, B);
        });
      }
      displaySorted(unsortedList);
    }

    public void displaySorted(List<Item> unsortedList) throws URISyntaxException, IOException {
      shopContent.getChildren().clear();
      int z = 1;
      for (Item i : unsortedList) {
        Pane sortedPane = createItemPane(i);
        shopContent.getChildren().add(sortedPane);
        z++;
      }
    }
}