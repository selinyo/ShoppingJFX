package shop.example.shopping;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import java.io.IOException;


class ShoppingApplicationTest extends ApplicationTest {
    private ShoppingController controller;
    private Parent root;

    @FXML Button cartButton;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(this.getClass().getResource("shopping.fxml"));
        controller = loader.getController();
        root = loader.load();
        stage.setScene(new Scene(root));
        stage.show();


    }

    public Parent getRoot(){
        return this.root;
    }

    public Label getLabel (String id){
        return (Label) getRoot().lookup(id);
    }
   /* public String getElementString(String id){
        return getRoot().lookup(id).toString();
    }*/
    @Test
    void tableViewLaunch() throws IOException {
        cartButton = (Button) getRoot().lookup("cartButton");
        clickOn(cartButton);
        Stage stage = (Stage) cartButton.getScene().getWindow();



    }


}