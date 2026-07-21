package model;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private static final long serialVersionUID = 1L;

    private String department;
    private int    year;
    private List<String> borrowedBookIds;
    private static final int MAX_BORROW_LIMIT = 3;

    public Student(String userId, String name, String email, String phone,
                   String password, String department, int year) {
        super(userId, name, email, phone, password);
        this.department      = department;
        this.year            = year;
        this.borrowedBookIds = new ArrayList<>();
    }

    // ── Getters ────────────────────────────────────────────────────────────────
    public String       getDepartment()     { return department; }
    public int          getYear()           { return year; }
    public List<String> getBorrowedBookIds(){ return borrowedBookIds; }
    public int          getMaxBorrowLimit() { return MAX_BORROW_LIMIT; }

    public boolean canBorrow() { return borrowedBookIds.size() < MAX_BORROW_LIMIT; }

    public void borrowBook(String bookId)  { borrowedBookIds.add(bookId); }
    public void returnBook(String bookId)  { borrowedBookIds.remove(bookId); }

    @Override
    public String getRole() { return "Student"; }

    @Override
    public void showMenu() {
        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│         STUDENT MENU            │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Search Book                 │");
        System.out.println("│  2. Borrow Book                 │");
        System.out.println("│  3. Return Book                 │");
        System.out.println("│  4. Renew Book                  │");
        System.out.println("│  5. My Borrowed Books           │");
        System.out.println("│  6. Fine Details                │");
        System.out.println("│  7. Logout                      │");
        System.out.println("└─────────────────────────────────┘");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s Year %d | Borrowed: %d/%d",
                userId, name, department, year, borrowedBookIds.size(), MAX_BORROW_LIMIT);
    }
}
