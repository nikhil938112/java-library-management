package com.nikhil.library;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Core library system — manages books, members, and borrowing operations.
 */
public class Library {

    private final String libraryName;
    private final Map<String, Book>         bookCatalog;   // isbn -> Book
    private final Map<Integer, Member>      members;       // memberId -> Member
    private final List<BorrowRecord>        borrowRecords;

    public Library(String libraryName) {
        this.libraryName   = libraryName;
        this.bookCatalog   = new HashMap<>();
        this.members       = new HashMap<>();
        this.borrowRecords = new ArrayList<>();
        seedData();
    }

    // ── Book Management ───────────────────────────────────────────────────────

    public void addBook(String isbn, String title, String author, String genre, int copies) {
        if (bookCatalog.containsKey(isbn)) {
            bookCatalog.get(isbn).addCopies(copies);
            System.out.println("  ✓ Added " + copies + " more copies to existing book.");
        } else {
            bookCatalog.put(isbn, new Book(isbn, title, author, genre, copies));
            System.out.println("  ✓ Book added to catalog.");
        }
    }

    public boolean removeBook(String isbn) {
        if (bookCatalog.remove(isbn) != null) {
            System.out.println("  ✓ Book removed from catalog.");
            return true;
        }
        System.out.println("  ✗ ISBN not found.");
        return false;
    }

    public void listAllBooks() {
        System.out.println("\n  ── Book Catalog (" + bookCatalog.size() + " titles) ──");
        if (bookCatalog.isEmpty()) { System.out.println("  (empty)"); return; }
        bookCatalog.values().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    public List<Book> searchBooks(String keyword) {
        String kw = keyword.toLowerCase();
        return bookCatalog.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(kw)
                          || b.getAuthor().toLowerCase().contains(kw)
                          || b.getGenre().toLowerCase().contains(kw)
                          || b.getIsbn().contains(kw))
                .collect(Collectors.toList());
    }

    // ── Member Management ─────────────────────────────────────────────────────

    public Member registerMember(String name, String email, String phone) {
        Member m = new Member(name, email, phone);
        members.put(m.getMemberId(), m);
        System.out.println("  ✓ Member registered with ID: " + m.getMemberId());
        return m;
    }

    public boolean removeMember(int memberId) {
        if (members.remove(memberId) != null) {
            System.out.println("  ✓ Member removed.");
            return true;
        }
        System.out.println("  ✗ Member not found.");
        return false;
    }

    public void listAllMembers() {
        System.out.println("\n  ── Members (" + members.size() + ") ──");
        if (members.isEmpty()) { System.out.println("  (empty)"); return; }
        members.values().stream()
                .sorted(Comparator.comparing(Member::getName))
                .forEach(System.out::println);
    }

    // ── Borrowing ─────────────────────────────────────────────────────────────

    public boolean borrowBook(int memberId, String isbn) {
        Member member = members.get(memberId);
        Book   book   = bookCatalog.get(isbn);

        if (member == null) { System.out.println("  ✗ Member not found."); return false; }
        if (book   == null) { System.out.println("  ✗ Book not found.");   return false; }
        if (!member.canBorrowMore()) { System.out.println("  ✗ Borrow limit reached."); return false; }
        if (!book.isAvailable())     { System.out.println("  ✗ No copies available."); return false; }

        book.borrow();
        member.incrementBorrowCount();
        borrowRecords.add(new BorrowRecord(memberId, isbn));
        System.out.printf("  ✓ \"%s\" borrowed by %s.%n", book.getTitle(), member.getName());
        return true;
    }

    public boolean returnBook(int memberId, String isbn) {
        Optional<BorrowRecord> record = borrowRecords.stream()
                .filter(r -> r.getMemberId() == memberId
                          && r.getIsbn().equals(isbn)
                          && !r.isReturned())
                .findFirst();

        if (record.isEmpty()) { System.out.println("  ✗ No active borrow record found."); return false; }

        Member member = members.get(memberId);
        Book   book   = bookCatalog.get(isbn);
        record.get().markReturned();
        if (book   != null) book.returnBook();
        if (member != null) member.decrementBorrowCount();
        System.out.printf("  ✓ \"%s\" returned successfully.%n", book != null ? book.getTitle() : isbn);
        return true;
    }

    public void listBorrowRecords() {
        System.out.println("\n  ── Borrow Records ──");
        if (borrowRecords.isEmpty()) { System.out.println("  (none)"); return; }
        borrowRecords.forEach(System.out::println);
    }

    // ── Stats ─────────────────────────────────────────────────────────────────

    public void printStats() {
        long totalBooks    = bookCatalog.values().stream().mapToLong(Book::getTotalCopies).sum();
        long available     = bookCatalog.values().stream().mapToLong(Book::getAvailableCopies).sum();
        long activeBorrows = borrowRecords.stream().filter(r -> !r.isReturned()).count();
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║  " + libraryName + " — Stats");
        System.out.printf ("  ║  Titles   : %-25d║%n", bookCatalog.size());
        System.out.printf ("  ║  Copies   : %-25d║%n", totalBooks);
        System.out.printf ("  ║  Available: %-25d║%n", available);
        System.out.printf ("  ║  Members  : %-25d║%n", members.size());
        System.out.printf ("  ║  Borrowed : %-25d║%n", activeBorrows);
        System.out.println("  ╚══════════════════════════════════════╝");
    }

    // ── Seed Data ─────────────────────────────────────────────────────────────

    private void seedData() {
        addBook("978-0134685991", "Effective Java",              "Joshua Bloch",       "Technology", 3);
        addBook("978-0596517748", "JavaScript: The Good Parts", "Douglas Crockford",  "Technology", 2);
        addBook("978-0201633610", "Design Patterns",            "Gang of Four",       "Technology", 2);
        addBook("978-0132350884", "Clean Code",                 "Robert C. Martin",   "Technology", 4);
        addBook("978-0061965784", "The Alchemist",              "Paulo Coelho",       "Fiction",    5);
    }
}
