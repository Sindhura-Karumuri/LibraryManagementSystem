package exception;
public class DuplicateISBNException extends Exception {
    public DuplicateISBNException(String isbn) {
        super("A book with ISBN " + isbn + " already exists.");
    }
}
