package model;

public class Librarian extends User {
    private static final long serialVersionUID = 1L;

    private String employeeId;

    public Librarian(String userId, String name, String email, String phone,
                     String password, String employeeId) {
        super(userId, name, email, phone, password);
        this.employeeId = employeeId;
    }

    public String getEmployeeId() { return employeeId; }

    public void addBook()    { System.out.println("  [Librarian] Adding book..."); }
    public void deleteBook() { System.out.println("  [Librarian] Deleting book..."); }
    public void updateBook() { System.out.println("  [Librarian] Updating book..."); }
    public void viewMembers(){ System.out.println("  [Librarian] Viewing members..."); }

    @Override
    public String getRole() { return "Librarian"; }

    @Override
    public void showMenu() {
        System.out.println("\n┌─────────────────────────────────┐");
        System.out.println("│          ADMIN MENU             │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Add Book                    │");
        System.out.println("│  2. Update Book                 │");
        System.out.println("│  3. Delete Book                 │");
        System.out.println("│  4. Search Book                 │");
        System.out.println("│  5. View All Books              │");
        System.out.println("│  6. View All Students           │");
        System.out.println("│  7. View Borrow History         │");
        System.out.println("│  8. Logout                      │");
        System.out.println("└─────────────────────────────────┘");
    }
}
