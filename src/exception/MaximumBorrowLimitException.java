package exception;
public class MaximumBorrowLimitException extends Exception {
    public MaximumBorrowLimitException(int limit) {
        super("Borrow limit reached. Maximum allowed: " + limit);
    }
}
