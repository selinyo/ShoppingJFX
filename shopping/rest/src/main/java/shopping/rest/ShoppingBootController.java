    package shopping.rest;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;
    import shopping.core.Item;
    import shopping.core.ShoppingCart;
    import shopping.util.RestApiAccess;

    import java.io.IOException;
    import java.time.LocalDateTime;
    import java.util.List;
    import java.util.Map;

    @RestController
    public class ShoppingBootController {

        RestApiAccess restAccess = new RestApiAccess();

        @Autowired
        ShoppingBootService service = new ShoppingBootService();

        public ShoppingBootController() throws IOException {

    }


   @GetMapping("/receipt")
    public Map<LocalDateTime, List<Item>> getReceipt() throws IOException, InterruptedException {
        System.out.println("The Receipt has been GETTED");
        return service.getReceiptMap();
    }

    @GetMapping("/items")
    public Item[] getDisplayItems() throws IOException {
     return service.getDisplayItems();
    }


      @PutMapping("/receipt")
    public void updateReceiptList(@RequestBody ShoppingCart cart) throws IOException, InterruptedException {
        System.out.println("The Receipt has been UPDATED");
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
      public Map<LocalDateTime, List<Item>> getTestReceipt() throws IOException, InterruptedException {
        System.out.println("The Receipt has been GETTED");
        return service.getTestReceiptMap();
      }

      @PutMapping("/testReceipt")
      public void updateTestReceipt(@RequestBody ShoppingCart cart) throws IOException, InterruptedException {
        System.out.println("The Receipt has been UPDATED");
        service.writeTestReceipt(cart);
      }

    }

