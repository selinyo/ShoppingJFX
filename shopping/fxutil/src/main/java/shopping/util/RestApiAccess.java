package shopping.util;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;
import shopping.json.ItemSerializer;

/**
* Using Synchronous Connections the class allows for the client
* and server to communicate and effectively change and load
* content JSON files and make subsequent Objects in different class
* based on said content of files.
* */
public class RestApiAccess {

  private final JsonManager manager = new JsonManager();

  private final ItemSerializer serializer = manager.getSerializer();

  private final ItemDeserializer deserializer = manager.getDeserializer();

  //Attributes
  private static final String currentDirectory
          = new File(System.getProperty("user.dir")).getParent();
  private final String httpDomain;

  /**
   * The URI of the Http Domain of the server application.
   * */
  public String getHttpDomain() {
    return this.httpDomain;
  }

  /** The HttpClient, made static and accessible.
  * Effectively using one client instead of calling and making
  * a new one every time it needs to be called on
  * */
  public RestApiAccess() {
    this.httpDomain = "http://localhost:8080";
  }

  /**
     *  The Function makes a HttpRequest from client with
     *  the static domain, and builds it before being used
     *  The Request is a POST request to store the JSON Receipts file
     *  The function returns void.
     *
     *  @throws IOException Throws IOException
     *  @throws InterruptedException Throws exception if request was interrupted.
     * */
  public Map<LocalDateTime, List<Item>> getReceipts(String endPoint)
          throws URISyntaxException, IOException, InterruptedException {
    HttpRequest getRequest = HttpRequest.newBuilder()
        .uri(new URI(getHttpDomain() + endPoint))
        .header("Accept", "application/json")
        .GET()
        .build();
    final HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(getRequest, HttpResponse.BodyHandlers.ofString());
    return deserializer.writeStringToMap(response.body());
  }

  /**
   * Method that sends GET request to the server,
   * to get the images to be displayed in the application.
   *
   * @param endPoint endpoint of the request
   * @return array of Item objects, where each Item contains a URL to their respective image files.
   * @throws IOException if IOException is caught
   * @throws URISyntaxException if URISyntaxException is caught
   * @throws InterruptedException if InterruptedExeption is caught
   */
  public Item[] getDisplayItems(String endPoint)
            throws IOException, URISyntaxException, InterruptedException {

    HttpRequest getRequest = HttpRequest.newBuilder()
              .uri(new URI(getHttpDomain() + endPoint))
              .header("Accept", "application/json")
              .GET()
              .build();
    final HttpResponse<String> response = HttpClient.newBuilder()
            .build()
            .send(getRequest, HttpResponse.BodyHandlers.ofString());
    return deserializer.getItemsFromString(response.body());
  }

  /**
   * Method for sending a PUT request to the server, to update
   * the collection of receipts that is stored in the server.
   *
   * @param endPoint endpoint of the request
   * @param cart ShoppingCart object to be added to the collection of receipts
   * @throws IOException if IOException is caught
   * @throws URISyntaxException if URISyntaxException is caught
   * @throws InterruptedException if InterruptedExeption is caught
   */
  public void putReceipts(String endPoint, ShoppingCart cart)
            throws IOException, URISyntaxException, InterruptedException {
    Map<LocalDateTime, List<Item>> map;
    if (Objects.equals(endPoint, "/receipt")) {
      map = deserializer
                .getItemList(
                        new File(currentDirectory + deserializer.getReceiptPath()));
      serializer.setCartHash(map);
      serializer.writeToFile(cart,
                new File(currentDirectory + deserializer.getReceiptPath()));
    } else {
      map = deserializer
                .getItemList(
                        new File(currentDirectory
                                + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
      serializer.setCartHash(map);
      serializer.writeToFile(cart,
                new File(currentDirectory
                        + "/fxutil/src/main/resources/shopping/util/ReceiptTest.json"));
    }
    String cartJson = deserializer.writeMapToString(map);
    HttpRequest putReq = HttpRequest.newBuilder()
              .uri(new URI(getHttpDomain() + endPoint))
              .header("Accept", "application/json")
              .header("Content-type", "application/json")
              .PUT(BodyPublishers.ofString(cartJson))
              .build();

    HttpClient httpClient = HttpClient.newHttpClient();
    httpClient.send(putReq, HttpResponse.BodyHandlers.ofString());
  }
}
