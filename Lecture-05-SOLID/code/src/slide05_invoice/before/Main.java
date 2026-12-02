package slide05_invoice.before;

public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Asha");
        invoice.addItem("Keyboard", 1000);
        invoice.addItem("Mouse", 500);

        invoice.print();
        invoice.saveToDatabase();

        // DBA: "we are moving to PostgreSQL".
        // We have to open Invoice, the same file that holds the GST rule.
    }
}
