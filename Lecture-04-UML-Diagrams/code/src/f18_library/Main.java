package f18_library;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Library library = new Library("City Library");
        Librarian anita = new Librarian("L1", "Anita");
        anita.addBook(library, new Book("978-0132350884", "Clean Code", "Robert C. Martin", 2));

        Member rahul = new Member("M1", "Rahul");
        Member sara = new Member("M2", "Sara");
        Book cleanCode = library.find("978-0132350884");
        LocalDate today = LocalDate.of(2026, 1, 1);

        Loan first = rahul.borrow(cleanCode, today);
        Loan second = sara.borrow(cleanCode, today);
        System.out.println(rahul.getName() + " has copy " + first.getItem().getBarcode() + ", due " + first.getDueDate());
        System.out.println(sara.getName() + " has copy " + second.getItem().getBarcode() + ", due " + second.getDueDate());

        try {
            new Member("M3", "Vikram").borrow(cleanCode, today);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}
