package step0_what_we_built;

// What we built in class (Rough/LibrarySystem.java, unchanged).
// Problem 1 is already solved here: BookItem stores its Book, so copy.book.title works.
// Next: problem 2 (new fine rules) and problem 3 (search by genre).

import java.util.ArrayList;
import java.util.List;

enum BookStatus{ AVAILABLE, ISSUED }

class Book{
    String title;
    String author;
    List<BookItem> bookItems = new ArrayList<>();
    Book(String title, String author){
        this.title=title; 
        this.author=author;
    }

    BookItem addCopy(String barcode){
        //also check if current barcode already exists -> throw error
        BookItem bookItem = new BookItem(barcode, this);
        bookItems.add(bookItem);
        return bookItem; //If Not returned what would happen?
    }

    BookItem getAvailableCopy(){
        for(BookItem copy : bookItems){
            if(copy.bookStatus==BookStatus.AVAILABLE) return copy;
        }
        return null;
    }
}

class BookItem{
    String barcode;
    BookStatus bookStatus = BookStatus.AVAILABLE;
    Book book;

    BookItem(String barcode, Book book){
        this.barcode = barcode;
        this.book = book;
    }
}

abstract class User{
    String userId;
    String name;
    User(String userId, String name){
        this.userId = userId;
        this.name = name;
    }
}

class Member extends User{
    int maxBorrowingLimit;
    List<Loan> issuedLoans = new ArrayList<>();
    Member(String userId, String name, int borrowingLimit){
        super(userId, name);
        this.maxBorrowingLimit = borrowingLimit;
    }
    boolean canIssue(){ 
        return issuedLoans.size()<maxBorrowingLimit;
    }
}

class Librarian extends User{
    Librarian(String userId, String name){
        super(userId, name);
    }
}

class Loan{
    Member member;
    BookItem bookItem;
    int issueDate;
    int dueDate; 
    int returnDate = -1; //->not returned yet 
    Loan(Member member, BookItem bookItem, int issueDate, int dueDate) {
        this.member = member;
        this.bookItem = bookItem;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }
    boolean isOverdue(int today){ 
        int day = (returnDate == -1) ? today : returnDate;
        return day > dueDate;
    }
}

//Why librarian removed??????

class Library{
    List<Book> books = new ArrayList<>();
    List<Member> members = new ArrayList<>();
    List<Loan> loans = new ArrayList<>();

    Library(){}
    void addBook(Book book){
        books.add(book);
    }
    BookItem addBookItem(Book book, String barcode){
        return book.addCopy(barcode);
    }
    void registerMember(Member member){
        members.add(member);
    }
    List<Book> searchByTitle(String query){
        List<Book> result = new ArrayList<>();
        for(Book book : books){
            if(book.title.toLowerCase().contains(query.toLowerCase())){
                result.add(book);
            }
        }
        return result;

    }
    List<Book> searchByAuthor(String query){
        List<Book> result = new ArrayList<>();
        for(Book book : books){
            if(book.author.toLowerCase().contains(query.toLowerCase())){
                result.add(book);
            }
        }
        return result;
    }

    Loan issueBook(Member member, BookItem copy, int today, int days){
        if (!member.canIssue()) {
            System.out.println(member.name + " has reached the limit");
            return null;
        }
        if (copy.bookStatus != BookStatus.AVAILABLE) {
            System.out.println("This copy is already issued");
            return null;
        }
        copy.bookStatus = BookStatus.ISSUED;
        Loan loan = new Loan(member, copy, today, today+days);
        member.issuedLoans.add(loan);
        loans.add(loan);
        System.out.println(member.name + " borrowed copy " + copy.barcode + ", due day " + loan.dueDate);
        return loan;
    }
    int returnBook(Loan loan, int today){
        loan.returnDate = today;
        loan.bookItem.bookStatus = BookStatus.AVAILABLE;
        loan.member.issuedLoans.remove(loan);

        //calculate fine;
        int fine = 0;
        if (loan.isOverdue(today)) {
            fine = (today - loan.dueDate) * 10;      // Rs 10 per day
        }
        return fine;
    }

}


public class LibrarySystem {
    public static void main(String[] args){
        Library library = new Library();

        Book cleanCode = new Book("Clean Code", "Robert Martin");
        Book sapiens = new Book("Sapiens", "Yuval Harari");
        library.addBook(cleanCode);
        library.addBook(sapiens);
        library.addBookItem(cleanCode, "B1");
        library.addBookItem(cleanCode, "B2");
        library.addBookItem(sapiens, "B3");
        library.addBook(new Book("Fake Book", "Nobody"));

        Member asha = new Member("M1", "Asha", 3);
        library.registerMember(asha);

        System.out.println("Title 'clean': " + library.searchByTitle("clean").size());
        System.out.println("Author 'harari': " + library.searchByAuthor("harari").size());

        BookItem copy = cleanCode.getAvailableCopy();
        Loan loan = library.issueBook(asha, copy, 1, 14);

        System.out.println("tile of the book borrowed by asha is: " + copy.book.title);

        int fine = library.returnBook(loan, 20);           // due day 15, returned day 20
        System.out.println("Fine = " + fine);
    }
}
