package shop.example.shopping;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ShoppingController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}