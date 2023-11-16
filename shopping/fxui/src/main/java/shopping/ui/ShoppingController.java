package shopping.ui;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.util.JsonManager;
import shopping.util.RestApiAccess;

/**
 * Controller for managing and displaying items in application.
 */
public class ShoppingController {

  //Attributes\\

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
  @FXML
  private ImageView descImage;
  @FXML
  private Button descCloseButton;
  @FXML
  private Text descText;
  @FXML
  private Pane descPane;
  @FXML
  private TextField searchInput;

  //Path to current directory, Item.json and Receipt.json\\

  //Instance of ShoppingCart.java and JsonManager.java\\
  private ShoppingCart cart = new ShoppingCart();
  private final JsonManager manager = new JsonManager();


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

    RestApiAccess access = new RestApiAccess();
    List<Item> itemList = List.of(access.getDisplayItems("/items"));


    for (Item x : itemList) {
      Pane itemPane;
        itemPane = createItemPane(x);
        shopContent.getChildren().add(itemPane);
    }
  };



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

    itemPane.setId(x.getName().replaceAll("\\s", ""));
    final Button addButton;
    addButton = addToCartButton(x);
    final Label priceLabel;
    priceLabel = createPriceLabel(x);
    final Label imageLabel;
    imageLabel = createImageLabel(x);

    ImageView itemImage = createItemImageView(x);
    itemImage.setOnMouseClicked(event -> {
      try {
        updateDescPane(x);
      } catch (MalformedURLException | URISyntaxException e) {
        throw new RuntimeException(e);
      }
    });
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
    Button addButton = new Button("Add to cart");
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
   * Changes the information in the description pane, and sets it to visible.
   * The pane will contain: item name, price, description and image.
   *
   * @param x The item which the description pane is updated for.
   * @throws MalformedURLException when there is an issue with the URL syntax.
   * @throws URISyntaxException when there is an issue with the URI syntax.
   */
  private void updateDescPane(final Item x) throws MalformedURLException, URISyntaxException {
    String urlString = x.getUrl();
    URL resourceUrl = new URL(getClass()
            .getResource("/shopping/images/") + urlString);
    String mainPath = resourceUrl.toURI().toString();
    descImage.setImage(new Image(mainPath));
    descText.setText(x.getName() + "\n" + x.getPrice() + "kr"
            + "\n\n" + x.getDescription());
    descPane.setVisible(true);
  }


  public Pane getDescPane() {
    return descPane;
  }
  /**
   * Closes the description pane, when descCloseButton is clicked.
   */
  @FXML
  private void closeDescPane()  {
    descPane.setVisible(false);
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
    cartTable.setItems(getCart().getItems());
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
    FXMLLoader fxmlLoader = new FXMLLoader(getClass()
            .getResource("Receipt.fxml"));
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
    public void checkout() throws IOException, URISyntaxException, InterruptedException {
        RestApiAccess access = new RestApiAccess();
      if (!getCart().getItems().isEmpty()) {
            access.putReceipts("/receipt", cart);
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
    List<Item> unsortedList = new ArrayList<>(List.of(access.getDisplayItems("/items")));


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
    for (Item i : unsortedList) {
      Pane sortedPane = createItemPane(i);
      shopContent.getChildren().add(sortedPane);
    }
  }


  /**
   * Searches for items based on the input provided in the search field.
   * If the input is empty or blank, it displays all items.
   * Uses a REST API to retrieve a list of items
   * and filters them based on the input.
   * Displays the matching items in the shop content area as individual panes.
   *
   * @throws IOException if an I/O error occurs while accessing the REST API.
   * @throws URISyntaxException if there is an issue with the URI syntax.
   * @throws InterruptedException if the thread is interrupted during execution.
   */
  public void searchFromInput()
          throws IOException, URISyntaxException, InterruptedException {
    String input = searchInput.getText();
    searchInput.setPromptText("Search for items...");
    searchInput.setFocusTraversable(false);

    if (input.matches("") || input.isEmpty()) {
      displayItems();
    }

    RestApiAccess access = new RestApiAccess();
    List<Item> itemList = List.of(access.getDisplayItems("/items"));
    List<Item> matchItems = itemList.stream().filter(item -> item.getName()
            .toLowerCase().contains(input)).toList();

    shopContent.getChildren().clear();
    for (Item i : matchItems) {
      Pane searchPane = createItemPane(i);
      shopContent.getChildren().add(searchPane);
    }
  }
}





