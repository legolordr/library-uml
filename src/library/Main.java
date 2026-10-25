package library;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Author bulgakov = new Author(1, "Mikhail Bulgakov");
        Book master = new Book("The Master and Margarita", 1);
        master.addAuthor(bulgakov);

        Member anna = new Member(101, "Anna");
        Member ivan = new Member(102, "Ivan");

        Loan loan = anna.borrow(master, LocalDate.of(2026, 10, 1));
        System.out.println("Anna got the book: " + (loan != null));

        ivan.reserve(master);
        System.out.println("Ivan got the book: " + (ivan.borrow(master, LocalDate.of(2026, 10, 2)) != null));

        int fine = anna.returnBook(loan, LocalDate.of(2026, 10, 20));
        System.out.println("Anna's fine: " + fine);
    }
}
