package service;

import model.Student;
import model.User;
import repository.UserRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void registerStudent(Student student) {
        userRepo.save(student);
    }

    public Optional<User> findById(String userId) {
        return userRepo.findById(userId);
    }

    public List<Student> getAllStudents() {
        return userRepo.findAll().stream()
                .filter(u -> u instanceof Student)
                .map(u -> (Student) u)
                .collect(Collectors.toList());
    }

    public void displayAllStudents() {
        System.out.printf("  %-8s %-20s %-20s %-15s %-6s %s%n",
                "ID", "Name", "Email", "Department", "Year", "Borrowed");
        System.out.println("  " + "─".repeat(80));
        getAllStudents().forEach(s ->
            System.out.printf("  %-8s %-20s %-20s %-15s %-6d %d/%d%n",
                    s.getUserId(), s.getName(), s.getEmail(),
                    s.getDepartment(), s.getYear(),
                    s.getBorrowedBookIds().size(), s.getMaxBorrowLimit()));
    }
}
