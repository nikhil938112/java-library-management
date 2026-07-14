package com.nikhil.library;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Records a borrowing transaction between a Member and a Book.
 */
public class BorrowRecord {

    private static int idCounter = 5001;

    private final int recordId;
    private final int memberId;
    private final String isbn;
    private final LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean returned;

    public BorrowRecord(int memberId, String isbn) {
        this.recordId   = idCounter++;
        this.memberId   = memberId;
        this.isbn       = isbn;
        this.borrowDate = LocalDate.now();
        this.returned   = false;
    }

    public int    getRecordId()   { return recordId; }
    public int    getMemberId()   { return memberId; }
    public String getIsbn()       { return isbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned()   { return returned; }

    public void markReturned() {
        this.returned   = true;
        this.returnDate = LocalDate.now();
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        String returnStr = returned ? returnDate.format(fmt) : "Not returned";
        return String.format("  RID: %-5d | Member: %-6d | ISBN: %-14s | Borrowed: %-12s | Returned: %s",
                recordId, memberId, isbn, borrowDate.format(fmt), returnStr);
    }
}
