package repository;

import model.Book;
import util.FileUtil;

import java.util.*;
import java.util.stream.Collectors;

public class BookRepository {
    private static final String FILE = "data/books.dat";

    private List<Book>   books;       // ArrayList for ordered storage
    private Set<String>  isbnSet;     // HashSet for O(1) ISBN uniqueness check

    @SuppressWarnings("unchecked")
    public BookRepository() {
        List<Book> loaded = FileUtil.deserialize(FILE);
        books  = (loaded != null) ? loaded : new ArrayList<>();
        isbnSet = books.stream().map(Book::getIsbn).collect(Collectors.toCollection(HashSet::new));
        if (books.isEmpty()) seed();
    }

    private void seed() {
        save(new Book("B001","The Power of Now",         "Eckhart Tolle",   "Self-Help",  "New World Library", 420, "9781577314806", 3));
        save(new Book("B002","Educated",                 "Tara Westover",   "Biography",  "Random House",      480, "9780399590504", 2));
        save(new Book("B003","Start With Why",           "Simon Sinek",     "Business",   "Portfolio",         450, "9781591846444", 4));
        save(new Book("B004","Man's Search for Meaning", "Viktor E. Frankl","Philosophy", "Beacon Press",      499, "9780807014271", 3));
        save(new Book("B005","To Kill a Mockingbird",    "Harper Lee",      "Fiction",    "HarperCollins",     399, "9780061935466", 5));
        save(new Book("B006","The Psychology of Money",  "Morgan Housel",   "Finance",    "Harriman House",    499, "9780857197689", 3));
        save(new Book("B007","Atomic Habits",            "James Clear",     "Self-Help",  "Avery",             460, "9780735211292", 4));
        save(new Book("B008","Deep Work",                "Cal Newport",     "Business",   "Grand Central",     430, "9781455586691", 2));
    }

    public void save(Book book) {
        books.add(book);
        isbnSet.add(book.getIsbn());
        persist();
    }

    public boolean isbnExists(String isbn) { return isbnSet.contains(isbn); }

    public Optional<Book> findById(String id) {
        return books.stream().filter(b -> b.getBookId().equalsIgnoreCase(id)).findFirst();
    }

    public List<Book> findAll() { return Collections.unmodifiableList(books); }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().toLowerCase(Locale.ROOT).contains(author.toLowerCase(Locale.ROOT)))
                .collect(Collectors.toList());
    }

    public List<Book> findByCategory(String category) {
        return books.stream()
                .filter(b -> b.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Book> findByTitle(String keyword) {
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT)))
                .collect(Collectors.toList());
    }

    public List<Book> findAvailableBooks() {
        return books.stream().filter(Book::isAvailable).collect(Collectors.toList());
    }

    // TreeMap: books sorted by title
    public TreeMap<String, Book> getBooksAsSortedMap() {
        TreeMap<String, Book> map = new TreeMap<>();
        books.forEach(b -> map.put(b.getTitle(), b));
        return map;
    }

    public boolean delete(String bookId) {
        Optional<Book> book = findById(bookId);
        book.ifPresent(b -> { isbnSet.remove(b.getIsbn()); books.remove(b); });
        if (book.isPresent()) { persist(); return true; }
        return false;
    }

    public void update(Book updated) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId().equals(updated.getBookId())) {
                books.set(i, updated);
                persist();
                return;
            }
        }
    }

    private void persist() { FileUtil.serialize(books, FILE); }
}
