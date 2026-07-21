package service;

import model.User;
import repository.UserRepository;

import java.util.Optional;

public class AuthenticationService {
    private final UserRepository userRepo;
    private User loggedInUser;

    public AuthenticationService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public Optional<User> login(String userId, String password) {
        Optional<User> user = userRepo.findById(userId);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            loggedInUser = user.get();
            loggedInUser.login();
            return user;
        }
        return Optional.empty();
    }

    public void logout() {
        if (loggedInUser != null) {
            loggedInUser.logout();
            loggedInUser = null;
        }
    }

    public boolean changePassword(String userId, String oldPassword, String newPassword) {
        Optional<User> user = userRepo.findById(userId);
        if (user.isPresent() && user.get().getPassword().equals(oldPassword)) {
            user.get().setPassword(newPassword);
            userRepo.save(user.get());
            return true;
        }
        return false;
    }

    public User getLoggedInUser() { return loggedInUser; }
}
