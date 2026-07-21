# 📚 Library Management System

A console-based Library Management System built with **Core Java**, demonstrating all four OOP pillars, layered architecture, Java Collections, Streams, custom exceptions, and file-based persistence.

---

## 🚀 Features

- 🔐 Role-based authentication — Admin (Librarian) & Student
- 📖 Full book management — Add, Update, Delete, Search, Sort
- 🔄 Borrow, Return & Renew books
- 💰 Automatic fine calculation (Rs. 10/day after 14-day loan period)
- 🔍 Search by Title, Author, or Category
- 📊 Borrow history & fine receipts
- 💾 Data persistence via Java Serialization (survives restarts)

---

## 🏗️ Project Structure

```
LibraryManagementSystem/
├── data/                        # Serialized data files (auto-generated)
│   ├── books.dat
│   ├── users.dat
│   └── borrowRecords.dat
└── src/
    ├── Main.java                # Entry point
    ├── model/                   # Domain entities
    │   ├── User.java            # Abstract base class
    │   ├── Librarian.java       # Admin role
    │   ├── Student.java         # Student role
    │   ├── Book.java
    │   └── BorrowRecord.java
    ├── repository/              # Data access layer
    │   ├── BookRepository.java
    │   ├── UserRepository.java
    │   └── BorrowRepository.java
    ├── service/                 # Business logic layer
    │   ├── AuthenticationService.java
    │   ├── BookService.java
    │   ├── BorrowService.java
    │   ├── FineService.java
    │   └── UserService.java
    ├── ui/
    │   └── ConsoleUI.java       # Presentation layer
    ├── exception/               # Custom exceptions
    │   ├── BookNotFoundException.java
    │   ├── BookAlreadyIssuedException.java
    │   ├── DuplicateISBNException.java
    │   ├── EmptyLibraryException.java
    │   ├── InvalidBookException.java
    │   ├── MaximumBorrowLimitException.java
    │   └── UserNotFoundException.java
    └── util/
        ├── DateUtil.java
        ├── FileUtil.java
        └── ValidationUtil.java
```

---

## 🧱 OOP Pillars

| Pillar | Implementation |
|---|---|
| **Encapsulation** | Private fields with getters/setters in `Book`, `User`, `BorrowRecord` |
| **Inheritance** | `Student` and `Librarian` extend abstract `User` |
| **Polymorphism** | `showMenu()` and `getRole()` overridden in each subclass |
| **Abstraction** | `User` is abstract with abstract methods `showMenu()` and `getRole()` |

---

## 🗂️ Collections Used

| Collection | Where | Purpose |
|---|---|---|
| `ArrayList` | `BookRepository`, `BorrowRepository`, `Student` | Ordered storage |
| `HashMap` | `UserRepository` | O(1) user lookup by ID |
| `HashSet` | `BookRepository.isbnSet` | O(1) ISBN uniqueness check |
| `TreeMap` | `BookService.getBooksSortedMap()` | Books sorted by title |

---

## 🌊 Java Streams Used

- `BookService.getAllBooksSorted()` — sorted by title using `Comparator`
- `BookService.displayAllBooks()` — stream + `forEach` for display
- `FineService.getTotalFine()` — `mapToDouble().sum()` for fine aggregation
- `BookRepository` — `filter` for search by title, author, category
- `UserService.getAllStudents()` — `filter` + `map` to extract students

---

## ⚠️ Custom Exceptions

| Exception | Thrown When |
|---|---|
| `BookNotFoundException` | Book ID doesn't exist |
| `BookAlreadyIssuedException` | No copies available |
| `DuplicateISBNException` | ISBN already registered |
| `EmptyLibraryException` | No books in library |
| `InvalidBookException` | Invalid book data on add |
| `MaximumBorrowLimitException` | Student exceeds 3-book limit |
| `UserNotFoundException` | User ID doesn't exist |

---

## 💾 File Persistence

Data is automatically serialized to the `data/` directory using `ObjectOutputStream` / `ObjectInputStream` via `FileUtil`. All model classes implement `Serializable` with a `serialVersionUID`.

| File | Contents |
|---|---|
| `data/books.dat` | All book records |
| `data/users.dat` | All user records |
| `data/borrowRecords.dat` | All borrow/return records |

---

## 💰 Fine Calculation

- Loan period: **14 days**
- Fine rate: **Rs. 10 per overdue day**
- Calculated in `BorrowRecord.calculateFine()` and aggregated in `FineService`

---

## 🔐 Default Credentials

### Admin
| Field | Value |
|---|---|
| ID | `L001` |
| Password | `admin123` |

### Students
| ID | Name | Password |
|---|---|---|
| `S001` | Alice Johnson | `alice123` |
| `S002` | Bob Smith | `bob123` |
| `S003` | Carol White | `carol123` |

---

## 🛠️ How to Run

### Prerequisites
- Java JDK 17 or higher

### Compile
```bash
javac -d out -sourcepath src src/Main.java src/model/*.java src/exception/*.java src/repository/*.java src/service/*.java src/ui/*.java src/util/*.java
```

### Run
```bash
java -cp out Main
```

> Run both commands from the project root: `LibraryManagementSystem/`

---

## 📦 Seeded Data

The system auto-seeds on first run with:

**8 Books** — Atomic Habits, Deep Work, Educated, Man's Search for Meaning, Start With Why, The Power of Now, The Psychology of Money, To Kill a Mockingbird

**4 Users** — 1 Librarian (Admin) + 3 Students

---

## 🧰 Tech Stack

- **Language:** Java 17+
- **Architecture:** Layered (Model → Repository → Service → UI)
- **Persistence:** Java Object Serialization
- **UI:** Console / Terminal
- **Build:** Manual `javac` (no build tool required)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
