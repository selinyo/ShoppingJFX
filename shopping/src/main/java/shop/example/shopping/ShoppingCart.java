package shop.example.shopping;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

import java.util.*;

public class ShoppingCart{
    private HashMap<Item, Integer> cartItems = new HashMap<>();
    ObservableList<Item> items = FXCollections.observableArrayList();

    public ObservableList<Item> getItems() {
        return items;
    }

    /* public List<Integer> getAmounts(){

        return
        }*/
    public void addItems(Item item){
        items.add(item);
        if (cartItems.containsKey(item)){
            int currentAmount = cartItems.get(item);
            cartItems.put(item, currentAmount+1);
        } else{
            cartItems.put(item, 1); //hvis bruker legger inn 2 på en gang, så skal det være cartItems.put(item, mengde);
                                    // og da kan argumentet som tas inn være item, mengde. men dette kan endres senere;
        }
    }

    public void removeItems(Item item){

        if (!cartItems.containsKey(item)){
            throw new IllegalArgumentException("Item does not exist in cart!");
        }else{
            items.remove(item);
            if (cartItems.containsKey(item) && cartItems.get(item) > 1){
                cartItems.put(item, cartItems.get(item)-1);
            }
            else if (cartItems.get(item) == 1){
                cartItems.remove(item);
            }
        }
    }
    //metoden skal legges til senere
   /*public int getPrice(){
        return cartItems.keySet().stream().mapToInt(x -> x.getPrice()*cartItems.get(x)).sum();
    }*/

    public String getCartItemsAsString(){
        String allItems = "";
        for (Item x : cartItems.keySet()){
            allItems += x.getName() + " " + cartItems.get(x) + " ";
        }
        return allItems;

    }


    public HashMap<Item, Integer> getCartItems(){
        return this.cartItems;
    }
/*
    public static void main(String[] args) {
        Item item1 = new Item("Hatt", ".");
        Item item2 = new Item("Tskjorte", "-");
        Item item3 = new Item("Kjole","2");

        ShoppingCart cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);
        cart.removeItems(item2);

        System.out.println(cart.getCartItems().toString());



    }
*/
}
