package shopping.rest;

import org.junit.jupiter.api.AfterEach;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import shopping.core.ShoppingCart;
import shopping.core.Item;
import shopping.util.RestApiAccess;
import shopping.util.JsonManager;
import shopping.rest.ShoppingBootService;
import shopping.rest.ShoppingBootApplication;
import shopping.rest.ShoppingBootController;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;


@AutoConfigureMockMvc
@ContextConfiguration(classes = {ShoppingBootController.class, ShoppingBootService.class, ShoppingBootApplication.class})
@WebMvcTest(controllers = ShoppingBootController.class)
public class ShoppingApplicationRestTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;
    private JsonManager manager;

    private String currentDirectory;
    private String itemDirectory;
    private String receiptDirectory;
    private File receiptFile;
    private File itemFile;
    private Map<LocalDateTime, List<Item>> initalMap;
    @BeforeEach
    public void setUp() throws IOException {
        manager = new JsonManager();
        currentDirectory = new File(System.getProperty("user.dir")).getParent();
        itemDirectory = "/fxutil/src/main/resources/shopping/util/Item.json";
        receiptDirectory = "/fxutil/target/classes/shopping/util/Receipt.json";
        receiptFile = new File(currentDirectory + receiptDirectory);
        itemFile = new File(currentDirectory + itemDirectory);
        initalMap = manager.getDeserializer().getItemList(receiptFile);
        manager.getSerializer().setCartHash(initalMap);
        manager.getSerializer().writeMapToFile(initalMap, receiptFile);
    }

    @AfterEach
    public void clearReceipt() throws IOException {
        manager.getSerializer().setCartHash(initalMap);
        manager.getSerializer().writeMapToFile(initalMap, receiptFile);
    }

    @Rollback(false)
    @Test
    public void testGettingReceipts() throws Exception {
        String url = "/receipt";
        MvcResult receiptResult = mockMvc.perform(MockMvcRequestBuilders.get(url)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();
        Map<LocalDateTime, List<Item>> testReceipts = mapper.readValue(receiptResult.getResponse().getContentAsString(), Map.class);
        Map<LocalDateTime, List<Item>> actualReceipts = manager.getDeserializer().getItemList(receiptFile);
        List<LocalDateTime> timeList = new ArrayList<>(testReceipts.keySet());
        List<LocalDateTime> timeList2 = new ArrayList<>(actualReceipts.keySet());
        List<String> stringTime = new ArrayList<>();
        for (int x = 0; x < timeList2.size(); x++){
            stringTime.add(timeList2.get(x).toString());
            assertEquals(stringTime.get(x), timeList.get(x));
        }
    }


/*  @Test
    public void testCheckOut() throws Exception {
        String url = "/receipt";
        ShoppingCart cart = new ShoppingCart();
        cart.addItems(new Item(1, "Pink boots", 100.0, "@", "Pink boots in faux leather"));
        cart.addItems(new Item(2, "Pink dress", 400.0, "@", "Pink dress in silk and lace"));
        Map<LocalDateTime, List<Item>> requestMap = new HashMap<>();
        requestMap.put(LocalDateTime.now(), cart.getItems());
        String requestString = manager.getDeserializer().writeMapToString(requestMap);
        mockMvc.perform(MockMvcRequestBuilders.put(url)
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestString))
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andReturn();

        manager.getSerializer().writeToFile(cart, receiptFile);

        MvcResult receiptBefore = mockMvc.perform(MockMvcRequestBuilders.get(url)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();
        Map<LocalDateTime, List<Item>> testReceipts = mapper.readValue(receiptBefore.getResponse().getContentAsString(), Map.class);
        Map<LocalDateTime, List<Item>> actualReceipts = manager.getDeserializer().getItemList(receiptFile);
        assertEquals(testReceipts.size(), actualReceipts.size());

    }*/

    @Test
    public void getDisplayItems() throws Exception {
        String url = "/items";
        MvcResult receiptResult = mockMvc.perform(MockMvcRequestBuilders.get(url)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();
      Item[] testImages = mapper.readValue(receiptResult.getResponse().getContentAsString(), Item[].class);
      Item[] actualImages = manager.getDeserializer().getItems(itemFile);
      for (int x = 0; x < testImages.length; x++){
          assertEquals(testImages[x].getId(), actualImages[x].getId());
      }
    }
}

