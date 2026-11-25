package f18_library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Member extends User {
    public static final int MAX_LOANS = 5;

    private final List<Loan> loans = new ArrayList<>();         // 0..5

    public Member(String id, String name) {
        super(id, name);
    }

    public Loan borrow(Book book, LocalDate today) {
        if (loans.size() == MAX_LOANS) {
            throw new IllegalStateException(name + " already has " + MAX_LOANS + " books");
        }
        BookItem copy = book.findFreeCopy();
        if (copy == null) {
            throw new IllegalStateException("No free copy of " + book.getTitle());
        }
        copy.setBorrowed(true);
        Loan loan = new Loan(copy, today.plusDays(14));
        loans.add(loan);
        return loan;
    }
}
