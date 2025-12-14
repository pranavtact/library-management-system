package services;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import models.Patron;

/**
 * PatronService handles all patron-related operations.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class PatronService {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final Map<String, Patron> patrons; // patronId -> Patron

    public PatronService() {
        this.patrons = new HashMap<>();
    }

    /**
     * Adds a new patron to the system.
     */
    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getPatronId())) {
            log("Patron already exists - ID: " + patron.getPatronId());
            return;
        }
        patrons.put(patron.getPatronId(), patron);
        log("Patron added - ID: " + patron.getPatronId() + ", Name: " + patron.getName());
    }

    /**
     * Removes a patron from the system.
     */
    public boolean removePatron(String patronId) {
        Patron patron = patrons.remove(patronId);
        if (patron != null) {
            log("Patron removed - ID: " + patronId + ", Name: " + patron.getName());
            return true;
        }
        log("Patron not found for removal - ID: " + patronId);
        return false;
    }

    /**
     * Updates patron information.
     */
    public boolean updatePatron(String patronId, Patron updatedPatron) {
        if (!patrons.containsKey(patronId)) {
            log("Patron not found for update - ID: " + patronId);
            return false;
        }
        patrons.put(patronId, updatedPatron);
        log("Patron updated - ID: " + patronId);
        return true;
    }

    /**
     * Gets a patron by ID.
     */
    public Patron getPatron(String patronId) {
        return patrons.get(patronId);
    }

    /**
     * Gets all patrons in the system.
     */
    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patrons.values());
    }

    /**
     * Checks if a patron exists.
     */
    public boolean patronExists(String patronId) {
        return patrons.containsKey(patronId);
    }

    /**
     * Gets total number of patrons.
     */
    public int getTotalPatronCount() {
        return patrons.size();
    }

    private void log(String message) {
        System.out.println(String.format("%s [INFO ] PatronService - %s", LocalDateTime.now().format(formatter), message));
    }
}
