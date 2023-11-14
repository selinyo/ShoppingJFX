package shopping.ui;

import java.io.IOException;
import java.net.URISyntaxException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * ShoppingApplication --- class to launch the shopping application.
 *
 * @author    Syed Wahib Hussain, Linn Zhu Yu Grotnes
 */
public class ShoppingApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException, URISyntaxException, InterruptedException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Shopping.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 795.0, 531.0);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
        ShoppingController controller = (ShoppingController) fxmlLoader.getController();
        controller.setBoolean(true);
        controller.displayItems();
    }

    public static void main(String[] args) {
        launch();
    }
}
