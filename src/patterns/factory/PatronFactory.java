package patterns.factory;

import models.Patron;

/**
 * PatronFactory implements the Factory design pattern for creating Patron objects.
 * Ensures consistent patron creation and validation.
 */
public class PatronFactory {
    private static int patronCounter = 1000;

    /**
     * Creates a new Patron with an auto-generated ID.
     */
    public static Patron createPatron(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }
        String patronId = "PATRON-" + (++patronCounter);
        return new Patron(patronId, name, email, phone);
    }

    /**
     * Creates a patron with a specific ID (for testing).
     */
    public static Patron createPatronWithId(String patronId, String name, String email, String phone) {
        if (patronId == null || patronId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron ID cannot be empty");
        }
        return new Patron(patronId, name, email, phone);
    }
}
