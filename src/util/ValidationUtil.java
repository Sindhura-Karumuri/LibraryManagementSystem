package util;

public class ValidationUtil {
    private ValidationUtil() {}

    public static boolean isNullOrBlank(String s)  { return s == null || s.trim().isEmpty(); }
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }
    public static boolean isValidISBN(String isbn) {
        return isbn != null && isbn.matches("\\d{10}|\\d{13}");
    }
    public static boolean isPositive(double value) { return value > 0; }
    public static boolean isPositive(int value)    { return value > 0; }
}
