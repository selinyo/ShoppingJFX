package shopping.rest;

import org.springframework.web.bind.annotation.*;
import shopping.util.RestApiAccess;

import java.io.IOException;

@RestController
public class ShoppingBootController {


    public ShoppingBootController() throws IOException {
    }

    @GetMapping("/")
    public String getGreeting(){
        return "Oh my gawddd!";
    }

    @GetMapping("/shopping/receipt")
    public String getReceipt() throws IOException, InterruptedException {
        System.out.println("The Receipt has been GETTED");
        System.out.println(restAccess.clientMakeReceiptRequestAsString());
        return  restAccess.clientMakeReceiptRequestAsString();
    }


    @PostMapping("/shopping/receipt")
    public void postReceiptList() throws IOException, InterruptedException {
        System.out.println("The Receipt has been POSTED");

        restAccess.clientPostReceipt();
    }
    RestApiAccess restAccess = new RestApiAccess();

}

