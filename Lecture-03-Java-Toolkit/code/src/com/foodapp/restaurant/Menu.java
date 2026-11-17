package com.foodapp.restaurant;

import com.foodapp.exception.ItemNotFoundException;
import com.foodapp.model.MenuItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Composition, not inheritance: Menu HAS a map, so only Menu's own methods can change it
public class Menu {
    private final Map<String, MenuItem> items = new LinkedHashMap<>();

    public void addItem(MenuItem item) {
        if (items.containsKey(item.getName())) {
            throw new IllegalArgumentException(item.getName() + " is already on the menu");
        }
        items.put(item.getName(), item);
    }

    public MenuItem find(String name) {
        MenuItem item = items.get(name);
        if (item == null) {
            throw new ItemNotFoundException(name);
        }
        return item;
    }

    public List<MenuItem> sortedByPrice() {
        List<MenuItem> sorted = new ArrayList<>(items.values());
        sorted.sort(Comparator.comparing(MenuItem::getPrice));
        return sorted;
    }

    public List<MenuItem> vegOnly() {
        List<MenuItem> veg = new ArrayList<>(items.values());
        veg.removeIf(item -> !item.isVeg());
        return Collections.unmodifiableList(veg);
    }

    public int size() {
        return items.size();
    }
}
