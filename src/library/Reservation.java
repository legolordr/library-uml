package library;


public class Reservation {

    private final Book book;

    Reservation(Book book) {
        this.book = book;
    }

    public Book getBook() { return book; }
}
