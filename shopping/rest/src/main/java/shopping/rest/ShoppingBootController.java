package shopping.rest;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import shopping.core.Item;
import shopping.core.ShoppingCart;

/**
 * Controller class containing methods that maps to
 * methods in the client class, RestApiAccess.java.
 */
@RestController
public class ShoppingBootController {

  //Instance of ShoppingBootService
  @Autowired
  ShoppingBootService service = new ShoppingBootService();

  public ShoppingBootController() {}

  @GetMapping("/receipt")
  public Map<LocalDateTime, List<Item>> getReceipt()
         throws IOException {
    return service.getReceiptMap();
  }

  @GetMapping("/items")
  public Item[] getDisplayItems() throws IOException {
    return service.getDisplayItems();
  }


  @PutMapping("/receipt")
  public void updateReceiptList(@RequestBody ShoppingCart cart) throws IOException {
    service.writeReceipt(cart);
  }

  @PostMapping("/receipt")
  public void postReceiptList(@RequestBody Map<LocalDateTime, List<Item>> map) throws IOException {
    service.writeMapToReceipt(map);
  }

  @PostMapping("/items")
  public void postItemList(@RequestBody Item[] items) throws IOException {
    service.writeItemList(items);
  }

  @GetMapping("/testReceipt")
  public Map<LocalDateTime, List<Item>> getTestReceipt() throws IOException {
    return service.getTestReceiptMap();
  }

  @PutMapping("/testReceipt")
  public void updateTestReceipt(@RequestBody ShoppingCart cart) throws IOException {
    service.writeTestReceipt(cart);
  }
}

