package shop.example.shopping;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;

public class ShoppingController {
    @FXML
    private Button loginButton;
    @FXML
    private Button cartButton;

    @FXML
    private Pane allPane;
    @FXML
    protected void loginClick() {
        loginButton.setText("WOEUIIII!");
    }
    @FXML
    protected void showCart(){
        //Makes label for popups, and sets its text and style.
        //as well as drawing out content and adding it to popup
        Label cartLabel = new Label("ZA WORDLO");
        Popup cartPopup = new Popup();
        cartLabel.setStyle(" -fx-background-color: horn;");
        cartPopup.getContent().add(cartLabel);

        // set size of label so popup will accomodate
        cartLabel.setMinWidth(400);
        cartLabel.setMinHeight(540);

        cartPopup.show(stage);
        // The event itself, makes a function to apply it.

       /*allPane.getOnMouseClicked() = function(event) {
            if (event.target == popup) {
                popup.style.display = "none";
            }
        }*/
        // when button is pressed
        button.setOnAction(event);

        // add button
        tilepane.getChildren().add(button);
    }
}