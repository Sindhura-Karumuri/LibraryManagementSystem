package exception;
public class BookNotFoundException extends Exception {
    public BookNotFoundException(String bookId) {
        super("Book not found with ID: " + bookId);
    }
}
