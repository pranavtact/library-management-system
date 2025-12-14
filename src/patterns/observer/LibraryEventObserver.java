package patterns.observer;

/**
 * Observer interface for the Observer design pattern.
 * Demonstrates abstraction and loose coupling.
 */
public interface LibraryEventObserver {
    void onBookAdded(String isbn, String title);
    void onBookRemoved(String isbn, String title);
    void onBookBorrowed(String isbn, String patronId);
    void onBookReturned(String isbn, String patronId);
}
