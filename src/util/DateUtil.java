package util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private DateUtil() {}

    public static LocalDate today()              { return LocalDate.now(); }
    public static String    format(LocalDate d)  { return d != null ? d.format(FMT) : "N/A"; }
    public static long      daysBetween(LocalDate from, LocalDate to) {
        return from.until(to).getDays();
    }
}
