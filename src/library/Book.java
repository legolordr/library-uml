package library;

import java.util.ArrayList;
import java.util.List;

/** Realization: Book implements IBorrowable. */
public class Book implements IBorrowable {
    private final String title;
    private int availableCopies;

    // Aggregation: authors are created outside and keep living without the book.
    private final List<Author> authors = new ArrayList<>();

    public Book(String title, int copies) {
        this.title = title;
        this.availableCopies = copies;
    }

    public void addAuthor(Author author) { authors.add(author); }

    public String getTitle() { return title; }

    @Override
    public boolean isAvailable() { return availableCopies > 0; }

    @Override
    public void checkOut() { availableCopies--; }

    @Override
    public void checkIn() { availableCopies++; }
}
