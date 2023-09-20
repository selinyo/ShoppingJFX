package shop.example.shopping;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Reader {

    public URL textUrl = getClass().getResource("txt/");
    private List<Item> itemList = new ArrayList<Item>();

    public List<Item> getItems() throws IOException, URISyntaxException {
        itemList.clear();
        List<String> allItemFiles = fileList(textUrl);
        for (String i : allItemFiles) {
            System.out.println(i);
            URI uri = textUrl.toURI();
            String mainPath = Paths.get(uri).toString();
            InputStream stream = Files.newInputStream(Paths.get(mainPath,i));
            String allContent = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            List<String> content = Arrays.asList(allContent.split(","));
            itemList.add(new Item(content.get(0), Double.parseDouble(content.get(1)), content.get(2)));
        }

        return itemList;
    }
    public List<String> fileList(URL url) throws IOException {
        try (Stream<Path> stream = Files.list(Paths.get(textUrl.toURI()))) {
            return stream
                    .filter(file -> !Files.isDirectory(file))
                    .map(Path::getFileName)
                    .map(Path::toString)
                    .collect(Collectors.toList());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws IOException, URISyntaxException {
        Reader reader = new Reader();
        URL url = reader.getClass().getResource("txt/Item1.txt");
        File file = new File(url.getPath());
        System.out.println(file);
        URL url1 = reader.getClass().getResource("txt/Item2.txt");
        File file1 = new File(url1.getPath());
        System.out.println(file1);
        System.out.println(reader.fileList(reader.textUrl));
        System.out.println(reader.fileList(reader.getClass().getResource("txt/")));

        System.out.println(reader.getItems());



    }

};

