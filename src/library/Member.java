package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Member extends Person {

    private final List<Loan> loans = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public Member(int id, String name) {
        super(id, name);
    }


    public boolean canBorrow(IBorrowable item) {
        return item.isAvailable();
    }

    public Loan borrow(Book book, LocalDate today) {
        if (!canBorrow(book)) return null;
        book.checkOut();
        Loan loan = new Loan(book, today);
        loans.add(loan);
        return loan;
    }


    public int returnBook(Loan loan, LocalDate today) {
        loans.remove(loan);
        loan.getBook().checkIn();
        return loan.calculateFine(today);
    }

    public Reservation reserve(Book book) {
        Reservation reservation = new Reservation(book);
        reservations.add(reservation);
        return reservation;
    }
}
