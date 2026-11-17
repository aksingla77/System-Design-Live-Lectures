package t06_exceptions;

import java.util.HashMap;
import java.util.Map;

class Menu {
    private final Map<String, MenuItem> items = new HashMap<>();

    void add(MenuItem item) {
        items.put(item.getName(), item);
    }

    MenuItem findItem(String name) {
        if (!items.containsKey(name)) {
            throw new ItemNotFoundException(name);                 // new
        }
        return items.get(name);
    }
}
