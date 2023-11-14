package shopping.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.Console;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

/**
 * Test class for testing launch of ShoppingApplication.java.
 */

class ShoppingApplicationTest extends ApplicationTest {

  //Attributes\\
  private ShoppingController controller;
  private JsonManager manager = new JsonManager();

  //Path to current directory and Item.json\\
  private final String currentDirectory =  new File(System.getProperty("user.dir")).getParent();;
  private final String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";

  //Showing the application\\
  @Override
  public void start(final Stage stage) throws Exception {
    WaitForAsyncUtils.waitForFxEvents();
    final FXMLLoader loader = new FXMLLoader(getClass()
            .getResource("Shopping.fxml"));
    final Parent root = loader.load();
    this.controller = loader.getController();
    stage.setScene(new Scene(root));
    stage.show();
    this.controller.setBoolean(false);
    controller.displayItems();
  }

  /**
   * Test method to ensure proper initialization of the controller.
   */
  @Test
  public void testController() {
    WaitForAsyncUtils.waitForFxEvents();
    assertNotNull(this.controller);
  }

  /**
   * Test method to ensure proper initialization of displayItems()
   * when application is launched.
   */
  @Test
  public void testDisplayItems() throws IOException {
    WaitForAsyncUtils.waitForFxEvents();
    ItemDeserializer deserializer = manager.getDeserializer();

    List<Item> items = List.of(deserializer.getItems(new File(currentDirectory + itemPath)));

    WaitForAsyncUtils.waitForFxEvents();

    for (Item i : items) {
      String itemUrl = i.getUrl().replace(".", "");
      Node img = lookup("#" + itemUrl).query();
      WaitForAsyncUtils.waitForFxEvents();
      System.out.println(img);
      clickOn(img);
      WaitForAsyncUtils.waitForFxEvents();
      assertEquals(itemUrl, img.getId());
    }
  }

  public static void main(String[] args) {
    ShoppingApplicationTest test = new ShoppingApplicationTest();

    System.out.println(test.currentDirectory);
    System.out.println(test.getClass().getResource("Shopping.fxml"));
  }
}