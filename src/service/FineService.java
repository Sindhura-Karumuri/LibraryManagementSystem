package service;

import model.BorrowRecord;
import repository.BorrowRepository;
import util.DateUtil;

import java.util.List;

public class FineService {
    private static final double FINE_PER_DAY = 10.0;
    private final BorrowRepository borrowRepo;

    public FineService(BorrowRepository borrowRepo) {
        this.borrowRepo = borrowRepo;
    }

    public double calculateFine(BorrowRecord record) {
        return record.calculateFine(DateUtil.today());
    }

    // Streams: sum all outstanding fines for a student
    public double getTotalFine(String studentId) {
        return borrowRepo.getBorrowHistory(studentId).stream()
                .mapToDouble(r -> r.calculateFine(DateUtil.today()))
                .sum();
    }

    public void generateFineReceipt(String studentId) {
        List<BorrowRecord> history = borrowRepo.getBorrowHistory(studentId);
        System.out.println("\n  ── Fine Receipt ──────────────────────────────");
        System.out.printf("  %-10s %-10s %-12s %-12s %s%n",
                "RecordID", "BookID", "Due Date", "Return Date", "Fine");
        System.out.println("  " + "─".repeat(60));
        history.forEach(r -> System.out.printf("  %-10s %-10s %-12s %-12s Rs.%.0f%n",
                r.getRecordId(), r.getBookId(),
                DateUtil.format(r.getDueDate()),
                DateUtil.format(r.getReturnDate()),
                r.calculateFine(DateUtil.today())));
        System.out.println("  " + "─".repeat(60));
        System.out.printf("  Total Fine: Rs.%.0f  (Rs.%.0f/day)%n",
                getTotalFine(studentId), FINE_PER_DAY);
    }
}
