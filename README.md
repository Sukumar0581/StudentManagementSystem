# Student Management System

## Project Overview
The Student Management System is a console-based Java application developed to manage student records efficiently. It allows users to add, display, and search student details, calculate total and average marks, and check student pass or fail status.

This project demonstrates fundamental Java programming concepts and provides a simple way to manage multiple student records.

## Features
- Add new student details (ID, Name, Age, and Marks).
- Display all registered students.
- Search students using their unique ID.
- Calculate total and average marks.
- Check PASS or FAIL status automatically.
- Manage multiple student records using ArrayList.
- Prevent duplicate student IDs.
- Validate user inputs.
- Handle invalid inputs using exception handling.
- Menu-driven console interface.

## Technologies Used
- **Programming Language:** Java
- **IDE:** Visual Studio Code / Eclipse
- **Concepts:** OOP, Classes, Objects, Constructors, Methods, Arrays, ArrayList, Loops, Conditional Statements, Wrapper Classes, Exception Handling.

## Project Structure
```text
StudentManagementSystem/
│
├── StudentManagementSystem.java
└── README.md
```

## Requirements
- Java JDK 8 or above
- Visual Studio Code or Eclipse
- Java compiler (Javac)

## How to Run

**1. Clone the repository**
```bash
git clone YOUR_REPOSITORY_URL
```

**2. Open the project folder**
```bash
cd StudentManagementSystem
```

**3. Compile the Java program**
```bash
javac StudentManagementSystem.java
```

**4. Run the application**
```bash
java StudentManagementSystem
```

## Pass/Fail Criteria
- Each student has five subjects.
- Each subject carries 100 marks.
- Minimum passing marks are 35 in each subject.
- If a student scores below 35 in any subject, the result is FAIL.
- Otherwise, the result is PASS.

## Sample Output
```text
STUDENT MANAGEMENT SYSTEM

1. Add Student
2. Display All Students
3. Search Student
4. Display Student Results
5. Exit

Enter your choice: 1

Enter Student ID: 101
Enter Student Name: Rahul
Enter Student Age: 20

Enter Subject 1 Marks: 85
Enter Subject 2 Marks: 75
Enter Subject 3 Marks: 90
Enter Subject 4 Marks: 80
Enter Subject 5 Marks: 70

Student added successfully!
```

## Learning Outcomes
- Understanding Java Object-Oriented Programming.
- Working with collections and arrays.
- Implementing methods and loops.
- Using Wrapper Classes for data conversion.
- Handling runtime input errors using exceptions.
- Developing a menu-driven console application.

## Future Enhancements
- Database connectivity using MySQL.
- Update and delete student records.
- Graphical User Interface (GUI).
- Permanent storage
