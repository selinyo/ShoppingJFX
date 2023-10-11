package shopping.core;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemReader {

    private List<Item> itemList = new ArrayList<Item>();
    public URL textUrl = getClass().getResource("txt/");
    public List<Item> getItems() throws IOException, URISyntaxException {
        itemList.clear();
        URI uri = textUrl.toURI();
        String mainPath = Paths.get(uri).toString();
        System.out.println(mainPath);
        List<String> allItemFiles = Stream.of(new File(mainPath).listFiles()).map(File::getName).collect(Collectors.toList());

        for (String i : allItemFiles) {

            String allContent = new String(Files.readAllBytes(new File(mainPath+"/"+i).toPath()));
            List<String> content = Arrays.asList(allContent.split(","));

            itemList.add(new Item(1,content.get(0), Double.parseDouble(content.get(1)), content.get(2)));
        }
        
        return itemList;
    }

    public static void main(String[] args) throws IOException, URISyntaxException {
        ItemReader reader = new ItemReader();
        System.out.println(reader.textUrl);
        System.out.println(reader.getItems());

    }
};


