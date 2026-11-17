package t03_collections;

import java.util.ArrayDeque;                                       // new
import java.util.HashMap;                                          // new
import java.util.HashSet;
import java.util.Map;                                              // new
import java.util.Queue;                                            // new
import java.util.Set;

class Restaurant {
    private final Map<String, MenuItem> menu = new HashMap<>();    // new
    private final Set<String> likedBy = new HashSet<>();
    private final Queue<String> pendingOrders = new ArrayDeque<>(); // new

    void addToMenu(MenuItem item) {
        menu.put(item.getName(), item);                            // new
    }

    MenuItem findItem(String name) {
        return menu.get(name);                                     // new
    }

    void like(String user) {
        likedBy.add(user);
    }

    int getLikes() {
        return likedBy.size();
    }

    void placeOrder(String order) {
        pendingOrders.add(order);
    }

    String nextOrderToCook() {
        return pendingOrders.poll();                               // new
    }
}
