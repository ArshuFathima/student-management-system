# Student Management System

A console-based Student Management System built in Java. Demonstrates core
object-oriented programming concepts, collections, and file I/O — built as
a practical project to apply Java fundamentals to a small, complete
application.

## Features

- **Add** new student records (auto-incrementing ID)
- **View** all students in a formatted table
- **Search** students by name (partial, case-insensitive match)
- **Update** existing records (leave fields blank to keep current values)
- **Delete** records by ID
- **Persistent storage** — data is saved to `students.csv` and reloaded
  automatically on the next run, so nothing is lost between sessions

## Tech / Concepts Used

- Core Java (OOP: classes, encapsulation)
- Collections (`ArrayList`)
- File I/O (`BufferedReader`, `PrintWriter`) for CSV-based persistence
- Input validation and basic error handling
- Clean separation of concerns:
  - `Student.java` — data model
  - `StudentDatabase.java` — storage/CRUD logic
  - `Main.java` — console UI / menu loop

## How to Run

Requires JDK 8 or later.

```bash
cd src
javac *.java
java Main
```

The program will create a `students.csv` file in the `src` folder the
first time you add a student. This file stores all records between runs.

## Possible Future Improvements

- Switch storage to a real database (SQLite/MySQL) via JDBC
- Add a GUI using Java Swing or JavaFX
- Add sorting (by GPA, name, department) and filtering
- Add unit tests with JUnit

## Author

Arshu Fathima Y