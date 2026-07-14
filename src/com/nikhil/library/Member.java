package com.nikhil.library;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a library member who can borrow books.
 */
public class Member {

    private static int idCounter = 1001;

    private final int memberId;
    private String name;
    private String email;
    private String phone;
    private final LocalDate registeredDate;
    private int booksBorrowedCount;
    private static final int MAX_BORROW_LIMIT = 5;

    public Member(String name, String email, String phone) {
        this.memberId = idCounter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.registeredDate = LocalDate.now();
        this.booksBorrowedCount = 0;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public int getMemberId()            { return memberId; }
    public String getName()             { return name; }
    public String getEmail()            { return email; }
    public String getPhone()            { return phone; }
    public LocalDate getRegisteredDate(){ return registeredDate; }
    public int getBooksBorrowedCount()  { return booksBorrowedCount; }
    public boolean canBorrowMore()      { return booksBorrowedCount < MAX_BORROW_LIMIT; }

    // ── Setters ──────────────────────────────────────────────────────────────

    public void setName(String name)   { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    public void incrementBorrowCount() { booksBorrowedCount++; }
    public void decrementBorrowCount() { if (booksBorrowedCount > 0) booksBorrowedCount--; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        return String.format("  ID: %-6d | Name: %-25s | Email: %-30s | Phone: %-12s | Books: %d/%d | Since: %s",
                memberId, name, email, phone, booksBorrowedCount, MAX_BORROW_LIMIT,
                registeredDate.format(fmt));
    }
}
