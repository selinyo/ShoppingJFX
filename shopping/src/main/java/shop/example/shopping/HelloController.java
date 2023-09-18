package shop.example.shopping;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javafx.event.ActionEvent;


public class HelloController {
    @FXML
    private Button loginButton;

    @FXML
    protected void loginClick() {
        loginButton.setText("Welcome to JavaFX Application!");


    }


}