# Library Management System 📚

A full-featured library management system built in **Java 21** demonstrating OOP, collections, and data modeling.

## Features

- 📚 Book catalog management (add, remove, search)
- 👥 Member registration and management
- 📖 Borrow / return books with record tracking
- 🔍 Search by title, author, genre, or ISBN
- 📊 Library statistics dashboard
- 🌱 Pre-loaded with 5 sample books

## Key Concepts Demonstrated

| Concept | Where Used |
|---|---|
| OOP — 4 classes | `Book`, `Member`, `BorrowRecord`, `Library` |
| Collections | `HashMap`, `ArrayList`, `stream()` |
| Java Streams | Sorting, filtering, searching |
| Date/Time API | `LocalDate`, `DateTimeFormatter` |
| Comparator | Sorted listings |

## Project Structure

```
src/com/nikhil/library/
├── Book.java          # Book entity
├── Member.java        # Member entity
├── BorrowRecord.java  # Borrow transaction record
├── Library.java       # Core library logic
└── Main.java          # CLI entry point
```

## How to Run

```bash
# Compile
javac -d out src/com/nikhil/library/*.java

# Run
java -cp out com.nikhil.library.Main
```

## Sample Interaction

```
╔══════════════════════════════════════════════════╗
║        LIBRARY MANAGEMENT SYSTEM  v1.0          ║
║         City Central Library  📚                 ║
╚══════════════════════════════════════════════════╝

8. Borrow Book
  Member ID : 1001
  ISBN      : 978-0134685991
  ✓ "Effective Java" borrowed by Nikhil Kumar.
```

## Tech Stack

- **Language**: Java 21
- **Build**: `javac` (no build tool required)
- **Storage**: In-memory (ArrayList + HashMap)

---
*Built by [Nikhil Kumar](https://github.com/nikhil938112) for job portfolio*
