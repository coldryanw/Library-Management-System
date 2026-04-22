# Library-Management-System

1. Project Overview
This project is a Java-based Library Management System connected to a MariaDB database. 
It allows users to manage books, members, and borrowing records through a command-line interface.

2. Problem Statement
Libraries need a system to track books, members, and loans efficiently. 
Without a system, data may be lost or difficult to manage.

This application solves that problem by providing a structured way to:
- Store data in a database
- Perform CRUD operations
- Track borrowing and returning of books

3. Features
- Add, view, update, and delete books
- Add, view, update, and delete members
- Issue books to members
- Return books
- Store all data in MariaDB database
- Exception handling for invalid operations

4. Technologies Used
- Java (OOP concepts)
- MariaDB (Database)
- JDBC (Database connection)
- Eclipse IDE

5. How the System Works
- The program starts with a main menu
- Users choose options to manage books, members, or loans
- The system interacts with the database using SQL queries
- All changes are saved permanently in MariaDB

6. Project Structure
- model: contains entity classes
- service: contains business logic and CRUD operations
- dao: handles database connection
- exception: custom exceptions
- interfaces: contains interface definitions
- ui: contains main program and menu

7. Requirements
- Java JDK installed
- MariaDB installed and running
- MariaDB JDBC driver added to project

8. How to Run
1. Import project into Eclipse
2. Add MariaDB JDBC driver
3. Configure database connection in DatabaseConnection.java
4. Run Main.java

9. Sample Use Case
User selects:
1 → Manage Books → Add Book  
System asks for input → stores in database  
User can then view or update the book

10. Author
- Ruien Wu
