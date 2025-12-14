package models;

import java.time.LocalDate;

/**
 * BorrowRecord class tracks book borrowing transactions.
 * Demonstrates immutability for historical records.
 */
public class BorrowRecord {
    private final String recordId;
    private final String patronId;
    private final String isbn;
    private final LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean isReturned;

    public BorrowRecord(String recordId, String patronId, String isbn, LocalDate dueDate) {
        this.recordId = recordId;
        this.patronId = patronId;
        this.isbn = isbn;
        this.borrowDate = LocalDate.now();
        this.dueDate = dueDate;
        this.isReturned = false;
    }

    // Getters
    public String getRecordId() {
        return recordId;
    }

    public String getPatronId() {
        return patronId;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return isReturned;
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        this.isReturned = true;
    }

    public boolean isOverdue() {
        return !isReturned && LocalDate.now().isAfter(dueDate);
    }

    @Override
    public String toString() {
        return "BorrowRecord{" +
                "recordId='" + recordId + '\'' +
                ", patronId='" + patronId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", isReturned=" + isReturned +
                '}';
    }
}
