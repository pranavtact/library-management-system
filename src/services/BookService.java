package services;

import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import models.Book;
import patterns.observer.LibraryEventManager;

/**
 * BookService handles all book-related operations.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class BookService {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final Map<String, Book> bookInventory; // isbn -> Book
    private final LibraryEventManager eventManager;

    public BookService(LibraryEventManager eventManager) {
        this.bookInventory = new HashMap<>();
        this.eventManager = eventManager;
    }

    /**
     * Adds a book to the inventory.
     */
    public void addBook(Book book) {
        if (bookInventory.containsKey(book.getIsbn())) {
            Book existingBook = bookInventory.get(book.getIsbn());
            existingBook.setQuantity(existingBook.getQuantity() + book.getQuantity());
            log("Book quantity updated - ISBN: " + book.getIsbn() + ", New quantity: " + existingBook.getQuantity());
        } else {
            bookInventory.put(book.getIsbn(), book);
            log("New book added - ISBN: " + book.getIsbn() + ", Title: " + book.getTitle());
            eventManager.notifyBookAdded(book.getIsbn(), book.getTitle());
        }
    }

    /**
     * Removes a book from the inventory.
     */
    public boolean removeBook(String isbn) {
        Book book = bookInventory.remove(isbn);
        if (book != null) {
            log("Book removed - ISBN: " + isbn + ", Title: " + book.getTitle());
            eventManager.notifyBookRemoved(isbn, book.getTitle());
            return true;
        }
        log("Book not found for removal - ISBN: " + isbn);
        return false;
    }

    /**
     * Updates book information.
     */
    public boolean updateBook(String isbn, Book updatedBook) {
        if (!bookInventory.containsKey(isbn)) {
            log("Book not found for update - ISBN: " + isbn);
            return false;
        }
        bookInventory.put(isbn, updatedBook);
        log("Book updated - ISBN: " + isbn);
        return true;
    }

    /**
     * Searches for books by title.
     */
    public List<Book> searchByTitle(String title) {
        return bookInventory.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Searches for books by author.
     */
    public List<Book> searchByAuthor(String author) {
        return bookInventory.values().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Searches for a book by ISBN.
     */
    public Book searchByIsbn(String isbn) {
        return bookInventory.get(isbn);
    }

    /**
     * Gets the total number of books in inventory.
     */
    public int getTotalBookCount() {
        return bookInventory.values().stream()
                .mapToInt(Book::getQuantity)
                .sum();
    }

    /**
     * Gets all books in the inventory.
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(bookInventory.values());
    }

    /**
     * Gets a book by ISBN.
     */
    public Book getBook(String isbn) {
        return bookInventory.get(isbn);
    }

    /**
     * Checks if a book is available for borrowing.
     */
    public boolean isBookAvailable(String isbn) {
        Book book = bookInventory.get(isbn);
        return book != null && book.getQuantity() > 0 && book.getStatus() == Book.BookStatus.AVAILABLE;
    }

    /**
     * Decrements the quantity of available books.
     */
    public boolean decrementQuantity(String isbn) {
        Book book = bookInventory.get(isbn);
        if (book != null && book.getQuantity() > 0) {
            book.setQuantity(book.getQuantity() - 1);
            log("Book quantity decremented - ISBN: " + isbn + ", Remaining: " + book.getQuantity());
            return true;
        }
        return false;
    }

    /**
     * Increments the quantity of available books.
     */
    public boolean incrementQuantity(String isbn) {
        Book book = bookInventory.get(isbn);
        if (book != null) {
            book.setQuantity(book.getQuantity() + 1);
            log("Book quantity incremented - ISBN: " + isbn + ", Total: " + book.getQuantity());
            return true;
        }
        return false;
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] BookService - %s", LocalDateTime.now().format(formatter), message));
    }
}
