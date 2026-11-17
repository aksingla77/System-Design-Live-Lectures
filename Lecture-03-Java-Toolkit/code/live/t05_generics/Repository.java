package t05_generics;

import java.util.HashMap;
import java.util.Map;

class Repository<T> {
    private final Map<String, T> items = new HashMap<>();

    void save(String id, T item) {
        items.put(id, item);
    }

    T findById(String id) {
        return items.get(id);
    }

    int count() {
        return items.size();
    }
}

// class Map<K, V> {
// }


// T = Integer