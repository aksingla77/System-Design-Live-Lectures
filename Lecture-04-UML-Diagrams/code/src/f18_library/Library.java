package f18_library;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private final String name;
    private final Map<String, Book> books = new HashMap<>();    // aggregation, *

    public Library(String name) {
        this.name = name;
    }

    void add(Book book) {
        books.put(book.getIsbn(), book);
    }

    public Book find(String isbn) {
        return books.get(isbn);
    }

    public String getName() {
        return name;
    }
}
