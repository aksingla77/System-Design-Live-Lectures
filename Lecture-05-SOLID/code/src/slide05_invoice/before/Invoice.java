package slide05_invoice.before;

import java.util.LinkedHashMap;
import java.util.Map;

// One class, three jobs, three teams
class Invoice {
    private final String customer;
    private final Map<String, Integer> items = new LinkedHashMap<>();

    Invoice(String customer) {
        this.customer = customer;
    }

    void addItem(String item, int price) {
        items.put(item, price);
    }

    int total() {                               // Finance: GST rule
        int sum = 0;
        for (int price : items.values()) {
            sum += price;
        }
        return sum + sum * 18 / 100;
    }

    void print() {                              // Design team: layout
        System.out.println("INVOICE for " + customer);
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            System.out.println("  " + e.getKey() + "  Rs " + e.getValue());
        }
        System.out.println("  Total with GST: Rs " + total());
    }

    void saveToDatabase() {                     // DBA: MySQL
        System.out.println("MySQL: INSERT INTO invoices VALUES ('" + customer + "', " + total() + ")");
    }
}
