import repository.*;
import service.*;
import ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        // Dependency Injection — repositories injected into services
        BookRepository   bookRepo   = new BookRepository();
        UserRepository   userRepo   = new UserRepository();
        BorrowRepository borrowRepo = new BorrowRepository();

        AuthenticationService authService   = new AuthenticationService(userRepo);
        BookService           bookService   = new BookService(bookRepo);
        UserService           userService   = new UserService(userRepo);
        BorrowService         borrowService = new BorrowService(borrowRepo, bookRepo, userRepo);
        FineService           fineService   = new FineService(borrowRepo);

        ConsoleUI ui = new ConsoleUI(authService, bookService, userService, borrowService, fineService);
        ui.start();
    }
}
