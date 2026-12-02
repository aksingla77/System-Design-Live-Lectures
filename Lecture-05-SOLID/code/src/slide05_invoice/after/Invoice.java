package slide05_invoice.after;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Only data and the total. Changes only when Finance changes the GST rule.
class Invoice {
    private final String customer;
    private final Map<String, Integer> items = new LinkedHashMap<>();

    Invoice(String customer) {
        this.customer = customer;
    }

    void addItem(String item, int price) {
        items.put(item, price);
    }

    int total() {
        int sum = 0;
        for (int price : items.values()) {
            sum += price;
        }
        return sum + sum * 18 / 100;
    }

    String getCustomer() {
        return customer;
    }

    Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }
}
