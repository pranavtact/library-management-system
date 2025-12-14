import library.LibraryManagementSystem;
import models.Book;
import models.Patron;
import models.BorrowRecord;
import patterns.factory.BookFactory;
import patterns.factory.PatronFactory;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * App - Demonstration of the Library Management System
 * Shows practical usage of all system features and design patterns.
 */
public class App {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) throws Exception {
        log("=== LIBRARY MANAGEMENT SYSTEM STARTED ===");

        // Initialize the library system
        LibraryManagementSystem library = new LibraryManagementSystem();

        // Demo section 1: Add Books
        log("\n--- Adding Books to Library ---");
        addSampleBooks(library);

        // Demo section 2: Add Patrons
        log("\n--- Adding Patrons to Library ---");
        addSamplePatrons(library);

        // Demo section 3: Search Books
        log("\n--- Searching for Books ---");
        searchBooksDemo(library);

        // Demo section 4: Checkout Books
        log("\n--- Checking Out Books ---");
        checkoutBooksDemo(library);

        // Demo section 5: Display Borrow History
        log("\n--- Patron Borrow History ---");
        displayBorrowHistory(library);

        // Demo section 6: Return Books
        log("\n--- Returning Books ---");
        returnBooksDemo(library);

        // Demo section 7: Inventory Summary
        log("\n--- Library Inventory Summary ---");
        displayInventorySummary(library);

        log("\n=== LIBRARY MANAGEMENT SYSTEM ENDED ===");
    }

    private static void addSampleBooks(LibraryManagementSystem library) {
        try {
            Book book1 = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
            Book book2 = BookFactory.createBook("978-0-596-00712-6", "Head First Design Patterns", "Freeman & Freeman", 2004, 2);
            Book book3 = BookFactory.createBook("978-0-321-35667-0", "Refactoring", "Martin Fowler", 1999, 4);
            Book book4 = BookFactory.createBook("978-0-201-63361-0", "Design Patterns", "Gang of Four", 1994, 2);
            Book book5 = BookFactory.createBook("978-0-13-468599-1", "Effective Java", "Joshua Bloch", 2018, 5);

            library.addBook(book1);
            library.addBook(book2);
            library.addBook(book3);
            library.addBook(book4);
            library.addBook(book5);

            System.out.println("✓ Added 5 books to library");
        } catch (Exception e) {
            log("Error adding books: " + e.getMessage());
        }
    }

    private static void addSamplePatrons(LibraryManagementSystem library) {
        try {
            Patron patron1 = PatronFactory.createPatron("Pranav", "pranav@email.com", "555-0001");
            Patron patron2 = PatronFactory.createPatron("Suresh", "suresh@email.com", "555-0002");
            Patron patron3 = PatronFactory.createPatron("Ramesh", "ramesh@email.com", "555-0003");

            library.addPatron(patron1);
            library.addPatron(patron2);
            library.addPatron(patron3);

            System.out.println("✓ Added 3 patrons to library");
        } catch (Exception e) {
            log("Error adding patrons: " + e.getMessage());
        }
    }

    private static void searchBooksDemo(LibraryManagementSystem library) {
        // Search by title
        var cleanCodeResults = library.searchBooksByTitle("Clean");
        System.out.println("Search results for 'Clean': " + cleanCodeResults.size() + " book(s) found");
        cleanCodeResults.forEach(book -> System.out.println("  - " + book.getTitle()));

        // Search by author
        var fowlerBooks = library.searchBooksByAuthor("Pranav");
        System.out.println("\nSearch results for author 'Martin': " + fowlerBooks.size() + " book(s) found");
        fowlerBooks.forEach(book -> System.out.println("  - " + book.getTitle()));

        // Search by ISBN
        Book book = library.searchBookByIsbn("978-0-134-68599-1");
        if (book != null) {
            System.out.println("\nBook found by ISBN: " + book.getTitle());
        }
    }

    private static void checkoutBooksDemo(LibraryManagementSystem library) {
        var patrons = library.getAllPatrons();
        if (patrons.size() > 0) {
            String patronId = patrons.get(0).getPatronId();
            String patronName = patrons.get(0).getName();

            // Get all books
            var books = library.getAllBooks();
            if (books.size() > 0) {
                BorrowRecord record1 = library.checkoutBook(patronId, books.get(0).getIsbn());
                if (record1 != null) {
                    System.out.println("✓ " + patronName + " checked out: " + books.get(0).getTitle());
                    System.out.println("  Record ID: " + record1.getRecordId());
                    System.out.println("  Due Date: " + record1.getDueDate());
                }
            }

            if (books.size() > 1) {
                BorrowRecord record2 = library.checkoutBook(patronId, books.get(1).getIsbn());
                if (record2 != null) {
                    System.out.println("✓ " + patronName + " checked out: " + books.get(1).getTitle());
                }
            }
        }
    }

    private static void displayBorrowHistory(LibraryManagementSystem library) {
        var patrons = library.getAllPatrons();
        for (Patron patron : patrons) {
            var history = library.getPatronBorrowHistory(patron.getPatronId());
            if (!history.isEmpty()) {
                System.out.println("\n" + patron.getName() + " - Borrow History:");
                for (BorrowRecord record : history) {
                    Book book = library.searchBookByIsbn(record.getIsbn());
                    String title = (book != null) ? book.getTitle() : "Unknown";
                    System.out.println("  - " + title + " (Borrowed: " + record.getBorrowDate() + 
                                     ", Due: " + record.getDueDate() + ")");
                }
            }
        }
    }

    private static void returnBooksDemo(LibraryManagementSystem library) {
        var patrons = library.getAllPatrons();
        if (patrons.size() > 0) {
            var activeBorrows = library.getActiveBorrows(patrons.get(0).getPatronId());
            if (activeBorrows.size() > 0) {
                BorrowRecord record = activeBorrows.get(0);
                BorrowRecord returnedRecord = library.returnBook(record.getRecordId());
                if (returnedRecord != null) {
                    Book book = library.searchBookByIsbn(returnedRecord.getIsbn());
                    String title = (book != null) ? book.getTitle() : "Unknown";
                    System.out.println("✓ Book returned: " + title);
                    System.out.println("  Return Date: " + returnedRecord.getReturnDate());
                }
            }
        }
    }

    private static void displayInventorySummary(LibraryManagementSystem library) {
        System.out.println("\n=== INVENTORY SUMMARY ===");
        System.out.println("Total Books: " + library.getTotalBookCount());
        System.out.println("Unique Book Titles: " + library.getAllBooks().size());
        System.out.println("Total Patrons: " + library.getTotalPatronCount());
        System.out.println("Total Borrow Records: " + library.getLendingService().getTotalBorrowRecords());
        System.out.println("  Max Borrowing Limit per Patron: " + library.getLendingService().getBorrowingLimit());
        System.out.println("  Borrowing Period: " + library.getLendingService().getBorrowingPeriodDays() + " days");
        
        System.out.println("\n--- All Books in Library ---");
        for (Book book : library.getAllBooks()) {
            System.out.println("  " + book.getTitle() + " by " + book.getAuthor() + 
                             " - Available: " + book.getQuantity());
        }
    }

    private static void log(String message) {
        System.out.println(String.format("%s [INFO ] App - %s", LocalDateTime.now().format(formatter), message));
    }
}
