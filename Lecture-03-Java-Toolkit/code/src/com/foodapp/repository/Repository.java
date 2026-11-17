package com.foodapp.repository;

import java.util.HashMap;
import java.util.Map;

// One class that stores any type by id: Repository<MenuItem>, Repository<DeliveryPartner>, ...
public class Repository<T> {
    private final Map<String, T> items = new HashMap<>();

    public void save(String id, T item) {
        items.put(id, item);
    }

    public T findById(String id) {
        return items.get(id);
    }

    public int count() {
        return items.size();
    }
}
