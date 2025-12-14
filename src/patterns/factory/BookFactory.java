package patterns.factory;

import models.*;

/**
 * BookFactory implements the Factory design pattern for creating Book objects.
 * Demonstrates abstraction and encapsulation of object creation.
 */
public class BookFactory {
    /**
     * Creates a new Book instance with validation.
     */
    public static Book createBook(String isbn, String title, String author, int publicationYear, int quantity) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        if (publicationYear < 0) {
            throw new IllegalArgumentException("Publication year must be positive");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative");
        }
        return new Book(isbn, title, author, publicationYear, quantity);
    }
}
