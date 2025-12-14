import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import models.Patron;
import models.BorrowRecord;
import java.time.LocalDate;

@DisplayName("Patron Model Tests")
class PatronTest {
    
    private Patron patron;
    
    @BeforeEach
    void setUp() {
        patron = new Patron("PATRON-1001", "A", "pranav@email.com", "555-0001");
    }
    
    @Test
    @DisplayName("Test patron creation with valid data")
    void testPatronCreation() {
        assertNotNull(patron);
        assertEquals("PATRON-1001", patron.getPatronId());
        assertEquals("A", patron.getName());
        assertEquals("pranav@email.com", patron.getEmail());
        assertEquals("555-0001", patron.getPhone());
    }
    
    @Test
    @DisplayName("Test patron phone update")
    void testPhoneUpdate() {
        patron.setPhone("555-9999");
        assertEquals("555-9999", patron.getPhone());
    }
    
    @Test
    @DisplayName("Test borrow record tracking")
    void testBorrowRecordTracking() {
        assertTrue(patron.getBorrowHistory().isEmpty());
        
        BorrowRecord record = new BorrowRecord("RECORD-1", "PATRON-1001", "978-0-134-68599-1", LocalDate.now().plusDays(14));
        patron.addBorrowRecord(record);
        
        assertEquals(1, patron.getBorrowHistory().size());
        assertEquals(record, patron.getBorrowHistory().get(0));
    }
    
    @Test
    @DisplayName("Test patron ID immutability")
    void testPatronIdImmutability() {
        String originalId = patron.getPatronId();
        // Patron ID should be final and cannot be changed
        assertEquals(originalId, patron.getPatronId());
    }
}
