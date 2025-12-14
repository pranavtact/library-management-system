package models;

/**
 * Book class represents a book in the library.
 * Demonstrates encapsulation and immutability principles.
 */
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int publicationYear;
    private BookStatus status;
    private int quantity;

    public enum BookStatus {
        AVAILABLE,
        BORROWED,
        RESERVED
    }

    public Book(String isbn, String title, String author, int publicationYear, int quantity) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.quantity = quantity;
        this.status = BookStatus.AVAILABLE;
    }

    // Getters (Encapsulation)
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", status=" + status +
                ", quantity=" + quantity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return isbn.equals(book.isbn);
    }
}
