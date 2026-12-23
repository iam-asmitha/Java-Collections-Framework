# Java Collections Framework

A beginner-friendly Java learning repository covering the Java Collections Framework, with practical examples and a console-based Student Management System.

## Learning objectives

- Understand and use `ArrayList`.
- Store and retrieve key-value pairs with `HashMap`.
- Store unique values with `HashSet`.
- Practise adding, viewing, searching, updating, and deleting student records.
- Use methods, loops, conditionals, and basic input validation in a practical program.

## Programs included

| File | What it demonstrates |
|---|---|
| `ArrayListExample.java` | Add, access, update, remove, and check list elements |
| `HashMapExample.java` | Store and retrieve student names using IDs |
| `HashSetExample.java` | Store unique department names |
| `Student.java` | Student data model |
| `StudentManagementSystem.java` | Console-based CRUD application using all three collections |

## Student Management System features

1. Add a student with ID, name, department, and year.
2. View all student records.
3. Search for a student by ID.
4. Update a student's details.
5. Delete a student record.
6. View unique department names.
7. Validate menu input and reject duplicate student IDs.

## Collections used

- **ArrayList:** Maintains the student records in insertion order.
- **HashMap:** Maps each student ID to its student record for convenient lookup.
- **HashSet:** Stores unique department names.

> Note: This is an in-memory learning project. Records are cleared when the application exits. File storage can be added in a later module.

## Requirements

- JDK 8 or later
- Terminal / Command Prompt, VS Code, or another Java IDE

## How to run

Open a terminal in this project folder.

Compile all Java files:

```bash
javac *.java
```

Run the main application:

```bash
java StudentManagementSystem
```

Run an individual collection example:

```bash
java ArrayListExample
java HashMapExample
java HashSetExample
```

## Sample menu

```text
=================================
     STUDENT MANAGEMENT SYSTEM
=================================

1. Add student
2. View all students
3. Search student by ID
4. Update student
5. Delete student
6. View unique departments
0. Exit
```

## Concepts practised

Java classes and objects, methods, `ArrayList`, `HashMap`, `HashSet`, loops, conditional statements, input validation, and basic exception handling.

## Author

Asmitha R

## Project status

Completed learning project for Module 2 – Java Collections Framework.
