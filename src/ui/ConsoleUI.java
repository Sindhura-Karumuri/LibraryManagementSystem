package ui;

import exception.*;
import model.*;
import service.*;
import util.ValidationUtil;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;

public class ConsoleUI {
    private final AuthenticationService authService;
    private final BookService           bookService;
    private final UserService           userService;
    private final BorrowService         borrowService;
    private final FineService           fineService;
    private final Scanner               scanner;

    public ConsoleUI(AuthenticationService authService, BookService bookService,
                     UserService userService, BorrowService borrowService, FineService fineService) {
        this.authService   = authService;
        this.bookService   = bookService;
        this.userService   = userService;
        this.borrowService = borrowService;
        this.fineService   = fineService;
        this.scanner       = new Scanner(System.in);
    }

    public void start() {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            switch (input()) {
                case "1" -> adminLogin();
                case "2" -> studentLogin();
                case "3" -> { print("  Goodbye! 👋"); running = false; }
                default  ->   print("  Invalid option.");
            }
        }
        scanner.close();
    }

    // ── Main Menu ──────────────────────────────────────────────────────────────
    private void printMainMenu() {
        print("\n┌─────────────────────────────────┐");
        print("│       LIBRARY MANAGEMENT        │");
        print("├─────────────────────────────────┤");
        print("│  1. Admin Login                 │");
        print("│  2. Student Login               │");
        print("│  3. Exit                        │");
        print("└─────────────────────────────────┘");
        prompt("  Choice: ");
    }

    // ── Admin Login & Menu ─────────────────────────────────────────────────────
    private void adminLogin() {
        prompt("  Admin ID: ");    String id  = input();
        prompt("  Password: ");    String pwd = input();
        Optional<User> user = authService.login(id, pwd);
        if (user.isEmpty() || !(user.get() instanceof Librarian)) {
            print("  Invalid credentials."); return;
        }
        Librarian lib = (Librarian) user.get();
        boolean active = true;
        while (active) {
            lib.showMenu();
            prompt("  Choice: ");
            switch (input()) {
                case "1" -> addBook();
                case "2" -> updateBook();
                case "3" -> deleteBook();
                case "4" -> searchBook();
                case "5" -> viewAllBooks();
                case "6" -> userService.displayAllStudents();
                case "7" -> viewAllBorrowHistory();
                case "8" -> { authService.logout(); active = false; }
                default  ->   print("  Invalid option.");
            }
        }
    }

    // ── Student Login & Menu ───────────────────────────────────────────────────
    private void studentLogin() {
        prompt("  Student ID: ");  String id  = input();
        prompt("  Password: ");    String pwd = input();
        Optional<User> user = authService.login(id, pwd);
        if (user.isEmpty() || !(user.get() instanceof Student)) {
            print("  Invalid credentials."); return;
        }
        Student student = (Student) user.get();
        boolean active = true;
        while (active) {
            student.showMenu();
            prompt("  Choice: ");
            switch (input()) {
                case "1" -> searchBook();
                case "2" -> borrowBook(student);
                case "3" -> returnBook(student);
                case "4" -> renewBook(student);
                case "5" -> viewMyBooks(student);
                case "6" -> fineService.generateFineReceipt(student.getUserId());
                case "7" -> { authService.logout(); active = false; }
                default  ->   print("  Invalid option.");
            }
        }
    }

    // ── Admin Actions ──────────────────────────────────────────────────────────
    private void addBook() {
        print("\n  ── Add New Book ──────────────────────────────");
        prompt("  Book ID   : "); String id        = input();
        prompt("  Title     : "); String title     = input();
        prompt("  Author    : "); String author    = input();
        prompt("  Category  : "); String category  = input();
        prompt("  Publisher : "); String publisher = input();
        prompt("  Price     : "); double price     = parseDouble(input());
        prompt("  ISBN      : "); String isbn      = input();
        prompt("  Copies    : "); int copies       = parseInt(input());

        try {
            bookService.addBook(new Book(id, title, author, category, publisher, price, isbn, copies));
            print("  ✔ Book added successfully.");
        } catch (InvalidBookException | DuplicateISBNException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void updateBook() {
        prompt("\n  Enter Book ID to update: "); String id = input();
        try {
            Book book = bookService.getBookById(id);
            print("  Current: " + book);
            prompt("  New Title (Enter to keep): ");    String t = input();
            prompt("  New Author (Enter to keep): ");   String a = input();
            prompt("  New Category (Enter to keep): "); String c = input();
            prompt("  New Price (0 to keep): ");        String p = input();

            if (!t.isBlank()) book.setTitle(t);
            if (!a.isBlank()) book.setAuthor(a);
            if (!c.isBlank()) book.setCategory(c);
            double price = parseDouble(p);
            if (price > 0) book.setPrice(price);

            bookService.updateBook(book);
            print("  ✔ Book updated.");
        } catch (BookNotFoundException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void deleteBook() {
        prompt("\n  Enter Book ID to delete: "); String id = input();
        try {
            bookService.deleteBook(id);
            print("  ✔ Book deleted.");
        } catch (BookNotFoundException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void viewAllBooks() {
        print("\n  ── All Books ─────────────────────────────────");
        try {
            bookService.displayAllBooks();
        } catch (Exception e) {
            print("  " + e.getMessage());
        }
    }

    private void viewAllBorrowHistory() {
        print("\n  ── All Borrow Records ────────────────────────");
        List<BorrowRecord> records = borrowService.getAllBorrowRecords();
        if (records.isEmpty()) { print("  No records found."); return; }
        records.forEach(r -> print("  " + r));
    }

    // ── Student Actions ────────────────────────────────────────────────────────
    private void searchBook() {
        print("\n  Search by: 1.Title  2.Author  3.Category");
        prompt("  Choice: ");
        String choice = input();
        prompt("  Keyword: ");
        String keyword = input();
        try {
            List<Book> results = switch (choice) {
                case "1" -> bookService.searchByTitle(keyword);
                case "2" -> bookService.searchByAuthor(keyword);
                case "3" -> bookService.searchByCategory(keyword);
                default  -> bookService.searchByTitle(keyword);
            };
            if (results.isEmpty()) { print("  No books found."); return; }
            print("\n  ── Search Results ────────────────────────────");
            results.forEach(b -> print("  " + b));
        } catch (EmptyLibraryException e) {
            print("  " + e.getMessage());
        }
    }

    private void borrowBook(Student student) {
        viewAllBooks();
        prompt("\n  Enter Book ID to borrow: "); String bookId = input();
        try {
            borrowService.borrowBook(student.getUserId(), bookId);
        } catch (BookNotFoundException | BookAlreadyIssuedException |
                 UserNotFoundException | MaximumBorrowLimitException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void returnBook(Student student) {
        viewMyBooks(student);
        prompt("\n  Enter Book ID to return: "); String bookId = input();
        try {
            double fine = borrowService.returnBook(student.getUserId(), bookId);
            if (fine > 0) print("  ⚠ Fine due: Rs." + (int) fine);
        } catch (BookNotFoundException | UserNotFoundException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void renewBook(Student student) {
        viewMyBooks(student);
        prompt("\n  Enter Book ID to renew: "); String bookId = input();
        try {
            borrowService.renewBook(student.getUserId(), bookId);
        } catch (BookNotFoundException | UserNotFoundException e) {
            print("  Error: " + e.getMessage());
        }
    }

    private void viewMyBooks(Student student) {
        print("\n  ── Your Borrowed Books ───────────────────────");
        if (student.getBorrowedBookIds().isEmpty()) { print("  No books borrowed."); return; }
        student.getBorrowedBookIds().forEach(id -> {
            try {
                print("  " + bookService.getBookById(id).getTitle() + " [" + id + "]");
            } catch (BookNotFoundException e) {
                print("  [" + id + "] (details unavailable)");
            }
        });
    }

    // ── Helpers ────────────────────────────────────────────────────────────────
    private void printBanner() {
        print("╔══════════════════════════════════════╗");
        print("║    Library Management System  📚     ║");
        print("║    Core Java | OOP | Collections     ║");
        print("╚══════════════════════════════════════╝");
    }

    private void   print(String msg)   { System.out.println(msg); }
    private void   prompt(String msg)  { System.out.print(msg); }
    private String input()             { return scanner.nextLine().trim(); }
    private double parseDouble(String s) { try { return Double.parseDouble(s); } catch (NumberFormatException e) { return 0; } }
    private int    parseInt(String s)    { try { return Integer.parseInt(s);    } catch (NumberFormatException e) { return 0; } }
}
