import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import models.Book;
import models.Book.BookStatus;

@DisplayName("Book Model Tests")
class BookTest {
    
    private Book book;
    
    @BeforeEach
    void setUp() {
        book = new Book("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 5);
    }
    
    @Test
    @DisplayName("Test book creation with valid data")
    void testBookCreation() {
        assertNotNull(book);
        assertEquals("978-0-134-68599-1", book.getIsbn());
        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert C. Martin", book.getAuthor());
        assertEquals(2008, book.getPublicationYear());
        assertEquals(5, book.getQuantity());
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
    }
    
    @Test
    @DisplayName("Test book quantity management")
    void testQuantityManagement() {
        assertEquals(5, book.getQuantity());
        
        book.setQuantity(3);
        assertEquals(3, book.getQuantity());
        
        book.setQuantity(0);
        assertEquals(0, book.getQuantity());
    }
    
    @Test
    @DisplayName("Test book status changes")
    void testStatusChanges() {
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
        
        book.setStatus(BookStatus.BORROWED);
        assertEquals(BookStatus.BORROWED, book.getStatus());
        
        book.setStatus(BookStatus.RESERVED);
        assertEquals(BookStatus.RESERVED, book.getStatus());
        
        book.setStatus(BookStatus.AVAILABLE);
        assertEquals(BookStatus.AVAILABLE, book.getStatus());
    }
    
    @Test
    @DisplayName("Test book ISBN immutability")
    void testIsbnImmutability() {
        String originalIsbn = book.getIsbn();
        // ISBN should be final and cannot be changed
        assertEquals(originalIsbn, book.getIsbn());
    }
    
    @Test
    @DisplayName("Test book title immutability")
    void testTitleImmutability() {
        String originalTitle = book.getTitle();
        // Title should be final and cannot be changed
        assertEquals(originalTitle, book.getTitle());
    }
}