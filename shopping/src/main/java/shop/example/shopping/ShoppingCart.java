package shop.example.shopping;

import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

import java.util.*;

public class ShoppingCart extends item{
    private HashMap<item, Integer> cartItems = new HashMap<>();

    public void addItems(item item){
        if (cartItems.containsKey(item)){
            int currentAmount = cartItems.get(item);
            cartItems.put(item, currentAmount+1);
        } else{
            cartItems.put(item, 1); //hvis bruker legger inn 2 på en gang, så skal det være cartItems.put(item, mengde);
                                    // og da kan argumentet som tas inn være item, mengde. men dette kan endres senere;
        }
    }

    public void removeItems(item item){
        if (!cartItems.containsKey(item)){
            throw new IllegalArgumentException("Item does not exist in cart!");
        }else{
            if (cartItems.containsKey(item) && cartItems.get(item) > 1){
                cartItems.put(item, cartItems.get(item)-1);
            }
            else if (cartItems.get(item) == 1){
                cartItems.remove(item);
            }
        }
    }
    //metoden skal legges til senere
   public int getPrice(){
        return cartItems.keySet().stream().mapToInt(x -> x.getPrice()*cartItems.get(x)).sum();
    }

    public HashMap<item, Integer> getCartItems(){
        return cartItems;

    }

    public static void main(String[] args) {
        item item1 = new item();
             item1.setItemId(1);
        item item2 = new item();
             item1.setItemId(2);
        item item3 = new item();
             item1.setItemId(3);
        item1.setPrice(123);
        item2.setPrice(500);
        item3.setPrice(400);

        ShoppingCart cart = new ShoppingCart();
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item1);
        cart.addItems(item2);
        cart.addItems(item3);
        cart.removeItems(item2);

        System.out.println(cart.getPrice());



    }

}
