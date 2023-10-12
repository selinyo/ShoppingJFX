package shopping.core;

import com.fasterxml.jackson.annotation.JsonValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.*;
public class ShoppingCart{

    private ObservableList<Item> items = FXCollections.observableArrayList();

    public ObservableList<Item> getItems() {
        return items;
    }


    public void addItems(Item item){
                   items.add(item);
        }


    public void removeItems(Item item){

                items.remove(item);


    public void clearCart(){
        items.clear();
    }

   public double getSumPrice(){
        return items.stream().mapToDouble(Item::getPrice).sum();
    }


    @JsonValue
    public String cartItemsAsString(){
        StringBuilder allItems = new StringBuilder();
        for (Item x : items){
            allItems.append(x.getName()).append(" ").append(x.getPrice()).append(" ");
        }
        return allItems.toString();
    }






}
