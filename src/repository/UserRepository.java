package repository;

import model.Librarian;
import model.Student;
import model.User;
import util.FileUtil;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepository {
    private static final String FILE = "data/users.dat";

    // HashMap<userId, User> — O(1) lookup
    private Map<String, User> users;

    @SuppressWarnings("unchecked")
    public UserRepository() {
        Map<String, User> loaded = FileUtil.deserialize(FILE);
        users = (loaded != null) ? loaded : new HashMap<>();
        if (users.isEmpty()) seed();
    }

    private void seed() {
        save(new Librarian("L001", "Admin",        "admin@library.com",   "9876543210", "admin123",   "EMP001"));
        save(new Student("S001",  "Alice Johnson", "alice@college.edu",   "9123456780", "alice123",   "Computer Science", 2));
        save(new Student("S002",  "Bob Smith",     "bob@college.edu",     "9234567891", "bob123",     "Electronics",      3));
        save(new Student("S003",  "Carol White",   "carol@college.edu",   "9345678902", "carol123",   "Mechanical",       1));
    }

    public void save(User user) {
        users.put(user.getUserId(), user);
        persist();
    }

    public Optional<User> findById(String userId) {
        return Optional.ofNullable(users.get(userId));
    }

    public Optional<User> findByEmail(String email) {
        return users.values().stream().filter(u -> u.getEmail().equalsIgnoreCase(email)).findFirst();
    }

    public Collection<User> findAll()      { return users.values(); }

    public boolean delete(String userId)   {
        boolean removed = users.remove(userId) != null;
        if (removed) persist();
        return removed;
    }

    private void persist() { FileUtil.serialize(users, FILE); }
}
