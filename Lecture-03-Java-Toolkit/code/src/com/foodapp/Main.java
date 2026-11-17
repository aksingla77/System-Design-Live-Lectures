package com.foodapp;

import com.foodapp.enums.DeliveryType;
import com.foodapp.exception.InsufficientBalanceException;
import com.foodapp.exception.ItemNotFoundException;
import com.foodapp.model.DeliveryPartner;
import com.foodapp.model.MenuItem;
import com.foodapp.model.Order;
import com.foodapp.model.Wallet;
import com.foodapp.repository.Repository;
import com.foodapp.restaurant.DishStock;
import com.foodapp.restaurant.Restaurant;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Restaurant restaurant = new Restaurant("Saravana Bhavan");
        restaurant.addDish(new MenuItem("Masala Dosa", 120));
        restaurant.addDish(new MenuItem("Paneer Tikka", 250));
        restaurant.addDish(new MenuItem("Chicken Biryani", 320, false));
        restaurant.addDish(new MenuItem("Filter Coffee", 60));

        System.out.println(restaurant.getName() + ", cheapest first:");
        restaurant.menuCheapestFirst().forEach(item -> System.out.println("  " + item));
        System.out.println("Veg dishes: " + restaurant.vegDishes().size());

        // Complaint 1: likes counted once per user
        restaurant.like("rahul");
        restaurant.like("rahul");
        restaurant.like("rahul");
        restaurant.like("priya");
        System.out.println();
        System.out.println("Likes after Rahul tapped 3 times: " + restaurant.getLikes());

        // equals and hashCode: two equal dosas count once in a Set
        Set<MenuItem> dishes = new HashSet<>();
        dishes.add(new MenuItem("Masala Dosa", 120));
        dishes.add(new MenuItem("Masala Dosa", 120));
        System.out.println("Two equal dosas in a Set: " + dishes.size());

        // Complaints 2 and 3: Map lookup, and the kitchen cooks in arrival order
        Repository<DeliveryPartner> partners = new Repository<>();
        partners.save("P1", new DeliveryPartner("Ravi"));
        partners.save("P2", new DeliveryPartner("Meena"));

        Order first = new Order(DeliveryType.STANDARD);
        first.addItem(restaurant.findDish("Masala Dosa"));
        first.addItem(restaurant.findDish("Filter Coffee"));
        first.assignPartner(partners.findById("P1"));

        Order second = new Order(DeliveryType.EXPRESS);
        second.addItem(restaurant.findDish("Chicken Biryani"));
        second.assignPartner(partners.findById("P2"));

        Order third = new Order(DeliveryType.STANDARD);
        third.addItem(restaurant.findDish("Masala Dosa"));
        third.assignPartner(partners.findById("P1"));

        restaurant.sendToKitchen(first);
        restaurant.sendToKitchen(second);
        restaurant.sendToKitchen(third);

        System.out.println();
        System.out.println("Kitchen cooks in arrival order:");
        Order next = restaurant.nextOrderToCook();
        while (next != null) {
            System.out.println("  " + next);
            next = restaurant.nextOrderToCook();
        }

        // Complaint 4: an unknown dish is an exception, not a null
        System.out.println();
        try {
            restaurant.findDish("Pizza");
        } catch (ItemNotFoundException e) {
            System.out.println("Search: " + e.getMessage());
        }

        // A checked exception: the compiler made us handle a low balance
        Wallet wallet = new Wallet();
        wallet.addMoney(300);
        try {
            wallet.pay(first.getTotalAmount());
            System.out.println("Paid for order #" + first.getOrderId());
            wallet.pay(second.getTotalAmount());
            System.out.println("Paid for order #" + second.getOrderId());
        } catch (InsufficientBalanceException e) {
            System.out.println("Payment failed: " + e.getMessage() + ". Add Rs " + e.getShortBy() + " to continue.");
        }

        // Complaint 5: two customers order the last biryani at the same moment
        DishStock lastBiryani = new DishStock(1);
        Thread rahul = new Thread(() -> lastBiryani.order());
        Thread priya = new Thread(() -> lastBiryani.order());
        rahul.start();
        priya.start();
        rahul.join();
        priya.join();
        System.out.println();
        System.out.println("Last biryani: " + lastBiryani.getConfirmed() + " of 2 orders confirmed, "
                + lastBiryani.getPlatesLeft() + " plates left");
    }
}
