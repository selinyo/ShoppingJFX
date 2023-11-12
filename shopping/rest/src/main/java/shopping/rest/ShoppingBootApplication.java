package shopping.rest;

import javafx.application.Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import shopping.ui.ShoppingApplication;


@SpringBootApplication
public class ShoppingBootApplication {

    public static void main(String[] args) {
        //SpringApplication.run(ShoppingBootApplication.class,args);

        SpringApplication bootApplication = new SpringApplication(ShoppingBootApplication.class);
        bootApplication.run(args);
        Application.launch(ShoppingApplication.class, args);
    }

}