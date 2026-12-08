package iteration2;

import java.util.ArrayList;
import java.util.List;

// Iteration 2: same classes, three responsibilities pulled out of Library.
//   1. Only one Library can exist          (private constructor + getInstance)
//   2. Search rules are separate classes   (BookSearcher)
//   3. Fine rules are separate classes     (FineCalculator)

enum BookStatus { AVAILABLE, ISSUED }

class Book {
    String title;
    String author;
    String genre;               // new data for the "search by genre" request
    List<BookItem> items = new ArrayList<BookItem>();

    Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    BookItem addItem(String barcode) {
        BookItem item = new BookItem(barcode, this);
        items.add(item);
        return item;
    }

    BookItem getAvailableItem() {
        for (BookItem item : items) {
            if (item.status == BookStatus.AVAILABLE) {
                return item;
            }
        }
        return null;
    }
}

class BookItem {
    String barcode;
    Book book;
    BookStatus status = BookStatus.AVAILABLE;

    BookItem(String barcode, Book book) {
        this.barcode = barcode;
        this.book = book;
    }
}

abstract class User {
    String userId;
    String name;
    String email;

    User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }
}

class Member extends User {
    int maxBooksAllowed;
    List<Loan> issuedLoans = new ArrayList<Loan>();

    Member(String userId, String name, String email, int maxBooksAllowed) {
        super(userId, name, email);
        this.maxBooksAllowed = maxBooksAllowed;
    }

    boolean canIssue() {
        return issuedLoans.size() < maxBooksAllowed;
    }
}

class Librarian extends User {
    Librarian(String userId, String name, String email) {
        super(userId, name, email);
    }

    void addBook(Library library, Book book) {
        library.addBook(book);
    }

    BookItem addBookItem(Book book, String barcode) {
        return book.addItem(barcode);
    }
}

class Loan {
    Member member;
    BookItem bookItem;
    int issueDate;
    int dueDate;
    int returnDate = -1;

    Loan(Member member, BookItem bookItem, int issueDate, int dueDate) {
        this.member = member;
        this.bookItem = bookItem;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    boolean isOverdue(int today) {
        int day = (returnDate == -1) ? today : returnDate;
        return day > dueDate;
    }
}

// ---- Fix 2: one class per search rule ----
interface BookSearcher {
    List<Book> search(List<Book> books, String query);
}

class SearchByTitle implements BookSearcher {
    public List<Book> search(List<Book> books, String query) {
        List<Book> results = new ArrayList<Book>();
        for (Book book : books) {
            if (book.title.toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }
}

class SearchByAuthor implements BookSearcher {
    public List<Book> search(List<Book> books, String query) {
        List<Book> results = new ArrayList<Book>();
        for (Book book : books) {
            if (book.author.toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }
}

// Added later. Library did not change.
class SearchByGenre implements BookSearcher {
    public List<Book> search(List<Book> books, String query) {
        List<Book> results = new ArrayList<Book>();
        for (Book book : books) {
            if (book.genre.equalsIgnoreCase(query)) {
                results.add(book);
            }
        }
        return results;
    }
}

// ---- Fix 3: one class per fine rule ----
interface FineCalculator {
    int calculateFine(Loan loan, int today);
}

class PerDayFine implements FineCalculator {
    int ratePerDay;

    PerDayFine(int ratePerDay) {
        this.ratePerDay = ratePerDay;
    }

    public int calculateFine(Loan loan, int today) {
        if (!loan.isOverdue(today)) {
            return 0;
        }
        return (today - loan.dueDate) * ratePerDay;
    }
}

// Added later. Library did not change.
class FlatFine implements FineCalculator {
    int amount;

    FlatFine(int amount) {
        this.amount = amount;
    }

    public int calculateFine(Loan loan, int today) {
        return loan.isOverdue(today) ? amount : 0;
    }
}

class Library {
    // ---- Fix 1: only one Library ----
    private static Library instance;

    private Library() {
    }

    static Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    List<Book> books = new ArrayList<Book>();
    List<Member> members = new ArrayList<Member>();
    List<Loan> loans = new ArrayList<Loan>();

    void addBook(Book book) {
        books.add(book);
    }

    void registerMember(Member member) {
        members.add(member);
    }

    List<Book> searchBooks(BookSearcher searcher, String query) {
        return searcher.search(books, query);
    }

    Loan issueBook(Member member, BookItem item, int today, int days) {
        if (item == null) {
            System.out.println("No copy available");
            return null;
        }
        if (!member.canIssue()) {
            System.out.println(member.name + " has reached the limit");
            return null;
        }
        if (item.status != BookStatus.AVAILABLE) {
            System.out.println("This copy is already issued");
            return null;
        }
        item.status = BookStatus.ISSUED;
        Loan loan = new Loan(member, item, today, today + days);
        member.issuedLoans.add(loan);
        loans.add(loan);
        System.out.println(member.name + " borrowed " + item.book.title
                + " [" + item.barcode + "], due day " + loan.dueDate);
        return loan;
    }

    int returnBook(Loan loan, FineCalculator fineCalculator, int today) {
        loan.returnDate = today;
        loan.bookItem.status = BookStatus.AVAILABLE;
        loan.member.issuedLoans.remove(loan);

        int fine = fineCalculator.calculateFine(loan, today);
        System.out.println(loan.member.name + " returned "
                + loan.bookItem.book.title + ", fine Rs " + fine);
        return fine;
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = Library.getInstance();
        // Library other = new Library();   // does not compile: the constructor is private
        System.out.println("Same library everywhere: " + (library == Library.getInstance()));

        Librarian librarian = new Librarian("L1", "Meena", "meena@lib.com");
        Book cleanCode = new Book("Clean Code", "Robert Martin", "Programming");
        Book sapiens = new Book("Sapiens", "Yuval Harari", "History");
        librarian.addBook(library, cleanCode);
        librarian.addBook(library, sapiens);
        librarian.addBookItem(cleanCode, "B1");
        librarian.addBookItem(sapiens, "B2");
        librarian.addBookItem(sapiens, "B3");

        System.out.println("By title 'clean': " + library.searchBooks(new SearchByTitle(), "clean").size());
        System.out.println("By author 'harari': " + library.searchBooks(new SearchByAuthor(), "harari").size());
        System.out.println("By genre 'history': " + library.searchBooks(new SearchByGenre(), "history").size());

        Member asha = new Member("M1", "Asha", "asha@mail.com", 2);
        library.registerMember(asha);
        Loan l1 = library.issueBook(asha, sapiens.getAvailableItem(), 1, 14);
        Loan l2 = library.issueBook(asha, sapiens.getAvailableItem(), 1, 14);

        library.returnBook(l1, new PerDayFine(10), 17);     // 2 days late: 2 x 10
        library.returnBook(l2, new FlatFine(50), 17);       // same 2 days, flat rule
    }
}
