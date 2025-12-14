package library;

import java.util.*;
import models.Book;
import models.Patron;
import patterns.observer.LibraryEventManager;
import patterns.observer.LibraryLogger;
import services.BookService;
import services.LendingService;
import services.PatronService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * LibraryManagementSystem is the main facade class that coordinates all services.
 * Demonstrates the Facade pattern and SOLID principles.
 */
public class LibraryManagementSystem {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final BookService bookService;
    private final PatronService patronService;
    private final LendingService lendingService;
    private final LibraryEventManager eventManager;

    public LibraryManagementSystem() {
        this.eventManager = new LibraryEventManager();
        this.bookService = new BookService(eventManager);
        this.patronService = new PatronService();
        this.lendingService = new LendingService(bookService, patronService, eventManager);

        // Register observers
        eventManager.subscribe(new LibraryLogger());
        log("Library Management System initialized");
    }

    // Book Management Methods
    public void addBook(Book book) {
        bookService.addBook(book);
    }

    public boolean removeBook(String isbn) {
        return bookService.removeBook(isbn);
    }

    public Book searchBookByIsbn(String isbn) {
        return bookService.searchByIsbn(isbn);
    }

    public List<Book> searchBooksByTitle(String title) {
        return bookService.searchByTitle(title);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return bookService.searchByAuthor(author);
    }

    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    public int getTotalBookCount() {
        return bookService.getTotalBookCount();
    }

    // Patron Management Methods
    public void addPatron(Patron patron) {
        patronService.addPatron(patron);
    }

    public boolean removePatron(String patronId) {
        return patronService.removePatron(patronId);
    }

    public Patron getPatron(String patronId) {
        return patronService.getPatron(patronId);
    }

    public List<Patron> getAllPatrons() {
        return patronService.getAllPatrons();
    }

    public int getTotalPatronCount() {
        return patronService.getTotalPatronCount();
    }

    // Lending Methods
    public models.BorrowRecord checkoutBook(String patronId, String isbn) {
        return lendingService.checkoutBook(patronId, isbn);
    }

    public models.BorrowRecord returnBook(String recordId) {
        return lendingService.returnBook(recordId);
    }

    public List<models.BorrowRecord> getPatronBorrowHistory(String patronId) {
        return lendingService.getPatronBorrowHistory(patronId);
    }

    public List<models.BorrowRecord> getActiveBorrows(String patronId) {
        return lendingService.getActiveBorrows(patronId);
    }

    public List<models.BorrowRecord> getOverdueBooks(String patronId) {
        return lendingService.getOverdueBooks(patronId);
    }

    public List<models.BorrowRecord> getAllOverdueBooks() {
        return lendingService.getAllOverdueBooks();
    }

    // Getters for services
    public BookService getBookService() {
        return bookService;
    }

    public PatronService getPatronService() {
        return patronService;
    }

    public LendingService getLendingService() {
        return lendingService;
    }

    public LibraryEventManager getEventManager() {
        return eventManager;
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] LibraryManagementSystem - %s", LocalDateTime.now().format(formatter), message));
    }
}
