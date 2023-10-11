import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.text.TextFlow;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;



public class ReceiptController {

    @FXML
    private Button returnButton;

    @FXML
    public Text datafield;

    @FXML
    public TextFlow receiptTextArea;

    @FXML
    public ListView receiptListView;



    public void returnButton() throws Exception {
            try {
            returnbutton.setonAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(Shopping.fxml));
                Parent root = (Parent) fxmlLoader.load();
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();
            })

            } catch(Exception e) {
                    e.printStackTrace();
            }
    }



}