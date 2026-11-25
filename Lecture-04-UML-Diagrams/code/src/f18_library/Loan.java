package f18_library;

import java.time.LocalDate;

public class Loan {
    private final BookItem item;            // association, exactly 1
    private final LocalDate dueDate;

    public Loan(BookItem item, LocalDate dueDate) {
        this.item = item;
        this.dueDate = dueDate;
    }

    public BookItem getItem() {
        return item;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
