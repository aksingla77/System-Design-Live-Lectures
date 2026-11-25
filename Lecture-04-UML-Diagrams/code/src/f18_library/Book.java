package f18_library;

import java.util.ArrayList;
import java.util.List;

public final class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final List<BookItem> copies = new ArrayList<>();    // composition, 1..*

    public Book(String isbn, String title, String author, int numberOfCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        for (int i = 1; i <= numberOfCopies; i++) {
            copies.add(new BookItem(isbn + "-" + i, this));
        }
    }

    public BookItem findFreeCopy() {
        for (BookItem copy : copies) {
            if (!copy.isBorrowed()) {
                return copy;
            }
        }
        return null;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}
