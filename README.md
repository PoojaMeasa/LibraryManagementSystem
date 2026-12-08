# Library Management System

## Overview
The Library Management System is a console-based application developed using Core Java. It allows users to manage book records efficiently by performing basic CRUD (Create, Read, Update, Delete) operations.

## Technologies Used
- Java
- Eclipse IDE
- Git
- GitHub

## Key Features
- Add new books to the library.
- Update existing book details using Book ID.
- Delete books from the library.
- Search for a book using its ID.
- Display all available books.
- Menu-driven console interface.

## Project Structure

```text
LibraryManagementSystem
└── src
    └── com.librarymanagement
        ├── BookModel.java
        ├── LibraryManagement.java
        ├── LibraryService.java
        └── LibraryServiceImpl.java
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| BookModel | Represents book details such as ID, name, author, price, and publication year. |
| LibraryManagement | Handles user interaction and application execution. |
| LibraryService | Defines book management operations through an interface. |
| LibraryServiceImpl | Implements the business logic for managing books. |

## Application Workflow

1. The application starts from the `main()` method in `LibraryManagement`.
2. A `LibraryServiceImpl` object is created using a `LibraryService` reference.
3. A menu is displayed with available operations.
4. The user selects an operation and enters the required details.
5. The selected operation is passed to the corresponding service method.
6. `LibraryServiceImpl` performs the requested operation on the book array.
7. The result is displayed in the console.
8. The menu continues until the user selects the Exit option.

## CRUD Operations

| Operation | Description |
|---|---|
| Create | Adds a new book to the library. |
| Read | Searches for a book or displays all books. |
| Update | Modifies existing book information. |
| Delete | Removes a book using its ID. |

## Object-Oriented Programming Concepts

- **Encapsulation:** Book details are maintained using private variables and public getters and setters.
- **Abstraction:** The `LibraryService` interface defines operations without exposing their implementation.
- **Polymorphism:** An interface reference is used to hold the implementation class object.
- **Constructor Overloading:** The `BookModel` class contains default and parameterized constructors.
- **Method Overriding:** The implementation class provides definitions for interface methods.

## How to Run

1. Clone or download the repository.
2. Import the project into Eclipse IDE.
3. Open `LibraryManagement.java`.
4. Run the file as a Java Application.
5. Select an option from the console menu.

## Storage Details
- Uses a fixed-size array to store book objects.
- Supports a maximum of 10 books.
- Data is stored in memory only.
- Book records are not retained after the application terminates.

## Future Enhancements
- Integrate a MySQL database for permanent storage.
- Add book availability and issue/return functionality.
- Implement exception handling and input validation.
- Develop a graphical user interface.