package models;

import java.time.LocalDate;
import java.util.*;

/**
 * Patron class represents a library member.
 * Demonstrates encapsulation and object composition.
 */
public class Patron {
    private final String patronId;
    private final String name;
    private final String email;
    private final LocalDate membershipDate;
    private String phone;
    private List<BorrowRecord> borrowHistory;

    public Patron(String patronId, String name, String email, String phone) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipDate = LocalDate.now();
        this.borrowHistory = new ArrayList<>();
    }

    // Getters (Encapsulation)
    public String getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getMembershipDate() {
        return membershipDate;
    }

    public List<BorrowRecord> getBorrowHistory() {
        return new ArrayList<>(borrowHistory);
    }

    // Setters
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void addBorrowRecord(BorrowRecord record) {
        borrowHistory.add(record);
    }

    public int getActiveBorrowCount() {
        return (int) borrowHistory.stream()
                .filter(record -> !record.isReturned())
                .count();
    }

    @Override
    public String toString() {
        return "Patron{" +
                "patronId='" + patronId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", membershipDate=" + membershipDate +
                ", activeBorrows=" + getActiveBorrowCount() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return patronId.equals(patron.patronId);
    }

    @Override
    public int hashCode() {
        return patronId.hashCode();
    }
}
