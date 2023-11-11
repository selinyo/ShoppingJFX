    package shopping.util;

    import shopping.json.ItemDeserializer;

    import java.io.IOException;
    import java.net.URI;
    import java.net.http.HttpClient;
    import java.net.http.HttpRequest;
    import java.net.http.HttpRequest.BodyPublishers;
    import java.net.http.HttpResponse;

/**
* Using Synchronous Connections the class allows for the client
* and server to communicate and effectively change and load
* content JSON files and make subsequent Objects in different class
* based on said content of files.
* */
public class RestApiAccess {
    private JsonManager manager;

    private final String currentDirectory = System.getProperty("user.dir");
    private final String itemPath = "/src/main/resources/shopping/util/Item.json";
    private final String receipttPath = "/src/main/resources/shopping/util/Receipt.json";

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
    this.httpDomain = "http://localhost:8080/shopping";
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

    String response = currentClient
            .send(request, HttpResponse.BodyHandlers.ofString())
            .body();
    return response;
    }



    /**
    * The Function sends a HttpRequest from client with
    * the static domain, and builds it.
    * The Request sends for the Receipt.Json file.
    * The Function returns a String. The String is made from the
    * resulting body of the servers response to the
    * inputted HttpRequest, built from the static client
    * @return the Receipt.json in HttpRequest
    * */
    public String clientMakeReceiptRequestAsString() throws IOException, InterruptedException {
        HttpRequest receiptRequest = HttpRequest.newBuilder()
                .uri(URI.create(httpDomain +"/receipt"))
                .header("Accept","application/json")
                .GET()
                .build();
        HttpClient currentClient = HttpClient.newHttpClient();
        return currentClient
            .send(receiptRequest, HttpResponse.BodyHandlers.ofString())
            .body();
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



    public void clientPostReceipt() throws IOException, InterruptedException {

    ItemDeserializer deserializer = manager.getDeserializer();
    String receipt = deserializer
            .writeMapToString();

    HttpRequest receiptPostRequest = HttpRequest.newBuilder()
            .uri(URI.create(httpDomain +"/receipt"))
            .header("Accept","application/json")
            .header("Content-Type", "application/json")
            .POST(BodyPublishers.ofString(receipt))
            .build();
    HttpClient currentClient = HttpClient.newHttpClient();

    currentClient.send(receiptPostRequest, HttpResponse.BodyHandlers.ofString());

    }



    }
