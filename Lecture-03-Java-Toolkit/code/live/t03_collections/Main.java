package t03_collections;

import java.util.HashSet;                                          // new
import java.util.Set;                                              // new

public class Main {
    public static void main(String[] args) {
        // Restaurant restaurant = new Restaurant();
        // restaurant.addToMenu(new MenuItem("Masala Dosa", 120));
        // restaurant.addToMenu(new MenuItem("Paneer Tikka", 250));

        // restaurant.like("rahul");
        // restaurant.like("rahul");
        // restaurant.like("rahul");
        // restaurant.like("priya");
        // System.out.println("Likes: " + restaurant.getLikes());

        // restaurant.placeOrder("Order #1 (Rahul)");
        // restaurant.placeOrder("Order #2 (Priya)");
        // restaurant.placeOrder("Order #3 (Amit)");
        // System.out.println("Cooking first: " + restaurant.nextOrderToCook());

        // System.out.println("Dosa costs Rs " + restaurant.findItem("Masala Dosa").getPrice());

        Set<MenuItem> dishes = new HashSet<>();                    // new
        dishes.add(new MenuItem("Masala Dosa", 120));             // new
        dishes.add(new MenuItem("Masala Dosa", 120));             // new
        System.out.println("Unique dishes: " + dishes.size());    // new
    }
}
