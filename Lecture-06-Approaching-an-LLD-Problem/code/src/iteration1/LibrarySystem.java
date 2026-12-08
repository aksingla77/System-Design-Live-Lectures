package iteration1;

import java.util.ArrayList;
import java.util.List;

// Iteration 1: the first working version, straight from the class diagram.
// Interview style: every class in one file, no getters and setters.

enum BookStatus { AVAILABLE, ISSUED }

// The title: one per book, however many copies the library owns
class Book {
    String title;
    String author;
    List<BookItem> items = new ArrayList<BookItem>();

    Book(String title, String author) {
        this.title = title;
        this.author = author;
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

// One physical copy on the shelf. Has a Book, is not a Book.
class BookItem {
    String barcode;
    Book book;                  // back reference to its title
    BookStatus status = BookStatus.AVAILABLE;

    BookItem(String barcode, Book book) {
        this.barcode = barcode;
        this.book = book;
    }
}

// Abstract: nobody is just a "User". You are a Member or a Librarian.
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

// The borrowing record: who took which copy, and when. Days are plain ints.
class Loan {
    Member member;
    BookItem bookItem;
    int issueDate;
    int dueDate;
    int returnDate = -1;        // -1 means not returned yet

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

class Library {
    List<Book> books = new ArrayList<Book>();
    List<Member> members = new ArrayList<Member>();
    List<Loan> loans = new ArrayList<Loan>();

    void addBook(Book book) {
        books.add(book);
    }

    void registerMember(Member member) {
        members.add(member);
    }

    List<Book> searchByTitle(String query) {
        List<Book> results = new ArrayList<Book>();
        for (Book book : books) {
            if (book.title.toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    List<Book> searchByAuthor(String query) {
        List<Book> results = new ArrayList<Book>();
        for (Book book : books) {
            if (book.author.toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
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

    int returnBook(Loan loan, int today) {
        loan.returnDate = today;
        loan.bookItem.status = BookStatus.AVAILABLE;
        loan.member.issuedLoans.remove(loan);

        int fine = 0;
        int ratePerDay = 10;                    // fine rule, hard-coded
        if (loan.isOverdue(today)) {
            fine = (today - loan.dueDate) * ratePerDay;
        }
        System.out.println(loan.member.name + " returned "
                + loan.bookItem.book.title + ", fine Rs " + fine);
        return fine;
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();
        Librarian librarian = new Librarian("L1", "Meena", "meena@lib.com");

        Book cleanCode = new Book("Clean Code", "Robert Martin");
        librarian.addBook(library, cleanCode);
        librarian.addBookItem(cleanCode, "B1");
        librarian.addBookItem(cleanCode, "B2");

        Book sapiens = new Book("Sapiens", "Yuval Harari");
        librarian.addBook(library, sapiens);
        librarian.addBookItem(sapiens, "B3");

        Member asha = new Member("M1", "Asha", "asha@mail.com", 2);
        Member ravi = new Member("M2", "Ravi", "ravi@mail.com", 1);
        library.registerMember(asha);
        library.registerMember(ravi);

        System.out.println("Search 'clean': " + library.searchByTitle("clean").size() + " book");

        Loan l1 = library.issueBook(asha, cleanCode.getAvailableItem(), 1, 14);
        Loan l2 = library.issueBook(ravi, cleanCode.getAvailableItem(), 1, 14);
        library.issueBook(ravi, sapiens.getAvailableItem(), 2, 14);     // Ravi's limit is 1
        library.issueBook(asha, cleanCode.getAvailableItem(), 3, 14);   // both copies are out

        library.returnBook(l1, 10);     // on time
        library.returnBook(l2, 20);     // due day 15, returned day 20
    }
}

// Run this one to see what goes wrong with iteration 1
class ProblemsDemo {
    public static void main(String[] args) {
        // Problem 1: anyone can create a second Library
        Library library1 = new Library();
        Library library2 = new Library();
        Librarian librarian = new Librarian("L1", "Meena", "meena@lib.com");
        librarian.addBook(library1, new Book("Clean Code", "Robert Martin"));
        librarian.addBook(library2, new Book("Sapiens", "Yuval Harari"));   // wrong object
        System.out.println("library1 search 'Sapiens': " + library1.searchByTitle("Sapiens").size());
        System.out.println("library2 search 'Sapiens': " + library2.searchByTitle("Sapiens").size());

        // Problem 2: search by genre? There is no such method.
        // library1.searchByGenre("fiction");   // does not compile. We must open Library and add it.

        // Problem 3: the fine rule lives inside returnBook()
        // "Flat Rs 50 for any late return" means rewriting returnBook().
    }
}
