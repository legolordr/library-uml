package library;

public interface IBorrowable {
    boolean isAvailable();

    void checkOut();

    void checkIn();
}
