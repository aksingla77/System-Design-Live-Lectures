package slide05_invoice.after;

public class Main {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Asha");
        invoice.addItem("Keyboard", 1000);
        invoice.addItem("Mouse", 500);

        new InvoicePrinter().print(invoice);
        new InvoiceRepository().save(invoice);

        // The move to PostgreSQL touched only InvoiceRepository.
    }
}
