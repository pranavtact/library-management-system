package patterns.observer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * LibraryLogger implements the Observer pattern to log library events.
 */
public class LibraryLogger implements LibraryEventObserver {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onBookAdded(String isbn, String title) {
        log("Book added to library - ISBN: " + isbn + ", Title: " + title);
    }

    @Override
    public void onBookRemoved(String isbn, String title) {
        log("Book removed from library - ISBN: " + isbn + ", Title: " + title);
    }

    @Override
    public void onBookBorrowed(String isbn, String patronId) {
        log("Book borrowed - ISBN: " + isbn + ", Patron ID: " + patronId);
    }

    @Override
    public void onBookReturned(String isbn, String patronId) {
        log("Book returned - ISBN: " + isbn + ", Patron ID: " + patronId);
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] LibraryLogger - %s", LocalDateTime.now().format(formatter), message));
    }
}
