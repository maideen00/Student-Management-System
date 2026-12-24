Task 04 – Student Management System

Project Description

A menu-driven Java application designed to manage student records using Object-Oriented Programming and file handling.

Features

- Enrol new students.
- Assign and update student grades.
- Search students using their ID.
- Generate student reports.
- Save student records in a text file.
- Load previously saved records automatically.
- Prevent duplicate student IDs.
- Validate grades between 0 and 100.

Technologies Used

- Java
- OOP
- Interface
- ArrayList
- File Handling
- Exception Handling

Class Structure

1. StudentOperations

An interface that defines the operations available in the system.

2. Student

Stores student details such as ID, name, department and grade.

3. StudentManager

Implements StudentOperations and manages student records and operations.

4. FileHandler

Handles reading and writing student information to students.txt.

5. Main

Provides the menu-driven interface and accepts user input.

Class Relationship

StudentOperations (Interface)
|
| implemented by
v
StudentManager
|
| manages
v
Student

FileHandler handles file storage.

Main controls the application.

