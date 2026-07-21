package model;

import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String bookId;
    private String title;
    private String author;
    private String category;
    private String publisher;
    private double price;
    private String isbn;
    private int availableCopies;
    private int totalCopies;

    public Book(String bookId, String title, String author, String category,
                String publisher, double price, String isbn, int totalCopies) {
        this.bookId          = bookId;
        this.title           = title;
        this.author          = author;
        this.category        = category;
        this.publisher       = publisher;
        this.price           = price;
        this.isbn            = isbn;
        this.totalCopies     = totalCopies;
        this.availableCopies = totalCopies;
    }

    // ── Getters & Setters ──────────────────────────────────────────────────────
    public String getBookId()           { return bookId; }
    public String getTitle()            { return title; }
    public String getAuthor()           { return author; }
    public String getCategory()         { return category; }
    public String getPublisher()        { return publisher; }
    public double getPrice()            { return price; }
    public String getIsbn()             { return isbn; }
    public int    getAvailableCopies()  { return availableCopies; }
    public int    getTotalCopies()      { return totalCopies; }

    public void setTitle(String title)           { this.title = title; }
    public void setAuthor(String author)         { this.author = author; }
    public void setCategory(String category)     { this.category = category; }
    public void setPublisher(String publisher)   { this.publisher = publisher; }
    public void setPrice(double price)           { this.price = price; }

    // ── Business Methods ───────────────────────────────────────────────────────
    public boolean isAvailable() { return availableCopies > 0; }

    public void issueBook() {
        if (availableCopies > 0) availableCopies--;
    }

    public void returnBook() {
        if (availableCopies < totalCopies) availableCopies++;
    }

    public void displayBook() {
        System.out.printf("  %-6s %-30s %-20s %-15s %3d/%-3d  Rs.%.0f%n",
                bookId, title, author, category, availableCopies, totalCopies, price);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s by %s (%s) - Available: %d/%d - Rs.%.0f",
                bookId, title, author, category, availableCopies, totalCopies, price);
    }
}
