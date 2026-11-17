package com.foodapp.model;

import com.foodapp.enums.DeliveryType;
import com.foodapp.enums.OrderStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    public static final int MAX_ITEMS = 20;
    private static int orderCounter = 0;

    private final int orderId;
    private final DeliveryType deliveryType;
    private final List<MenuItem> items = new ArrayList<>();   // aggregation: the dishes come from the menu
    private DeliveryPartner partner;                          // association: assigned later, can change
    private OrderStatus status;

    public Order(DeliveryType deliveryType) {
        orderCounter++;
        this.orderId = orderCounter;
        this.deliveryType = deliveryType;
        this.status = OrderStatus.PLACED;
    }

    public void addItem(MenuItem item) {
        if (items.size() >= MAX_ITEMS) {
            throw new IllegalStateException("An order can have at most " + MAX_ITEMS + " items");
        }
        items.add(item);
    }

    public void assignPartner(DeliveryPartner partner) {
        this.partner = partner;
    }

    public double getTotalAmount() {
        double total = deliveryType.getFee();
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void updateStatus(OrderStatus newStatus) {
        this.status = newStatus;
    }

    public static int getTotalOrders() {
        return orderCounter;
    }

    public int getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public DeliveryPartner getPartner() {
        return partner;
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public String toString() {
        String by = partner == null ? "no partner yet" : partner.getName();
        return "Order #" + orderId + " " + items + " | total Rs " + getTotalAmount() + " | " + status + " | " + by;
    }
}
