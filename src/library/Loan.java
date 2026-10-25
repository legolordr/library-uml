package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Composition: only Member creates loans (package-private constructor). */
public class Loan {
    private static final int LOAN_DAYS = 14;
    private static final int FINE_PER_DAY = 10;

    // Association: a loan refers to one book.
    private final Book book;
    private final LocalDate dueDate;

    Loan(Book book, LocalDate issueDate) {
        this.book = book;
        this.dueDate = issueDate.plusDays(LOAN_DAYS);
    }

    public Book getBook() { return book; }

    public int calculateFine(LocalDate returnDate) {
        long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        return lateDays > 0 ? (int) lateDays * FINE_PER_DAY : 0;
    }
}
