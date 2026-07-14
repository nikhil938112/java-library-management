package com.nikhil.library;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point — Library Management System.
 */
public class Main {

    private static final Library library = new Library("City Central Library");
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1"  -> addBook();
                case "2"  -> library.listAllBooks();
                case "3"  -> searchBook();
                case "4"  -> removeBook();
                case "5"  -> registerMember();
                case "6"  -> library.listAllMembers();
                case "7"  -> removeMember();
                case "8"  -> borrowBook();
                case "9"  -> returnBook();
                case "10" -> library.listBorrowRecords();
                case "11" -> library.printStats();
                case "0"  -> { running = false; System.out.println("\n  📚 Thank you for visiting! Goodbye!\n"); }
                default   -> System.out.println("  ✗ Invalid option.");
            }
        }
        scanner.close();
    }

    private static void printBanner() {
        System.out.println("""
                
                ╔══════════════════════════════════════════════════╗
                ║        LIBRARY MANAGEMENT SYSTEM  v1.0          ║
                ║         City Central Library  📚                 ║
                ╚══════════════════════════════════════════════════╝
                """);
    }

    private static void printMenu() {
        System.out.println("""
                
                ┌─────────────────────────────────────────────────┐
                │  BOOKS                    MEMBERS               │
                │  1. Add Book              5. Register Member    │
                │  2. List All Books        6. List Members       │
                │  3. Search Books          7. Remove Member      │
                │  4. Remove Book                                 │
                │                           BORROWING             │
                │  11. Stats                8. Borrow Book        │
                │   0. Exit                 9. Return Book        │
                │                          10. Borrow Records     │
                └─────────────────────────────────────────────────┘
                  Enter choice: """);
    }

    private static void addBook() {
        System.out.print("  ISBN        : "); String isbn   = scanner.nextLine().trim();
        System.out.print("  Title       : "); String title  = scanner.nextLine().trim();
        System.out.print("  Author      : "); String author = scanner.nextLine().trim();
        System.out.print("  Genre       : "); String genre  = scanner.nextLine().trim();
        System.out.print("  # of Copies : "); int copies = 1;
        try { copies = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception ignored) {}
        library.addBook(isbn, title, author, genre, copies);
    }

    private static void searchBook() {
        System.out.print("  Keyword (title/author/genre/isbn): ");
        List<Book> results = library.searchBooks(scanner.nextLine().trim());
        System.out.println("  Found " + results.size() + " result(s):");
        results.forEach(System.out::println);
    }

    private static void removeBook() {
        System.out.print("  ISBN to remove: ");
        library.removeBook(scanner.nextLine().trim());
    }

    private static void registerMember() {
        System.out.print("  Name  : "); String name  = scanner.nextLine().trim();
        System.out.print("  Email : "); String email = scanner.nextLine().trim();
        System.out.print("  Phone : "); String phone = scanner.nextLine().trim();
        library.registerMember(name, email, phone);
    }

    private static void removeMember() {
        System.out.print("  Member ID: ");
        try { library.removeMember(Integer.parseInt(scanner.nextLine().trim())); }
        catch (NumberFormatException e) { System.out.println("  ✗ Invalid ID."); }
    }

    private static void borrowBook() {
        System.out.print("  Member ID : "); int memberId = 0;
        try { memberId = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception ignored) {}
        System.out.print("  ISBN      : "); String isbn = scanner.nextLine().trim();
        library.borrowBook(memberId, isbn);
    }

    private static void returnBook() {
        System.out.print("  Member ID : "); int memberId = 0;
        try { memberId = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception ignored) {}
        System.out.print("  ISBN      : "); String isbn = scanner.nextLine().trim();
        library.returnBook(memberId, isbn);
    }
}
