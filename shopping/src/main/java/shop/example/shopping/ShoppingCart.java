package shop.example.shopping;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

import java.util.*;

public class ShoppingCart{
    private HashMap<Item, Double> cartItems = new HashMap<>();
    private ObservableList<Item> items = FXCollections.observableArrayList();

    public ObservableList<Item> getItems() {
        return items;
    }

    /* public List<Integer> getAmounts(){

        return
        }*/
    public void addItems(Item item){
        if (cartItems.containsKey(item)){
            throw new IllegalArgumentException("This is an exclusive item!");
        } else{
            cartItems.put(item, item.getPrice());
            items.add(item);
        }
    }

    public void removeItems(Item item){
        if (!cartItems.containsKey(item) || !items.contains(item)){
            throw new IllegalArgumentException("Item does not exist in cart!");
        }else{
                cartItems.remove(item);
                items.remove(item);
            }

    }

   public double getSumPrice(){
        return cartItems.keySet().stream().mapToDouble(Item::getPrice).sum();
    }

    public String getCartItemsAsString(){
        StringBuilder allItems = new StringBuilder();
        for (Item x : cartItems.keySet()){
            allItems.append(x.getName()).append(" ").append(cartItems.get(x)).append(" ");
        }
        return allItems.toString();

    }


    public HashMap<Item, Double> getCartItems(){
        return this.cartItems;
    }

    public static void main(String[] args) {
        Item item1 = new Item("Hatt", 123.0, "-");
        Item item2 = new Item("Tskjorte", 456.0, "-" );
        Item item3 = new Item("Kjole",789.0,"2" );

        ShoppingCart cart = new ShoppingCart();

        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);



        System.out.println(cart.getSumPrice());
        System.out.println(cart.getCartItemsAsString());



    }

}
