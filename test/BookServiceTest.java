import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import services.BookService;
import models.Book;
import patterns.observer.LibraryEventManager;
import patterns.factory.BookFactory;
import java.util.List;

@DisplayName("BookService Tests")
class BookServiceTest {
    
    private BookService bookService;
    private LibraryEventManager eventManager;
    
    @BeforeEach
    void setUp() {
        eventManager = new LibraryEventManager();
        bookService = new BookService(eventManager);
    }
    
    @Test
    @DisplayName("Test adding a book")
    void testAddBook() {
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        Book retrieved = bookService.searchByIsbn("978-0-134-68599-1");
        assertNotNull(retrieved);
        assertEquals("Clean Code", retrieved.getTitle());
    }
    
    @Test
    @DisplayName("Test adding multiple quantities of same book")
    void testAddBookMultipleQuantities() {
        Book book1 = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book1);
        
        Book book2 = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 2);
        bookService.addBook(book2);
        
        Book retrieved = bookService.searchByIsbn("978-0-134-68599-1");
        assertEquals(5, retrieved.getQuantity()); // 3 + 2 = 5
    }
    
    @Test
    @DisplayName("Test removing a book")
    void testRemoveBook() {
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        boolean removed = bookService.removeBook("978-0-134-68599-1");
        assertTrue(removed);
        
        Book retrieved = bookService.searchByIsbn("978-0-134-68599-1");
        assertNull(retrieved);
    }
    
    @Test
    @DisplayName("Test searching books by title")
    void testSearchByTitle() {
        Book book1 = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        Book book2 = BookFactory.createBook("978-0-596-00712-6", "Clean Architecture", "Robert C. Martin", 2017, 2);
        bookService.addBook(book1);
        bookService.addBook(book2);
        
        List<Book> results = bookService.searchByTitle("Clean");
        assertEquals(2, results.size());
    }
    
    @Test
    @DisplayName("Test searching books by author")
    void testSearchByAuthor() {
        Book book1 = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        Book book2 = BookFactory.createBook("978-0-321-35667-0", "Refactoring", "Martin Fowler", 1999, 4);
        bookService.addBook(book1);
        bookService.addBook(book2);
        
        List<Book> results = bookService.searchByAuthor("Martin");
        assertEquals(2, results.size());
    }
    
    @Test
    @DisplayName("Test book availability check")
    void testIsBookAvailable() {
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        assertTrue(bookService.isBookAvailable("978-0-134-68599-1"));
        assertFalse(bookService.isBookAvailable("invalid-isbn"));
    }
    
    @Test
    @DisplayName("Test decrement quantity")
    void testDecrementQuantity() {
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        boolean decremented = bookService.decrementQuantity("978-0-134-68599-1");
        assertTrue(decremented);
        
        Book retrieved = bookService.searchByIsbn("978-0-134-68599-1");
        assertEquals(2, retrieved.getQuantity());
    }
    
    @Test
    @DisplayName("Test increment quantity")
    void testIncrementQuantity() {
        Book book = BookFactory.createBook("978-0-134-68599-1", "Clean Code", "Robert C. Martin", 2008, 3);
        bookService.addBook(book);
        
        boolean incremented = bookService.incrementQuantity("978-0-134-68599-1");
        assertTrue(incremented);
        
        Book retrieved = bookService.searchByIsbn("978-0-134-68599-1");
        assertEquals(4, retrieved.getQuantity());
    }
}
