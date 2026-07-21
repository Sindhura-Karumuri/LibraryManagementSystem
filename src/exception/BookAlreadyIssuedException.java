package exception;
public class BookAlreadyIssuedException extends Exception {
    public BookAlreadyIssuedException(String title) {
        super("No copies available for: " + title);
    }
}
