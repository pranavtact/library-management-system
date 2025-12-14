import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import services.LendingService;
import services.BookService;
import services.PatronService;
import models.Book;
import models.Patron;
import models.BorrowRecord;
import patterns.observer.LibraryEventManager;
import patterns.factory.BookFactory;
import patterns.factory.PatronFactory;

@DisplayName("LendingService Tests")
class LendingServiceTest {
    
    private LendingService lendingService;
    private BookService bookService;
    private PatronService patronService;
    private LibraryEventManager eventManager;
    
    @BeforeEach
    void setUp() {
        eventManager = new LibraryEventManager();
        bookService = new BookService(eventManager);
        patronService = new PatronService();
        lendingService = new LendingService(bookService, patronService, eventManager);
        
        // Add test data
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        Patron patron = PatronFactory.createPatron("Alice Johnson", "alice@email.com", "555-0001");
        patronService.addPatron(patron);
    }
    
    @Test
    @DisplayName("Test successful book checkout")
    void testCheckoutBook() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        
        BorrowRecord record = lendingService.checkoutBook(patronId, "978-0-134-68599-1");
        
        assertNotNull(record);
        assertEquals(patronId, record.getPatronId());
        assertEquals("978-0-134-68599-1", record.getIsbn());
        assertFalse(record.isReturned());
    }
    
    @Test
    @DisplayName("Test checkout with invalid patron")
    void testCheckoutWithInvalidPatron() {
        BorrowRecord record = lendingService.checkoutBook("INVALID-ID", "978-0-134-68599-1");
        assertNull(record);
    }
    
    @Test
    @DisplayName("Test checkout with unavailable book")
    void testCheckoutUnavailableBook() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        BorrowRecord record = lendingService.checkoutBook(patronId, "INVALID-ISBN");
        assertNull(record);
    }
    
    @Test
    @DisplayName("Test book return")
    void testReturnBook() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        
        BorrowRecord checkoutRecord = lendingService.checkoutBook(patronId, "978-0-134-68599-1");
        assertNotNull(checkoutRecord);
        
        BorrowRecord returnRecord = lendingService.returnBook(checkoutRecord.getRecordId());
        
        assertNotNull(returnRecord);
        assertTrue(returnRecord.isReturned());
        assertNotNull(returnRecord.getReturnDate());
    }
    
    @Test
    @DisplayName("Test patron borrow history")
    void testPatronBorrowHistory() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        
        lendingService.checkoutBook(patronId, "978-0-134-68599-1");
        
        var history = lendingService.getPatronBorrowHistory(patronId);
        assertEquals(1, history.size());
    }
    
    @Test
    @DisplayName("Test active borrows")
    void testActiveBorrows() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        
        BorrowRecord record = lendingService.checkoutBook(patronId, "978-0-134-68599-1");
        
        var activeBorrows = lendingService.getActiveBorrows(patronId);
        assertEquals(1, activeBorrows.size());
        
        lendingService.returnBook(record.getRecordId());
        
        activeBorrows = lendingService.getActiveBorrows(patronId);
        assertEquals(0, activeBorrows.size());
    }
    
    @Test
    @DisplayName("Test borrowing limit enforcement")
    void testBorrowingLimit() {
        String patronId = patronService.getAllPatrons().get(0).getPatronId();
        
        // Add more books
        for (int i = 1; i <= 5; i++) {
            Book book = BookFactory.createBook("ISBN-" + i, "Book " + i, "Author", 2020, 1);
            bookService.addBook(book);
        }
        
        // Checkout 5 books (the limit)
        for (int i = 1; i <= 5; i++) {
            BorrowRecord record = lendingService.checkoutBook(patronId, "ISBN-" + i);
            assertNotNull(record, "Should allow checkout " + i);
        }
        
        // Try to checkout 6th book (should fail)
        Book extraBook = BookFactory.createBook("ISBN-6", "Book 6", "Author", 2020, 1);
        bookService.addBook(extraBook);
        BorrowRecord failedRecord = lendingService.checkoutBook(patronId, "ISBN-6");
        assertNull(failedRecord, "Should not allow checkout beyond limit");
    }
}
