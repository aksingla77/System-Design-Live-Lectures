package com.foodapp.restaurant;

import com.foodapp.model.MenuItem;
import com.foodapp.model.Order;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

// The Friday night fixes: Map lookup (inside Menu), Set for likes, Queue for the kitchen
public class Restaurant {
    private final String name;
    private final Menu menu = new Menu();                       // composition: created here, never handed out
    private final Set<String> likedBy = new HashSet<>();
    private final Queue<Order> kitchenQueue = new ArrayDeque<>();

    public Restaurant(String name) {
        this.name = name;
    }

    public void addDish(MenuItem item) {
        menu.addItem(item);
    }

    public MenuItem findDish(String dishName) {
        return menu.find(dishName);
    }

    public List<MenuItem> menuCheapestFirst() {
        return menu.sortedByPrice();
    }

    public List<MenuItem> vegDishes() {
        return menu.vegOnly();
    }

    public void like(String user) {
        likedBy.add(user);
    }

    public int getLikes() {
        return likedBy.size();
    }

    public void sendToKitchen(Order order) {
        kitchenQueue.add(order);
    }

    public Order nextOrderToCook() {
        return kitchenQueue.poll();
    }

    public String getName() {
        return name;
    }
}
