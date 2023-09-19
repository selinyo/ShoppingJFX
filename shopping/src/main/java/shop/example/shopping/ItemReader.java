package shop.example.shopping;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemReader {
    private String dir = "shopping/src/main/resources/shop/example/shopping/txt";
    private List<Item> itemList = new ArrayList<Item>();

    public List<Item> getItems() throws IOException {
        itemList.clear();

        List<String> allItemFiles = Stream.of(new File(dir).listFiles()).map(File::getName).collect(Collectors.toList());

        for (String i : allItemFiles) {
            
            String allContent = new String(Files.readAllBytes(new File("shopping/src/main/resources/shop/example/shopping/txt/"+i).toPath()));
            List<String> content = Arrays.asList(allContent.split(","));

            itemList.add(new Item(content.get(0), content.get(1)));
        }
        
        return itemList;
    }

    //testing
    public static void main(String[] args) throws IOException {
        ItemReader reader = new ItemReader();
        List<Item> list = reader.getItems();
        System.out.println(list.get(2).getName());
        
    }

    
};


