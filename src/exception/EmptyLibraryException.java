package exception;
public class EmptyLibraryException extends Exception {
    public EmptyLibraryException() { super("The library has no books."); }
}
