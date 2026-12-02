package slide05_invoice.after;

import java.util.Map;

// Changes only when the design team changes the layout
class InvoicePrinter {
    void print(Invoice invoice) {
        System.out.println("INVOICE for " + invoice.getCustomer());
        for (Map.Entry<String, Integer> e : invoice.getItems().entrySet()) {
            System.out.println("  " + e.getKey() + "  Rs " + e.getValue());
        }
        System.out.println("  Total with GST: Rs " + invoice.total());
    }
}
