package shop.example.shopping;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.testfx.api.FxAssert;
import org.testfx.framework.junit5.ApplicationTest;
import org.testfx.matcher.base.WindowMatchers;
import org.testfx.matcher.control.LabeledMatchers;

import static java.nio.file.Files.find;
import static org.testfx.api.FxAssert.verifyThat;


class ShoppingApplicationTest extends ApplicationTest {
    private ShoppingController controller;
    private Parent root;
    @FXML Button cartButton;
    @Override
    public void launch(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("shopping.fxml"));
        root = loader.load();
        stage.setScene(new Scene(root));
        stage.show();

    }

    public Parent getRoot(){
        return this.root;
    }

    @Test
    void tableViewLaunch() {
        FxAssert.verifyThat();
       // FxAssert.verifyThat(window("MyWindow"), WindowMatchers.isShowing());
        clickOn(cartButton);
    }

    @Test
    void stop() {
    }

    @Test
    void main() {
    }
}