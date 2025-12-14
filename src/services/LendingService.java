package services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import models.BorrowRecord;
import patterns.observer.LibraryEventManager;

/**
 * LendingService handles book borrowing and returning operations.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class LendingService {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final int BORROWING_PERIOD_DAYS = 14;
    private static final int MAX_BORROWING_LIMIT = 5;

    private final Map<String, BorrowRecord> borrowRecords; // recordId -> BorrowRecord
    private final BookService bookService;
    private final PatronService patronService;
    private final LibraryEventManager eventManager;
    private int recordCounter = 0;

    public LendingService(BookService bookService, PatronService patronService, LibraryEventManager eventManager) {
        this.bookService = bookService;
        this.patronService = patronService;
        this.eventManager = eventManager;
        this.borrowRecords = new HashMap<>();
    }

    /**
     * Checks out a book for a patron.
     */
    public BorrowRecord checkoutBook(String patronId, String isbn) {
        if (!patronService.patronExists(patronId)) {
            log("Patron not found - ID: " + patronId);
            return null;
        }

        if (!bookService.isBookAvailable(isbn)) {
            log("Book not available for borrowing - ISBN: " + isbn);
            return null;
        }

        if (isPatronAtBorrowingLimit(patronId)) {
            log("Patron has reached borrowing limit - Patron ID: " + patronId);
            return null;
        }

        // Create borrow record
        String recordId = "RECORD-" + (++recordCounter);
        LocalDate dueDate = LocalDate.now().plusDays(BORROWING_PERIOD_DAYS);
        BorrowRecord record = new BorrowRecord(recordId, patronId, isbn, dueDate);

        // Update inventory
        bookService.decrementQuantity(isbn);
        borrowRecords.put(recordId, record);

        // Add to patron's history
        patronService.getPatron(patronId).addBorrowRecord(record);

        log("Book checked out - Record ID: " + recordId + ", Patron ID: " + patronId + ", ISBN: " + isbn + ", Due Date: " + dueDate);
        eventManager.notifyBookBorrowed(isbn, patronId);

        return record;
    }

    /**
     * Returns a book from a patron.
     */
    public BorrowRecord returnBook(String recordId) {
        BorrowRecord record = borrowRecords.get(recordId);
        if (record == null) {
            log("Borrow record not found - Record ID: " + recordId);
            return null;
        }

        if (record.isReturned()) {
            log("Book already returned - Record ID: " + recordId);
            return null;
        }

        record.returnBook();
        bookService.incrementQuantity(record.getIsbn());

        if (record.isOverdue()) {
            log("Book returned overdue - Record ID: " + recordId + ", Return Date: " + record.getReturnDate());
        }

        log("Book returned - Record ID: " + recordId + ", Patron ID: " + record.getPatronId() + ", ISBN: " + record.getIsbn());
        eventManager.notifyBookReturned(record.getIsbn(), record.getPatronId());

        return record;
    }

    /**
     * Gets a borrow record by ID.
     */
    public BorrowRecord getBorrowRecord(String recordId) {
        return borrowRecords.get(recordId);
    }

    /**
     * Gets all borrow records for a patron.
     */
    public List<BorrowRecord> getPatronBorrowHistory(String patronId) {
        return borrowRecords.values().stream()
                .filter(record -> record.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }

    /**
     * Gets active borrows for a patron (not yet returned).
     */
    public List<BorrowRecord> getActiveBorrows(String patronId) {
        return getPatronBorrowHistory(patronId).stream()
                .filter(record -> !record.isReturned())
                .collect(Collectors.toList());
    }

    /**
     * Gets overdue books for a patron.
     */
    public List<BorrowRecord> getOverdueBooks(String patronId) {
        return getActiveBorrows(patronId).stream()
                .filter(BorrowRecord::isOverdue)
                .collect(Collectors.toList());
    }

    /**
     * Gets all overdue books in the library.
     */
    public List<BorrowRecord> getAllOverdueBooks() {
        return borrowRecords.values().stream()
                .filter(BorrowRecord::isOverdue)
                .filter(record -> !record.isReturned())
                .collect(Collectors.toList());
    }

    /**
     * Checks if a patron is at their borrowing limit.
     */
    private boolean isPatronAtBorrowingLimit(String patronId) {
        int activeBorrows = (int) borrowRecords.values().stream()
                .filter(record -> record.getPatronId().equals(patronId) && !record.isReturned())
                .count();
        return activeBorrows >= MAX_BORROWING_LIMIT;
    }

    /**
     * Gets the borrowing limit.
     */
    public int getBorrowingLimit() {
        return MAX_BORROWING_LIMIT;
    }

    /**
     * Gets the borrowing period in days.
     */
    public int getBorrowingPeriodDays() {
        return BORROWING_PERIOD_DAYS;
    }

    /**
     * Gets total borrow records.
     */
    public int getTotalBorrowRecords() {
        return borrowRecords.size();
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] LendingService - %s", LocalDateTime.now().format(formatter), message));
    }
}
