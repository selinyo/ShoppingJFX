package shopping.ui;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import javafx.stage.Stage;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;

/**
 * Controller for managing and displaying items in application.
 */
public class ShoppingController {

  //Attributes\\
  private Boolean bool;
  @FXML
  private FlowPane shopContent;
  @FXML
  public Text sumLabel;
  @FXML
  public Button deleteButton;
  @FXML
  public Button cartButton;
  @FXML
  public Button historyButton;
  @FXML
  public TableView<Item> cartTable;
  @FXML
  private TableColumn<Item, String> itemCartColumn;
  @FXML
  private TableColumn<Item, Double> priceCartColumn;
  @FXML
  private ComboBox<String> sortComboBox;

  //Path to current directory, Item.json and Receipt.json\\
  private static final String currentDirectory = (
          System.getProperty("user.dir"));
  private static final String itemPath =
          "/shopping/fxutil/src/main/resources/shopping/util/Item.json";
  private static final String receiptPath =
          "/shopping/fxutil/src/main/resources/shopping/util/Receipt.json";

  //Instance of ShoppingCart.java and JsonManager.java\\
  private ShoppingCart cart = new ShoppingCart();
  private final JsonManager manager = new JsonManager();

  public void setBoolean(Boolean bool) {
    this.bool = bool;
  }

  public Boolean getBoolean() {
    return this.bool;
  }

  //Setters and getters\\
  public void setCart(final ShoppingCart cart) {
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

  /**
   * Reads items from Item.JSON and displays them in the UI.
   *
   * @throws IOException when there is an issue reading the JSON file.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   */
  @FXML
  public void displayItems() throws IOException, URISyntaxException, InterruptedException {
    Platform.runLater(() -> {

    List<Item> itemList;
    if (!getBoolean()) {
      try {
          manager.getSerializer().setCartHash(manager.getDeserializer()
                  .getItemList(new File(new File(currentDirectory).getParent()
                          + "/fxutil/src/main/resources/shopping/util/Item.json")));
          itemList = List.of(manager.getDeserializer().getItems(
                new File(currentDirectory + itemPath)));
        } catch (IOException e) {
          throw new RuntimeException(e);
        }
      } else {
        try {
          RestApiAccess access = new RestApiAccess();
          itemList = List.of(access.getDisplayItems("/items"));
        } catch (IOException | URISyntaxException | InterruptedException e) {
          throw new RuntimeException(e);
        }
      }

      for (Item x : itemList) {
        Pane itemPane;
        try {
          itemPane = createItemPane(x);
        } catch (URISyntaxException | IOException e) {
          throw new RuntimeException(e);
        }
          shopContent.getChildren().add(itemPane);
      }});

  }

  /**
   * Generates new Pane with
   * add button, price label, item image and
   * image label. Displays pop up
   * description of item after clicked.
   *
   * @param x The item for which the pane is created.
   * @return The generated Pane.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   * @throws IOException when there is an issue reading the item data.
   */
  public Pane createItemPane(final Item x)
          throws URISyntaxException, IOException {
    Pane itemPane = new Pane();
    final Popup popup;
    popup = createPopup(x);

    itemPane.setId(x.getName().replaceAll("\\s", ""));
    final Button addButton;
    addButton = addToCartButton(x);
    final Label priceLabel;
    priceLabel = createPriceLabel(x);
    final Label imageLabel;
    imageLabel = createImageLabel(x);

    ImageView itemImage = createItemImageView(x);
    itemImage.setOnMouseClicked(event -> showPopup(popup, itemImage));
    itemImage.setOnMouseEntered(event -> itemImage.setCursor(Cursor.HAND));

    addButton.setLayoutX(itemImage.getLayoutX());
    addButton.setLayoutY(itemImage.getLayoutY() + itemImage.getFitHeight() + 35);
    addButton.setPrefWidth(itemImage.getFitWidth());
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
   *
   * @param x The item for which the button is created.
   * @return The generated "Add to Cart" button.
   */
  private Button addToCartButton(final Item x) {
    Button addButton = new Button("Legg til i handlekurv");
    addButton.setId(String.valueOf(x.getId()));
    addButton.setOnAction(e -> addButtonHandler(x));
    return addButton;
  }

  /**
   * Generates label to item and sets item name to it.
   *
   * @param x The item for which the label is created.
   * @return The generated label.
   */
  private Label createImageLabel(final Item x) {
    Label imageLabel = new Label(x.getName());
    imageLabel.setText(x.getName());
    return imageLabel;
  }

  /**
   * Generates label with item price.
   *
   * @param x The item for which the label is created.
   * @return The generated price label.
   */
  private Label createPriceLabel(final Item x) {
    return new Label(x.priceToString());
  }

  /**
   * Generates ImageView with item image.
   *
   * @param x The item for which the ImageView is created.
   * @return The generated ImageView.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   * @throws IOException when there is an issue reading the item image.
   */
  private ImageView createItemImageView(final Item x)
          throws URISyntaxException, IOException {
    String urlString = x.getUrl();
    URL resourceUrl = new URL(getClass()
            .getResource("/shopping/images/") + urlString);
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
   *
   * @param x The item for which the pop-up is created.
   * @return The generated Popup.
   * @throws MalformedURLException when there is an issue with the URL syntax.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   */
  private Popup createPopup(final Item x)
          throws MalformedURLException, URISyntaxException {
    Popup popup = new Popup();
    popup.setAutoHide(true);
    popup.setX(435);
    popup.setY(250);
    String urlString = x.getUrl();
    URL resourceUrl = new URL(getClass()
            .getResource("/shopping/images/") + urlString);
    String mainPath = resourceUrl.toURI().toString();

    TextArea desc = new TextArea();
    desc.setId("popup");
    ImageView popImg = new ImageView(mainPath);
    popImg.setFitHeight(200);
    popImg.setFitWidth(200);
    popImg.setX(225);
    popImg.setY(50);

    desc.setPrefHeight(300);
    desc.setPrefWidth(450);
    desc.setText(x.getName() + "\n" + x.getPrice() + "kr"
            + "\n" + x.getDescription());
    desc.setEditable(false);
    popup.getContent().addAll(desc, popImg);

    return popup;
  }

  /**
   * Checks if pop up is not showing, and displays if not.
   *
   * @param popup The pop-up to be shown.
   * @param itemImage The ImageView triggering the pop-up.
   */
  private void showPopup(final Popup popup, final ImageView itemImage) {
    if (!popup.isShowing()) {
      popup.show(itemImage.getScene().getWindow());
    }
  }

  /**
   * Deletes selected item from tableview and current ShoppingCart.
   * Refreshes tableview, and updates the total price.
   */
  public void delete() {
    Item selected = cartTable.getSelectionModel().getSelectedItem();
    if (selected != null) {
      getCart().removeItems(selected);
      cartTable.refresh();
      sumLabel.setText(String.valueOf(getCart().getSumPrice()));
    }
  }

  /**
   * Adds new item to current cart and tableview.
   * Updates the total price.
   *
   * @param s The item to be added.
   */
  public void addButtonHandler(final Item s) {
    getCart().addItems(s);
    itemCartColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
    priceCartColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    cartTable.setItems((ObservableList<Item>) getCart().getItems());
    cartTable.refresh();
    sumLabel.setText(String.valueOf(getCart().getSumPrice()));
  }

  /**
   * Loads and switches to Receipt.fxml when "Shopping history" is clicked.
   * Updates ReceiptController to the correct cart.
   *
   * @throws IOException when there is an issue loading the Receipt.fxml file.
   */
  public void changeWindow() throws IOException {
    Boolean bool = this.getBoolean();
    FXMLLoader fxmlLoader = new FXMLLoader(getClass()
            .getResource("Receipt.fxml"));
    Parent root = fxmlLoader.load();
    ReceiptController controller = fxmlLoader.getController();
    Scene scene = new Scene(root);
    Stage stage = (Stage) historyButton.getScene().getWindow();
    stage.setScene(scene);
    stage.show();

    controller.setNewCart(this.getCart());
    controller.setBoolean(bool);
  }

    /**
     * Generates a new ShoppingCart
     * and writes items in current cart to Receipt.json.
     * Throws information alert after completed purchase.
     * Throws warning alert if trying to purchase an empty cart.
     * Refreshes tableview after purchase.
     */
    public void checkout() throws IOException, URISyntaxException, InterruptedException {
        RestApiAccess access = new RestApiAccess();
      if (!getCart().getItems().isEmpty()) {
          if(!getBoolean()){
            manager.getSerializer().writeToFile(cart,
                    new File(currentDirectory + receiptPath));
          }else{
            access.putReceipts("/receipt", cart);
          }
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle("Payment complete");
            a.setHeaderText("Thank you for the purchase!");
            a.setContentText("Click " + "\"Shopping history\"" + " to see previous receipt");
            a.show();
					cart = new ShoppingCart();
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

  /**
   * Sorts the item list based on the selected sorting criteria.
   *
   * @throws IOException when there is an issue reading the item data.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   */
  public void sortChoice() throws IOException, URISyntaxException, InterruptedException {
    RestApiAccess access = new RestApiAccess();
    List<Item> unsortedList;
    if(!getBoolean()){
      ItemDeserializer deserializer = new ItemDeserializer();
      unsortedList = new ArrayList<>(List.of(deserializer.getItems(new File(currentDirectory + receiptPath))));
    }else{
     unsortedList = new ArrayList<>(List.of(access.getDisplayItems("/items")));
    }

    String selectedItem = sortComboBox.getSelectionModel().getSelectedItem();

    if ("Alphabetically".equals(selectedItem)) {
      unsortedList.sort(Comparator.comparing(Item::getName));
    } else {
      unsortedList.sort((a, b) -> {
        double aprice = a.getPrice();
        double bprice = b.getPrice();
        return "High to low".equals(selectedItem)
                ? Double.compare(bprice, aprice)
                : Double.compare(aprice, bprice);
      });
    }
    displaySorted(unsortedList);
  }

  /**
   * Displays the sorted list of items in the UI.
   *
   * @param unsortedList The unsorted list of items.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   * @throws IOException when there is an issue reading the item data.
   */
  public void displaySorted(final List<Item> unsortedList)
          throws URISyntaxException, IOException {
    shopContent.getChildren().clear();
    int z = 1;
    for (Item i : unsortedList) {
      Pane sortedPane = createItemPane(i);
      shopContent.getChildren().add(sortedPane);
      z++;
    }
  }
}
