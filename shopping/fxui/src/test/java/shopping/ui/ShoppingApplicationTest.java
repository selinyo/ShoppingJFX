package shopping.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
import shopping.json.ItemDeserializer;
import shopping.util.JsonManager;

/**
 * Test class for testing launch of ShoppingApplication.java.
 */

class ShoppingApplicationTest extends ApplicationTest {

  //Attributes
  /**
   * The controller for handling receipt-related functionality.
   */
  private ShoppingController controller;

  /**
   * JSON manager for handling JSON operations.
   */
  private final JsonManager manager = new JsonManager();

  //Path to current directory
  /**
   * The path to the current directory.
   */
  private final String currentDirectory =
          new File(System.getProperty("user.dir")).getParent();

  //Showing the application
  /**
   * Initializes and displays the main stage of the application.
   * This method is automatically called when the JavaFX application starts.
   *
   * @param stage The primary stage for the application.
   * @throws Exception If an error occurs during the initialization of
   *                    the stage. This exception is allowed to propagate
   *                    up to the JavaFX platform, where it will be
   *                    caught and reported.
   */
  @Override
  public void start(final Stage stage) throws Exception {
    WaitForAsyncUtils.waitForFxEvents();
    final FXMLLoader loader = new FXMLLoader(getClass()
            .getResource("Shopping.fxml"));
    final Parent root = loader.load();
    this.controller = loader.getController();
    stage.setScene(new Scene(root));
    stage.show();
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

    String itemPath = "/fxutil/src/main/resources/shopping/util/Item.json";
    List<Item> items =
            List.of(deserializer.getItems(new File(
                    currentDirectory + itemPath)));

    WaitForAsyncUtils.waitForFxEvents();

    for (Item i : items) {
      String itemUrl = i.getUrl().replace(".", "");
      Node img = lookup("#" + itemUrl).query();
      WaitForAsyncUtils.waitForFxEvents();
      System.out.println(img);
      WaitForAsyncUtils.waitForFxEvents();
      assertEquals(itemUrl, img.getId());
    }
  }
}
