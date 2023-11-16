package shopping.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Class for launching the server.
 */
@SpringBootApplication
public class ShoppingBootApplication {

  /**
     * Method for connecting the application
     * to the REST API server.
     *
     * @param args Main method
     */
  public static void main(String[] args) {
    SpringApplication.run(ShoppingBootApplication.class, args);
  }
}