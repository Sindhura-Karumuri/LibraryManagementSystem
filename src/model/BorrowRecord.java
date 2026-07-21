package model;

import java.io.Serializable;
import java.time.LocalDate;

public class BorrowRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final double FINE_PER_DAY = 10.0;
    private static final int    LOAN_DAYS    = 14;

    private String    recordId;
    private String    bookId;
    private String    studentId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double    fine;

    public BorrowRecord(String recordId, String bookId, String studentId, LocalDate borrowDate) {
        this.recordId   = recordId;
        this.bookId     = bookId;
        this.studentId  = studentId;
        this.borrowDate = borrowDate;
        this.dueDate    = borrowDate.plusDays(LOAN_DAYS);
        this.returnDate = null;
        this.fine       = 0.0;
    }

    // ── Getters ────────────────────────────────────────────────────────────────
    public String    getRecordId()   { return recordId; }
    public String    getBookId()     { return bookId; }
    public String    getStudentId()  { return studentId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate()    { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double    getFine()       { return fine; }
    public boolean   isReturned()    { return returnDate != null; }

    // ── Business Methods ───────────────────────────────────────────────────────
    public double calculateFine(LocalDate today) {
        LocalDate checkDate = (returnDate != null) ? returnDate : today;
        if (checkDate.isAfter(dueDate)) {
            long overdueDays = dueDate.until(checkDate).getDays();
            fine = overdueDays * FINE_PER_DAY;
        }
        return fine;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        calculateFine(returnDate);
    }

    public void extendDueDate() {
        this.dueDate = dueDate.plusDays(LOAN_DAYS);
    }

    @Override
    public String toString() {
        return String.format("Record[%s] Book:%s Student:%s Borrowed:%s Due:%s %s Fine:Rs.%.0f",
                recordId, bookId, studentId, borrowDate, dueDate,
                isReturned() ? "Returned:" + returnDate : "Active", fine);
    }
}
