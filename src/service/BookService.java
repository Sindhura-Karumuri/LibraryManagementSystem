package service;

import exception.*;
import model.Book;
import repository.BookRepository;
import util.ValidationUtil;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class BookService {
    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    public void addBook(Book book) throws InvalidBookException, DuplicateISBNException {
        if (ValidationUtil.isNullOrBlank(book.getTitle()))
            throw new InvalidBookException("Book title cannot be empty.");
        if (ValidationUtil.isNullOrBlank(book.getAuthor()))
            throw new InvalidBookException("Author cannot be empty.");
        if (!ValidationUtil.isPositive(book.getPrice()))
            throw new InvalidBookException("Price must be positive.");
        if (bookRepo.isbnExists(book.getIsbn()))
            throw new DuplicateISBNException(book.getIsbn());
        bookRepo.save(book);
    }

    public void updateBook(Book book) throws BookNotFoundException {
        bookRepo.findById(book.getBookId())
                .orElseThrow(() -> new BookNotFoundException(book.getBookId()));
        bookRepo.update(book);
    }

    public void deleteBook(String bookId) throws BookNotFoundException {
        if (!bookRepo.delete(bookId))
            throw new BookNotFoundException(bookId);
    }

    public Book getBookById(String bookId) throws BookNotFoundException {
        return bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    public List<Book> searchByTitle(String keyword) throws EmptyLibraryException {
        List<Book> result = bookRepo.findByTitle(keyword);
        if (result.isEmpty()) throw new EmptyLibraryException();
        return result;
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepo.findByAuthor(author);
    }

    public List<Book> searchByCategory(String category) {
        return bookRepo.findByCategory(category);
    }

    public List<Book> getAllBooks() throws EmptyLibraryException {
        List<Book> all = bookRepo.findAll();
        if (all.isEmpty()) throw new EmptyLibraryException();
        return all;
    }

    public List<Book> getAvailableBooks() {
        return bookRepo.findAvailableBooks();
    }

    // Streams: sorted by title using Comparator
    public List<Book> getAllBooksSorted() {
        return bookRepo.findAll().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());
    }

    // TreeMap: sorted books by title
    public TreeMap<String, Book> getBooksSortedMap() {
        return bookRepo.getBooksAsSortedMap();
    }

    public void displayAllBooks() {
        System.out.printf("  %-6s %-30s %-20s %-15s %-8s %s%n",
                "ID", "Title", "Author", "Category", "Copies", "Price");
        System.out.println("  " + "─".repeat(90));
        bookRepo.findAll().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(Book::displayBook);
    }
}
