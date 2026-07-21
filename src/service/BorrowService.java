package service;

import exception.*;
import model.Book;
import model.BorrowRecord;
import model.Student;
import repository.BookRepository;
import repository.BorrowRepository;
import repository.UserRepository;
import util.DateUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BorrowService {
    private final BorrowRepository borrowRepo;
    private final BookRepository   bookRepo;
    private final UserRepository   userRepo;

    public BorrowService(BorrowRepository borrowRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.borrowRepo = borrowRepo;
        this.bookRepo   = bookRepo;
        this.userRepo   = userRepo;
    }

    public BorrowRecord borrowBook(String studentId, String bookId)
            throws BookNotFoundException, BookAlreadyIssuedException,
                   UserNotFoundException, MaximumBorrowLimitException {

        Student student = (Student) userRepo.findById(studentId)
                .orElseThrow(() -> new UserNotFoundException(studentId));

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        if (!student.canBorrow())
            throw new MaximumBorrowLimitException(student.getMaxBorrowLimit());

        if (!book.isAvailable())
            throw new BookAlreadyIssuedException(book.getTitle());

        // Issue the book
        book.issueBook();
        bookRepo.update(book);

        student.borrowBook(bookId);
        userRepo.save(student);

        String recordId = "R" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        BorrowRecord record = new BorrowRecord(recordId, bookId, studentId, DateUtil.today());
        borrowRepo.saveBorrow(record);

        System.out.printf("  ✔ \"%s\" issued to %s. Due: %s%n",
                book.getTitle(), student.getName(), DateUtil.format(record.getDueDate()));
        return record;
    }

    public double returnBook(String studentId, String bookId)
            throws BookNotFoundException, UserNotFoundException {

        Student student = (Student) userRepo.findById(studentId)
                .orElseThrow(() -> new UserNotFoundException(studentId));

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));

        Optional<BorrowRecord> recordOpt = borrowRepo.findActiveRecord(bookId, studentId);
        if (recordOpt.isEmpty()) {
            System.out.println("  No active borrow record found.");
            return 0;
        }

        BorrowRecord record = recordOpt.get();
        record.markReturned(DateUtil.today());
        borrowRepo.update(record);

        book.returnBook();
        bookRepo.update(book);

        student.returnBook(bookId);
        userRepo.save(student);

        double fine = record.getFine();
        System.out.printf("  ✔ \"%s\" returned by %s. Fine: Rs.%.0f%n",
                book.getTitle(), student.getName(), fine);
        return fine;
    }

    public void renewBook(String studentId, String bookId)
            throws BookNotFoundException, UserNotFoundException {

        userRepo.findById(studentId).orElseThrow(() -> new UserNotFoundException(studentId));
        bookRepo.findById(bookId).orElseThrow(() -> new BookNotFoundException(bookId));

        Optional<BorrowRecord> recordOpt = borrowRepo.findActiveRecord(bookId, studentId);
        if (recordOpt.isEmpty()) { System.out.println("  No active borrow record found."); return; }

        BorrowRecord record = recordOpt.get();
        record.extendDueDate();
        borrowRepo.update(record);
        System.out.printf("  ✔ Renewed. New due date: %s%n", DateUtil.format(record.getDueDate()));
    }

    public List<BorrowRecord> getBorrowHistory(String studentId) {
        return borrowRepo.getBorrowHistory(studentId);
    }

    public List<BorrowRecord> getAllBorrowRecords() {
        return borrowRepo.getAllRecords();
    }
}
