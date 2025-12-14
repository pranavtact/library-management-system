# Library Management System

A comprehensive Library Management System implemented in Java, demonstrating Object-Oriented Programming (OOP) principles, SOLID design principles, and relevant design patterns.

## Project Overview

This system helps librarians efficiently manage books, patrons, and lending processes. It showcases best practices in software design and architecture, including proper use of design patterns, encapsulation, inheritance, and polymorphism.

## Features

### Core Functionality

- **Book Management**
  - Add, remove, and update books in the library inventory
  - Search books by title, author, or ISBN
  - Track book availability and quantity
  - Manage book status (Available, Borrowed, Reserved)

- **Patron Management**
  - Add and manage library patrons
  - Track patron information and contact details
  - Maintain complete borrowing history
  - Monitor active and overdue books per patron

- **Lending Process**
  - Check out books to patrons
  - Return books with tracking
  - Monitor due dates and overdue books
  - Enforce borrowing limits (max 5 books per patron)
  - Default borrowing period: 14 days

- **Inventory Management**
  - Real-time tracking of available and borrowed books
  - Automatic quantity management
  - Comprehensive reporting

## Technical Architecture

### Design Patterns Used

#### 1. **Observer Pattern**
- `LibraryEventObserver` - Interface for event observers
- `LibraryEventManager` - Manages and notifies observers
- `LibraryLogger` - Logs library events
- **Benefits:** Loose coupling, event-driven architecture, extensibility

#### 2. **Factory Pattern**
- `BookFactory` - Creates Book objects with validation
- `PatronFactory` - Creates Patron objects with auto-generated IDs
- **Benefits:** Centralized object creation, consistent initialization, encapsulation

### SOLID Principles Applied

- **S**ingle Responsibility Principle (SRP)
  - `BookService` - Handles only book operations
  - `PatronService` - Handles only patron operations
  - `LendingService` - Handles only lending operations

- **O**pen/Closed Principle
  - Services are open for extension through observer pattern
  - New observers can be added without modifying existing code

- **L**iskov Substitution Principle
  - All observers implement the `LibraryEventObserver` interface consistently
  - Services can be extended and substituted without breaking functionality

- **I**nterface Segregation Principle
  - `LibraryEventObserver` has focused, single-purpose methods
  - Services expose only necessary public methods

- **D**ependency Inversion Principle
  - Services depend on abstractions (`LibraryEventManager`, `LibraryEventObserver`)
  - High-level modules don't depend on low-level modules directly

### OOP Concepts Demonstrated

- **Encapsulation:** Private fields with public getters in entity classes
- **Inheritance:** Services extend base functionality patterns
- **Polymorphism:** Observer pattern with multiple implementations
- **Abstraction:** Service interfaces hide implementation details

## Class Diagram

```
┌─────────────────────────────────────────────────────────────────────────────────────┐
│                         LIBRARY MANAGEMENT SYSTEM                                   │
└─────────────────────────────────────────────────────────────────────────────────────┘

Models Package (models/)
═══════════════════════════════════════════════════════════════════════════════════════

    ┌─────────────────────────────┐
    │         Book                │
    ├─────────────────────────────┤
    │ - isbn: String (final)      │
    │ - title: String (final)     │
    │ - author: String (final)    │
    │ - publicationYear: int      │
    │ - status: BookStatus        │
    │ - quantity: int             │
    ├─────────────────────────────┤
    │ + getIsbn()                 │
    │ + getTitle()                │
    │ + getAuthor()               │
    │ + getPublicationYear()      │
    │ + getStatus()               │
    │ + getQuantity()             │
    │ + setStatus(status)         │
    │ + setQuantity(qty)          │
    └─────────────────────────────┘


    ┌─────────────────────────────┐
    │      Patron                 │
    ├─────────────────────────────┤
    │ - patronId: String (final)  │
    │ - name: String (final)      │
    │ - email: String (final)     │
    │ - phone: String             │
    │ - membershipDate: LocalDate │
    │ - borrowHistory: List       │
    ├─────────────────────────────┤
    │ + getPatronId()             │
    │ + getName()                 │
    │ + getEmail()                │
    │ + getPhone()                │
    │ + getMembershipDate()       │
    │ + getBorrowHistory()        │
    │ + addBorrowRecord(record)   │
    │ + getActiveBorrowCount()    │
    └─────────────────────────────┘
              ↓
          uses
              ↓
    ┌─────────────────────────────┐
    │    BorrowRecord             │
    ├─────────────────────────────┤
    │ - recordId: String (final)  │
    │ - patronId: String (final)  │
    │ - isbn: String (final)      │
    │ - borrowDate: LocalDate     │
    │ - dueDate: LocalDate        │
    │ - returnDate: LocalDate     │
    │ - isReturned: boolean       │
    ├─────────────────────────────┤
    │ + getRecordId()             │
    │ + getPatronId()             │
    │ + getIsbn()                 │
    │ + getBorrowDate()           │
    │ + getDueDate()              │
    │ + getReturnDate()           │
    │ + isReturned()              │
    │ + returnBook()              │
    │ + isOverdue()               │
    └─────────────────────────────┘


Services Package (services/)
═══════════════════════════════════════════════════════════════════════════════════════

    ┌──────────────────────────────────────┐
    │      BookService (SRP)               │
    ├──────────────────────────────────────┤
    │ - bookInventory: Map<String, Book>   │
    │ - eventManager: LibraryEventManager   │
    ├──────────────────────────────────────┤
    │ + addBook(book)                      │
    │ + removeBook(isbn)                   │
    │ + updateBook(isbn, book)             │
    │ + searchByTitle(title)               │
    │ + searchByAuthor(author)             │
    │ + searchByIsbn(isbn)                 │
    │ + getTotalBookCount()                │
    │ + getAllBooks()                      │
    │ + isBookAvailable(isbn)              │
    │ + decrementQuantity(isbn)            │
    │ + incrementQuantity(isbn)            │
    └──────────────────────────────────────┘
              ↓
           uses
              ↓
    ┌──────────────────────────────────────┐
    │    PatronService (SRP)               │
    ├──────────────────────────────────────┤
    │ - patrons: Map<String, Patron>       │
    ├──────────────────────────────────────┤
    │ + addPatron(patron)                  │
    │ + removePatron(patronId)             │
    │ + updatePatron(id, patron)           │
    │ + getPatron(patronId)                │
    │ + getAllPatrons()                    │
    │ + patronExists(patronId)             │
    │ + getTotalPatronCount()              │
    └──────────────────────────────────────┘


    ┌──────────────────────────────────────┐
    │    LendingService (SRP)              │
    ├──────────────────────────────────────┤
    │ - borrowRecords: Map                 │
    │ - bookService: BookService           │
    │ - patronService: PatronService       │
    │ - eventManager: LibraryEventManager   │
    ├──────────────────────────────────────┤
    │ + checkoutBook(patronId, isbn)       │
    │ + returnBook(recordId)               │
    │ + getBorrowRecord(recordId)          │
    │ + getPatronBorrowHistory(patronId)   │
    │ + getActiveBorrows(patronId)         │
    │ + getOverdueBooks(patronId)          │
    │ + getAllOverdueBooks()               │
    │ + getBorrowingLimit()                │
    │ + getBorrowingPeriodDays()           │
    │ + getTotalBorrowRecords()            │
    └──────────────────────────────────────┘


Patterns Package (patterns/)
═══════════════════════════════════════════════════════════════════════════════════════

Observer Pattern:
─────────────────

    ┌────────────────────────────────────────┐
    │  <<interface>>                         │
    │  LibraryEventObserver                  │
    ├────────────────────────────────────────┤
    │ + onBookAdded(isbn, title)             │
    │ + onBookRemoved(isbn, title)           │
    │ + onBookBorrowed(isbn, patronId)       │
    │ + onBookReturned(isbn, patronId)       │
    └────────────────────────────────────────┘
              ↑          ↑
          implements implements
              │          │
    ┌─────────────────┐  ┌────────────────────┐
    │  LibraryLogger  │  │  Custom Observers  │
    │  (implements)   │  │   (future)         │
    ├─────────────────┤  └────────────────────┘
    │ + onBookAdded() │
    │ + onBookRemoved()
    │ + onBookBorrowed()
    │ + onBookReturned()
    └─────────────────┘


    ┌────────────────────────────────────┐
    │   LibraryEventManager              │
    │   (Observable/Subject)             │
    ├────────────────────────────────────┤
    │ - observers: List<Observer>        │
    ├────────────────────────────────────┤
    │ + subscribe(observer)              │
    │ + unsubscribe(observer)            │
    │ + notifyBookAdded()                │
    │ + notifyBookRemoved()              │
    │ + notifyBookBorrowed()             │
    │ + notifyBookReturned()             │
    └────────────────────────────────────┘


Factory Pattern:
────────────────

    ┌────────────────────────────────┐
    │     BookFactory                │
    │     (Factory)                  │
    ├────────────────────────────────┤
    │ + createBook(isbn, title,      │
    │    author, year, qty): Book    │
    └────────────────────────────────┘
              │
              │ creates
              ↓
         Book (Product)


    ┌────────────────────────────────┐
    │    PatronFactory               │
    │    (Factory)                   │
    ├────────────────────────────────┤
    │ + createPatron(name, email,    │
    │    phone): Patron              │
    │ + createPatronWithId(id,       │
    │    name, ...): Patron          │
    └────────────────────────────────┘
              │
              │ creates
              ↓
        Patron (Product)


Library Package (library/)
═══════════════════════════════════════════════════════════════════════════════════════

    ┌────────────────────────────────────────────┐
    │  LibraryManagementSystem                   │
    │  (Facade Pattern)                          │
    ├────────────────────────────────────────────┤
    │ - bookService: BookService                 │
    │ - patronService: PatronService             │
    │ - lendingService: LendingService           │
    │ - eventManager: LibraryEventManager         │
    ├────────────────────────────────────────────┤
    │ + Book Management Methods                  │
    │ + Patron Management Methods                │
    │ + Lending Methods                          │
    │ + Service Getter Methods                   │
    └────────────────────────────────────────────┘
              │
      ┌───────┼───────┬─────────┐
      │       │       │         │
    uses   uses   uses       uses
      │       │       │         │
      ↓       ↓       ↓         ↓


System Flow:
═══════════════════════════════════════════════════════════════════════════════════════

1. Add Book → BookFactory → BookService → EventManager → LibraryLogger
                                   ↓
                            Inventory Updated

2. Add Patron → PatronFactory → PatronService

3. Checkout Book → LendingService → BookService & PatronService → EventManager
                          ↓
                   BorrowRecord Created

4. Return Book → LendingService → BookService & PatronService → EventManager
                        ↓
                  Record Updated

```

## Folder Structure

```
src/
├── App.java                           # Main application with demo
├── models/
│   ├── Book.java                      # Book entity
│   ├── Patron.java                    # Patron entity
│   └── BorrowRecord.java              # Borrow transaction record
├── services/
│   ├── BookService.java               # Book management service
│   ├── PatronService.java             # Patron management service
│   └── LendingService.java            # Lending operations service
├── patterns/
│   ├── factory/
│   │   ├── BookFactory.java           # Book factory
│   │   └── PatronFactory.java         # Patron factory
│   └── observer/
│       ├── LibraryEventObserver.java  # Observer interface
│       ├── LibraryEventManager.java   # Observable/Subject
│       └── LibraryLogger.java         # Concrete observer
└── library/
    └── LibraryManagementSystem.java   # Main facade class

lib/                                  # Dependencies (none required)
```

## How to Build and Run

### Prerequisites
- Java 8 or higher

### Build
```bash
# Compile the project
javac -d bin src/**/*.java
```

### Run
```bash
# Run the application with demo
java -cp bin App
```

### Expected Output
The application will demonstrate:
1. Adding 5 sample books to the library
2. Adding 3 sample patrons
3. Searching for books by title, author, and ISBN
4. Checking out books for patrons
5. Displaying patron borrow history
6. Returning books
7. Displaying library inventory summary

## Key Design Decisions

### 1. **Immutable Entity Keys**
- Book ISBN, Patron ID, and BorrowRecord ID are final
- Ensures data integrity and thread-safety

### 2. **Service Separation**
- Each service handles a specific domain
- Makes testing and maintenance easier
- Follows Single Responsibility Principle

### 3. **Factory Pattern for Object Creation**
- Validates inputs during creation
- Centralizes creation logic
- Ensures consistent object initialization

### 4. **Observer Pattern for Events**
- Decouples event sources from event handlers
- Easy to add new observers without modifying existing code
- Supports logging, notifications, and future extensions

### 5. **Collections Usage**
- `HashMap` for efficient lookups by key
- `ArrayList` for maintaining order in collections
- `List` interface for flexibility

### 6. **Lending Constraints**
- Maximum 5 books per patron (prevents abuse)
- 14-day borrowing period (standard library practice)
- Overdue tracking (automated reminders possible)

## Logging

The system uses Java's built-in logging with timestamps:

- **Console Output:** Real-time event visibility with formatted timestamps
- **Format:** `YYYY-MM-DD HH:MM:SS [INFO] ClassName - Message`
- **Events Logged:**
  - Book additions/removals
  - Book checkouts/returns
  - Observer subscriptions
  - System status messages

## Extensibility

The design allows easy extensions:

### Add a New Observer
```java
public class EmailNotifier implements LibraryEventObserver {
    @Override
    public void onBookAdded(String isbn, String title) {
        // Send email notification
    }
    // ... other methods
}

// Register in LibraryManagementSystem
eventManager.subscribe(new EmailNotifier());
```

### Add New Lending Rules
```java
// Extend LendingService to add new methods
public boolean canBorrow(String patronId) {
    // Custom logic
}
```

## SOLID Principles Verification

| Principle | Implementation |
|-----------|-----------------|
| **SRP** | Each service has one responsibility; BookService for books, PatronService for patrons, LendingService for lending |
| **OCP** | New observers can be added without modifying LibraryEventManager |
| **LSP** | All observers implement LibraryEventObserver consistently |
| **ISP** | LibraryEventObserver has focused, minimal methods |
| **DIP** | Services depend on abstractions (LibraryEventManager, interfaces) |

## Design Patterns Verification

| Pattern | Classes | Benefits |
|---------|---------|----------|
| **Observer** | LibraryEventObserver, LibraryEventManager, LibraryLogger | Event-driven, loose coupling, extensible |
| **Factory** | BookFactory, PatronFactory | Centralized creation, validation, consistency |
| **Facade** | LibraryManagementSystem | Simplified interface, coordinates multiple services |

## Future Enhancements

1. **Persistence Layer**
   - Database integration (PostgreSQL, MySQL)
   - File-based serialization

2. **Advanced Features**
   - Book reservations
   - Fine calculation for overdue books
   - Book recommendations
   - Multi-library support

3. **User Interface**
   - Web interface (Spring Boot)
   - Desktop GUI (JavaFX/Swing)
   - REST API (Spring REST)

4. **Additional Patterns**
   - Strategy pattern for fine calculation
   - Decorator pattern for book properties
   - Command pattern for transactions

## Code Quality Metrics

- **OOP Concepts:** Encapsulation, Inheritance, Polymorphism, Abstraction ✓
- **Design Patterns:** Observer, Factory ✓
- **SOLID Principles:** All 5 principles applied ✓
- **Collections:** Appropriate use of Map, List ✓
- **Logging:** Built-in Java logging with timestamps ✓
- **Documentation:** JavaDoc comments throughout ✓

## License

This project is provided as-is for educational purposes.

## Author

Developed as a demonstration of Java OOP concepts and design patterns.

