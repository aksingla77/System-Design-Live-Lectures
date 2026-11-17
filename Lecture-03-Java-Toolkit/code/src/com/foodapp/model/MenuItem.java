package com.foodapp.model;

import java.util.Objects;

public class MenuItem {
    private final String name;
    private final double price;
    private final boolean isVeg;

    public MenuItem(String name, double price, boolean isVeg) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.name = name;
        this.price = price;
        this.isVeg = isVeg;
    }

    public MenuItem(String name, double price) {
        this(name, price, true);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public boolean isVeg() {
        return isVeg;
    }

    // Lecture 3: two dishes with the same values are equal, so HashSet and HashMap treat them as one
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuItem)) {
            return false;
        }
        MenuItem item = (MenuItem) other;
        return Double.compare(price, item.price) == 0 && isVeg == item.isVeg && name.equals(item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, isVeg);
    }

    @Override
    public String toString() {
        return name + " (Rs " + price + ", " + (isVeg ? "veg" : "non-veg") + ")";
    }
}
