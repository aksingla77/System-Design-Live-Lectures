package slide05_invoice.after;

// Changes only when the DBA changes the database
class InvoiceRepository {
    void save(Invoice invoice) {
        System.out.println("PostgreSQL: INSERT INTO invoices VALUES ('"
                + invoice.getCustomer() + "', " + invoice.total() + ")");
    }
}
