package shopping.ui;

import java.io.IOException;
import java.net.URISyntaxException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * ShoppingApplication --- class to launch the shopping application.
 */
public class ShoppingApplication extends Application {
  /**
  * Method to start the application.
  *
  * @author    Syed Wahib Hussain, Linn Zhu Yu Grotnes
  */
  @Override
  public void start(final Stage stage)
          throws IOException, URISyntaxException, InterruptedException {
    FXMLLoader fxmlLoader
            = new FXMLLoader(getClass().getResource("Shopping.fxml"));
    final double w = 795.0;
    final double h = 531.0;
    Scene scene = new Scene(fxmlLoader.load(), w, h);
    stage.setTitle("Welcome to our shop!");
    stage.setScene(scene);
    stage.show();
    ShoppingController controller = fxmlLoader.getController();
    controller.displayItems();
  }

    /**
     * Method to call the launch method.
     *
     * @param args string
     */
  public static void main(final String[] args) {
        launch();
    }

}
