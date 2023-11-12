    package shopping.rest;

    import org.springframework.web.bind.annotation.*;
    import shopping.core.Item;
    import shopping.util.RestApiAccess;

    import java.io.IOException;
    import java.time.LocalDateTime;
    import java.util.List;
    import java.util.Map;

    @RestController
    public class ShoppingBootController {

        RestApiAccess restAccess = new RestApiAccess();
        ShoppingBootService service = new ShoppingBootService();

        public ShoppingBootController() throws IOException {

    }

    @GetMapping("/")
    public String getGreeting(){
        return "Oh my gawddd!";
    }

    @GetMapping("/receipt")
    public Map<LocalDateTime, List<Item>> getReceipt() throws IOException, InterruptedException {
        System.out.println("The Receipt has been GETTED");
        return service.getReceipt();
    }
    @GetMapping("/melding")
    public String getMessage() throws IOException, InterruptedException {
        System.out.println("The Message has been GETTED");
        return restAccess.getMessagePost();
    }
    @PostMapping("/melding")
    public void postMessage(String input) throws IOException, InterruptedException {
        System.out.println("The Message has been POSTED");
        restAccess.messagePost(input);
    }


    @PostMapping("/receipt")
    public void postReceiptList() throws IOException, InterruptedException {
        System.out.println("The Receipt has been POSTED");
        service.postReceipt();
        
    }
  

    }

