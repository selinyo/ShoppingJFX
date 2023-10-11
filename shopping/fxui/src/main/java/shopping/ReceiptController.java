package shopping;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.ui.JsonManager;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.LocalTime;
import java.util.*;

public class ReceiptController  extends AnchorPane{


    @FXML
    private Button returnButton;

    public ShoppingCart getNewCart() {
        return newCart;
    }
    public ShoppingCart setNewCart(ShoppingCart cart) {
        return newCart = cart;
    }

    ShoppingCart newCart;


    @FXML
    private AnchorPane background;

    final private JsonManager jsnmng = new JsonManager();

    final private ItemDeserializer itemdes = jsnmng.getDeserializer();

    final private String systemDirectory = System.getProperty("user.dir");

    final private String receiptPath = itemdes.getReceiptPath();

    private ObservableList<LocalTime> times = FXCollections.observableArrayList();
    @FXML
    public ListView receiptListView = new ListView(times);

    private List<List<Item>> receiptItems = new ArrayList<List<Item>>();


    final private File reciptFile = new File(systemDirectory+receiptPath);
    public Map<LocalTime, List<Item>> getMap() throws IOException {
        System.out.println(reciptFile);
        System.out.println(itemdes.getItemList(reciptFile));
        return itemdes.getItemList(reciptFile);
    };

    public void initialize() throws IOException {
        System.out.println(getMap().keySet());
        times.addAll(getMap().keySet());
        System.out.println(times.get(0) +""+times.get(1));
        receiptListView.setItems(times);
        System.out.println(receiptListView);
        System.out.println(receiptListView.getItems());
        receiptListView.refresh();
    }


    public void functionInitialize() throws IOException, URISyntaxException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/shopping/Shopping.fxml"));
        Parent root = fxmlLoader.load();
        ShoppingController controller = fxmlLoader.getController();
        Scene scene = new Scene(root);
        Stage stage = (Stage) returnButton.getScene().getWindow();
        stage.setScene(scene);
        stage.show();
        controller.displayItems();
        System.out.println(newCart.getItems());
        newCart.addItems(new Item(2,"Goo",10.00,"@"));
        controller.setCart(newCart);
        System.out.println(controller.getCart().getItems());
    }

    public static void main(String[] args) throws IOException {
        ReceiptController rp = new ReceiptController();
        System.out.println(rp.getMap());
    }
}