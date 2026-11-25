package f18_library;

public class Librarian extends User {
    public Librarian(String id, String name) {
        super(id, name);
    }

    // dependency: the librarian uses a Library and a Book, but keeps neither
    public void addBook(Library library, Book book) {
        library.add(book);
    }
}
