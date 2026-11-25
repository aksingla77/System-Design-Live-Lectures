package f18_library;

public class BookItem {
    private final String barcode;
    private final Book book;
    private boolean borrowed;

    BookItem(String barcode, Book book) {   // only Book creates copies
        this.barcode = barcode;
        this.book = book;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getBarcode() {
        return barcode;
    }

    public Book getBook() {
        return book;
    }
}
