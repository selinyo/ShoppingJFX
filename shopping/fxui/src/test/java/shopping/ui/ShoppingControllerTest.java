package shopping.ui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.testfx.matcher.control.TableViewMatchers;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.testfx.util.WaitForAsyncUtils;

import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

import static java.lang.Double.parseDouble;
import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;

class ShoppingControllerTest extends ApplicationTest {

    //Attributes\\
    /** ShoppingController.java
     * generates all necessary attributes
     * for this test
     */
    private ShoppingController controller;

    private JsonManager manager;

    private String currentDirectory = new File(System.getProperty("user.dir")).getParent();

    final private static String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";

    //Showing the application
    @Override
    public void start(final Stage stage) throws Exception {
        final FXMLLoader loader = new FXMLLoader(getClass().getResource("Shopping.fxml"));
        final Parent root = loader.load();
        this.controller = loader.getController();
        this.manager = controller.getManager();
        stage.setScene(new Scene(root));
        stage.show();
        controller.displayItems();
    }

    //--------Tests--------\\
    /**Test that controller generates
     * the correct JSON items
     * as well images
     */
    @Test
    public void displayItems() throws IOException, URISyntaxException {
        ItemDeserializer deserializer = manager.getDeserializer();

        List<Item> items = List.of(deserializer.getItems(new File(currentDirectory+itemPath)));

        WaitForAsyncUtils.waitForFxEvents();

        for (Item i : items) {
            String itemUrl = i.getUrl().replace(".", "");
            Node img = lookup("#"+itemUrl).query();
            WaitForAsyncUtils.waitForFxEvents();
            System.out.println(img);
            clickOn(img);
            WaitForAsyncUtils.waitForFxEvents();
            assertEquals(itemUrl, img.getId());
        }
    }

    /**Test that */
    @Test
    void getSumLabel() {
        WaitForAsyncUtils.waitForFxEvents();
        Text txt = lookup("#sumLabel").query();
        clickOn("#1");
        WaitForAsyncUtils.waitForFxEvents();
        double price = controller.getCart().getSumPrice();
        double updatePrice = parseDouble(controller.getSumLabel().getText());
        assertEquals(price, updatePrice);
    }

    @Test
    void getCart() {
        WaitForAsyncUtils.waitForFxEvents();
        assertNotNull(controller.getCart());
    }

    @Test
    void setCart() {
        WaitForAsyncUtils.waitForFxEvents();
        ShoppingCart newCart = new ShoppingCart();
        controller.setCart(newCart);
        assertNotNull(controller.getCart());
    }

    @Test
    void getCartTable() {
        WaitForAsyncUtils.waitForFxEvents();
        TableView<Item> tb = controller.getCartTable();
        clickOn("#3");
        WaitForAsyncUtils.waitForFxEvents();
        TableView<Item> updatedTb = controller.getCartTable();
        assertEquals(tb, updatedTb);
    }

    @Test
    void getItemCartColumn() {
        WaitForAsyncUtils.waitForFxEvents();
        String itemCartId = "itemCartColumn";

        TableColumn<Item, String> tb = controller.getItemCartColumn();

        assertEquals(itemCartId, tb.getId());
    }

    @Test
    void getPriceCartColumn() {
        WaitForAsyncUtils.waitForFxEvents();
        String itemCartId = "priceCartColumn";

        TableColumn<Item, Double> tb = controller.getPriceCartColumn();

        assertEquals(itemCartId, tb.getId());
    }

    @Test
    void addButtonHandler() {
        WaitForAsyncUtils.waitForFxEvents();
        clickOn("#1");
        WaitForAsyncUtils.waitForFxEvents();
        verifyThat("#cartTable", TableViewMatchers.containsRow("Black Boots", 50.00));
    }

    @Test
    void handle() {
        WaitForAsyncUtils.waitForFxEvents();

        clickOn("#1");

        WaitForAsyncUtils.waitForFxEvents();

        TableView<Item> tb = controller.getCartTable();
        TableColumn tbc = controller.getItemCartColumn();
        tb.getSelectionModel().clearAndSelect(0, tbc);

        clickOn(tb);

        WaitForAsyncUtils.waitForFxEvents();

        clickOn("#deleteButton");
        List<Item> deleteList = tb.getItems();

        assertEquals(1, deleteList.size());
    }

    @Test
    void changeWindow() throws IOException {
        WaitForAsyncUtils.waitForFxEvents();

        Button historyButton = lookup("#historyButton").query();
        clickOn(historyButton);

        Text txt = lookup("#dateField").query();

        assertNotNull(txt);
    }

    //Test
    @Test
    void checkout() {
        WaitForAsyncUtils.waitForFxEvents();
        clickOn("#2");
        clickOn("#3");

        int item = controller.getCart().getItems().size();
        Button checkout = lookup("#cartButton").query();
        clickOn(checkout);
        WaitForAsyncUtils.waitForFxEvents();
        int itemAfter = controller.getCartTable().getItems().size();
        assertEquals(item-2, itemAfter);
    }
}