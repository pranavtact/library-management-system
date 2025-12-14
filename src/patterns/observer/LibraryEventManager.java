package patterns.observer;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * LibraryEventManager manages observers and notifies them of library events.
 * Implements the Observer design pattern.
 */
public class LibraryEventManager {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<LibraryEventObserver> observers = new ArrayList<>();

    public void subscribe(LibraryEventObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            log("Observer subscribed: " + observer.getClass().getSimpleName());
        }
    }

    public void unsubscribe(LibraryEventObserver observer) {
        observers.remove(observer);
        log("Observer unsubscribed: " + observer.getClass().getSimpleName());
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] %s - %s", LocalDateTime.now().format(formatter), "LibraryEventManager", message));
    }

    public void notifyBookAdded(String isbn, String title) {
        observers.forEach(observer -> observer.onBookAdded(isbn, title));
    }

    public void notifyBookRemoved(String isbn, String title) {
        observers.forEach(observer -> observer.onBookRemoved(isbn, title));
    }

    public void notifyBookBorrowed(String isbn, String patronId) {
        observers.forEach(observer -> observer.onBookBorrowed(isbn, patronId));
    }

    public void notifyBookReturned(String isbn, String patronId) {
        observers.forEach(observer -> observer.onBookReturned(isbn, patronId));
    }
}
