package repository;

import model.BorrowRecord;
import util.FileUtil;

import java.util.*;
import java.util.stream.Collectors;

public class BorrowRepository {
    private static final String FILE = "data/borrowRecords.dat";

    private List<BorrowRecord> records;

    @SuppressWarnings("unchecked")
    public BorrowRepository() {
        List<BorrowRecord> loaded = FileUtil.deserialize(FILE);
        records = (loaded != null) ? loaded : new ArrayList<>();
    }

    public void saveBorrow(BorrowRecord record) {
        records.add(record);
        persist();
    }

    public Optional<BorrowRecord> findActiveRecord(String bookId, String studentId) {
        return records.stream()
                .filter(r -> r.getBookId().equals(bookId)
                          && r.getStudentId().equals(studentId)
                          && !r.isReturned())
                .findFirst();
    }

    public List<BorrowRecord> getBorrowHistory(String studentId) {
        return records.stream()
                .filter(r -> r.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    public List<BorrowRecord> getAllRecords()    { return Collections.unmodifiableList(records); }

    public List<BorrowRecord> getActiveRecords() {
        return records.stream().filter(r -> !r.isReturned()).collect(Collectors.toList());
    }

    public void update(BorrowRecord updated) {
        for (int i = 0; i < records.size(); i++) {
            if (records.get(i).getRecordId().equals(updated.getRecordId())) {
                records.set(i, updated);
                persist();
                return;
            }
        }
    }

    private void persist() { FileUtil.serialize(records, FILE); }
}
