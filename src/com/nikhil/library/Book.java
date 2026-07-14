package com.nikhil.library;

/**
 * Represents a book in the library catalog.
 */
public class Book {

    private final String isbn;
    private String title;
    private String author;
    private String genre;
    private int totalCopies;
    private int availableCopies;

    public Book(String isbn, String title, String author, String genre, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String getIsbn()            { return isbn; }
    public String getTitle()           { return title; }
    public String getAuthor()          { return author; }
    public String getGenre()           { return genre; }
    public int getTotalCopies()        { return totalCopies; }
    public int getAvailableCopies()    { return availableCopies; }
    public boolean isAvailable()       { return availableCopies > 0; }

    // ── Setters ──────────────────────────────────────────────────────────────

    public void setTitle(String title)   { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre)   { this.genre = genre; }

    /** Decrements available copies when a book is borrowed. */
    public boolean borrow() {
        if (availableCopies > 0) {
            availableCopies--;
            return true;
        }
        return false;
    }

    /** Increments available copies when a book is returned. */
    public boolean returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            return true;
        }
        return false;
    }

    public void addCopies(int count) {
        totalCopies += count;
        availableCopies += count;
    }

    @Override
    public String toString() {
        return String.format("  ISBN: %-14s | Title: %-35s | Author: %-25s | Genre: %-15s | Copies: %d/%d",
                isbn, title, author, genre, availableCopies, totalCopies);
    }
}
