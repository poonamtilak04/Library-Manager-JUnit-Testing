# Library Manager – Unit Testing with JUnit 5

## Project Overview

This project is part of the EdVyro Java Development Internship (Task 04).

It demonstrates automated unit testing of a Library Management System using Java 17, Maven, and JUnit 5.

## Features Tested

- Borrowing available books.
- Preventing borrowing of already borrowed books.
- Returning borrowed books.
- Preventing returns of available books.
- Calculating book due dates.
- Searching library records.
- Loading library records from CSV files.
- Handling empty and header-only files.
- Handling invalid dates and duplicate book IDs.
- Handling missing files.

## Technologies Used

- Java 17
- Maven
- JUnit 5
- CSV file storage
- Visual Studio Code

## How to Run the Tests

Make sure Java and Maven are installed.

Run the following command from the project directory:

```bash
mvn test
```

## Bugs Identified and Fixed

1. Corrected the book loan due-date calculation.
2. Prevented a member from borrowing an already borrowed book.
3. Prevented returning a book that was not borrowed.
4. Added safe handling for empty CSV files.
5. Added duplicate book ID detection while preserving the first record.

## Test Results

All 11 unit tests passed successfully.

- Tests run: 11
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: SUCCESS

## Project Structure

```text
src/
├── main/java/edvyro/library/
│   ├── Book.java
│   ├── Status.java
│   ├── LoadResult.java
│   ├── LibraryException.java
│   ├── Library.java
│   └── CsvStore.java
└── test/
    ├── java/edvyro/library/
    │   └── LibraryTest.java
    └── resources/
        ├── library-records-sample.csv
        ├── empty.csv
        ├── header-only.csv
        ├── bad-date.csv
        ├── duplicate-id.csv
        └── wrong-columns.csv
```

## Conclusion

This project helped me understand automated testing, identifying bugs, validating application behaviour, and using JUnit 5 with Maven.