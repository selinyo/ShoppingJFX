package shopping;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.text.TextFlow;
import shopping.core.Item;
import shopping.json.ItemDeserializer;
import shopping.ui.JsonManager;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.*;


public class ReceiptController {

    @FXML
    private Button returnButton;

    @FXML
    public Text datafield;

    @FXML
    public TextFlow receiptTextArea;

    @FXML
    public ListView receiptListView;

    final private JsonManager jsnmng = new JsonManager();

    final private ItemDeserializer itemdes = jsnmng.getDeserializer();

    final private String systemDirectory = System.getProperty("user.dir");

    final private String receiptPath = itemdes.getReceiptPath();

    private ObservableList<LocalTime> times = FXCollections.observableArrayList();

    private List<List<Item>> receiptItems = new ArrayList<List<Item>>();


    final private File reciptFile = new File(systemDirectory+receiptPath);
    public Map<LocalTime, List<Item>> getMap() throws IOException {
        return itemdes.getItemList(reciptFile);
    };

    public void initialize() throws IOException {
        times.addAll(getMap().keySet());
        receiptListView.setItems(times);

        for (LocalTime t : times) {
            receiptItems.add(getMap().get(t));
        }
    }


    public void functionInitialize() throws IOException {

            returnButton.setOnAction(event -> {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("shopping.fxml"));
                Parent root;
                try {
                    root = (Parent) fxmlLoader.load();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.show();
            });


    }

    public static void main(String[] args) throws IOException {
        ReceiptController rp = new ReceiptController();
        System.out.println(rp.getMap());
    }
}