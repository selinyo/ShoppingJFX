package shopping.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import shopping.core.Item;
import shopping.core.ShoppingCart;
import shopping.json.ItemDeserializer;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

  /**
* Using Synchronous Connections the class allows for the client
* and server to communicate and effectively change and load
* content JSON files and make subsequent Objects in different class
* based on said content of files.
* */
@SuppressWarnings("checkstyle:Indentation")
public class RestApiAccess {
  private JsonManager manager;

  private static final String currentDirectory = System.getProperty("user.dir");
  private static final String itemPath = "/shopping/fxutil/src/main/resources/shopping/util/Item.json";

  public String getHttpDomain() {
    return httpDomain;
    }

  /** The URI of the Http Domain of the server application.
  * */
  private final String httpDomain;


  /** The HttpClient, made static and accessible.
  * Effectively using one client instead of calling and making
  * a new one every time it needs to be called on
  * */
  public RestApiAccess() throws IOException {
    this.httpDomain = "http://localhost:8080";
    this.manager = new JsonManager();
  }

  /**
  * The Function returns a String. The String is made from the
  * resulting body of the servers response to the
  * inputted HttpRequest, built from the static client
  *  @param request The given request that the server responds to
  *  @throws IOException Throws IOException
  *  @throws InterruptedException Throws exception if request was interrupted
  *  @return String of the given client request, and the consequent response.
  * */
  public String serverResponseToString(HttpRequest request) throws IOException, InterruptedException {
    HttpClient currentClient = HttpClient.newHttpClient();
    return currentClient.send(request, HttpResponse.BodyHandlers.ofString()).body();

  }

  /**
  * The Function sends a HttpRequest from client with
  * the static domain, and builds it.
  * The Request sends for the Receipt.Json file.
  * The Function returns a String. The String is made from the
  * resulting body of the servers response to the
  * inputted HttpRequest, built from the static client
  * @return the Receipt.json in HttpRequest.
  * */
  public String clientMakeReceiptRequestAsString() throws IOException, InterruptedException {
    HttpRequest receiptRequest = HttpRequest.newBuilder()
            .uri(URI.create(httpDomain + "/receipt"))
            .header("Accept", "application/json")
            .build();
    HttpClient currentClient = HttpClient.newHttpClient();
    HttpResponse<String> response = currentClient
        .send(receiptRequest, HttpResponse.BodyHandlers.ofString());
    System.out.println(response.body());
    return response.body();
  }

  /**
  *  The Function makes a HttpRequest from client with
  *  the static domain, and builds it before being used
  * in another function to let itself be read.
  * The Request sends for the Item.Json file.
  * The Function returns a File. The File is made from the
  * resulting string from the body of the servers response to the
  * inputted HttpRequest, built from the static client.
  *  @throws IOException Throws IOException
  *  @throws InterruptedException Throws exception if request was interrupted
  *  @return File of the given client request, and the consequent response.
  * */

  /* public File clientMakeItemRequestAsFile() throws IOException, InterruptedException {
  HttpRequest itemRequest = HttpRequest.newBuilder()
          .uri(URI.create(httpDomain +"/item"))
          .header("Accept","application/json")
          .GET()
          .build();
  HttpClient currentClient = HttpClient.newHttpClient();
  File response = new File(currentClient
          .send(itemRequest, HttpResponse.BodyHandlers.ofString())
          .body());
  return response;
  }*/



  /**
   *  The Function makes a HttpRequest from client with
   *  the static domain, and builds it before being used
   *  The Request is a POST request to store the JSON Receipts file
   *  The function returns void.
   *  @throws IOException Throws IOException
   *  @throws InterruptedException Throws exception if request was interrupted.
   * */

  public void clientPostReceipt() throws IOException, InterruptedException {

    ItemDeserializer deserializer = manager.getDeserializer();
    Map<LocalDateTime, List<Item>> map = deserializer
            .getItemList(
                    new File(currentDirectory + "/shopping/" +  deserializer.getReceiptPath()));
    String receipt = deserializer
            .writeMapToString(map);

    HttpRequest receiptPostRequest = HttpRequest.newBuilder()
            .uri(URI.create(httpDomain + "/receipt"))
            .header("Accept", "application/json")
            .header("Content-Type", "application/json")
            .POST(BodyPublishers.ofString(receipt))
            .build();
    HttpClient currentClient = HttpClient.newHttpClient();

    HttpResponse<String> string = currentClient.send(
            receiptPostRequest, HttpResponse.BodyHandlers.ofString());
    System.out.println(string.body());
    }



    /**
     *  The Function makes a HttpRequest from client with
     *  the static domain, and builds it before being used
     *  The Request is a POST request to store the JSON Receipts file
     *  The function returns void.
     *  @throws IOException Throws IOException
     *  @throws InterruptedException Throws exception if request was interrupted.
     * */

    public void messagePost(String input) throws IOException, InterruptedException {

      HttpRequest receiptPostRequest = HttpRequest.newBuilder()
              .uri(URI.create(httpDomain + "/melding"))
              .header("Accept", "application/json")
              .header("Content-Type", "application/json")
              .POST(BodyPublishers.ofString(input))
              .build();
      HttpClient currentClient = HttpClient.newHttpClient();

      HttpResponse<String> string = currentClient.send(
              receiptPostRequest, HttpResponse.BodyHandlers.ofString());
      System.out.println(string.body());
    }
    public String getMessagePost() throws IOException, InterruptedException {

      HttpRequest receiptPostRequest = HttpRequest.newBuilder()
              .uri(URI.create(httpDomain + "/melding"))
              .header("Accept", "application/json")
              .GET()
              .build();
      HttpClient currentClient = HttpClient.newHttpClient();

      HttpResponse<String> string = currentClient.send(
              receiptPostRequest, HttpResponse.BodyHandlers.ofString());
      System.out.println(string.body());
      return  string.body();
    }

    public Map<LocalDateTime, List<Item>> getReceipts(String endPoint) throws URISyntaxException, IOException, InterruptedException {
      ObjectMapper mapper = new ObjectMapper();
      HttpRequest getRequest = (HttpRequest) HttpRequest.newBuilder()
              .uri(new URI(httpDomain + endPoint))
              .header("Accept", "application/json")
              .GET()
              .build();
      final HttpResponse<String> response = HttpClient.newBuilder().build().send(getRequest, HttpResponse.BodyHandlers.ofString());
      Map<LocalDateTime, List<Item>> map = mapper.readValue(response.body(), new TypeReference<Map<LocalDateTime, List<Item>>>() {
      });
      return map;
    }

    public Item[] getDisplayItems(String endPoint) throws IOException, URISyntaxException, InterruptedException {
      ObjectMapper mapper = new ObjectMapper();
      HttpRequest getRequest = (HttpRequest) HttpRequest.newBuilder()
              .uri(new URI(this.httpDomain + endPoint))
              .header("Accept", "application/json")
              .GET()
              .build();
      final HttpResponse<String> response = HttpClient.newBuilder().build().send(getRequest, HttpResponse.BodyHandlers.ofString());
      Item[] items = mapper.readValue(response.body(), new TypeReference<Item[]>() {});
      return items;
    }

    public void putReceipts(String endPoint, ShoppingCart cart) throws IOException, URISyntaxException, InterruptedException {
      ObjectMapper mapper = new ObjectMapper();
      String cartJson = mapper.writeValueAsString(cart);
      HttpRequest putReq = HttpRequest.newBuilder()
              .uri(new URI(this.httpDomain + endPoint))
              .header("Accept", "application/json")
              .header("Content-type", "application/json")
              .PUT(BodyPublishers.ofString(cartJson))
              .build();

      HttpClient httpClient = HttpClient.newHttpClient();
      httpClient.send(putReq, HttpResponse.BodyHandlers.ofString());
    }

    public void postReceipts(String endPoint, ShoppingCart cart) throws IOException, InterruptedException, URISyntaxException {
      ObjectMapper mapper = new ObjectMapper();
      String cartJson = mapper.writeValueAsString(cart);

      HttpRequest postReq = HttpRequest.newBuilder()
              .uri(new URI(httpDomain + endPoint))
              .header("Accept", "application/json")
              .header("Content-Type", "application/json")
              .POST(BodyPublishers.ofString(cartJson))
              .build();
      HttpClient client = HttpClient.newHttpClient();
      client.send(postReq, HttpResponse.BodyHandlers.ofString());
    }




    public static void main(String[] args)  {
       /* RestApiAccess restApiAccess = new RestApiAccess();
      ItemDeserializer deserializer = restApiAccess.manager.getDeserializer();
      Map<LocalDateTime, List<Item>> map = deserializer
              .getItemList(
                      new File(restApiAccess.currentDirectory + "/shopping/" +  deserializer.getReceiptPath()));
      String receipt = deserializer
              .writeMapToString(map);
      System.out.println(receipt);
        */
      System.out.println(RestApiAccess.currentDirectory + RestApiAccess.itemPath);
    }
}
