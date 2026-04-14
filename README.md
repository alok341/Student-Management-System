# Student Management System

## 📚 Project Overview
A comprehensive console-based Student Management System developed as part of the Java Developer Internship - Week 3 Task. This application demonstrates core Object-Oriented Programming (OOP) concepts, file handling, exception management, and layered architecture in Java.

## 🏗️ Project Architecture

### Layered Architecture
┌─────────────────────────────────────────────────────────────┐
│ Presentation Layer │
│ (Main.java - CLI) │
├─────────────────────────────────────────────────────────────┤
│ Service Layer │
│ (StudentService.java - Business Logic) │
├─────────────────────────────────────────────────────────────┤
│ Model Layer │
│ (Student.java - Data Model) │
├─────────────────────────────────────────────────────────────┤
│ Utility/Data Layer │
│ (FileHandler.java - Data Persistence) │
└─────────────────────────────────────────────────────────────┘

text

## 🔑 OOP Concepts Demonstrated

| Concept | Implementation |
|---------|----------------|
| **Encapsulation** | Private fields with public getters/setters in `Student` class |
| **Inheritance** | Custom `StudentException` extends `Exception` class |
| **Polymorphism** | Method overloading in `StudentService` (`addStudent` methods) |
| **Abstraction** | Service layer hides complex business logic from presentation |
| **Single Responsibility** | Each class has a specific, focused responsibility |
| **Open/Closed Principle** | Classes are open for extension but closed for modification |

## 📁 Project Structure
StudentManagementSystem/
│
├── src/
│ ├── model/
│ │ └── Student.java # Student entity with validation
│ │
│ ├── service/
│ │ └── StudentService.java # CRUD operations and business logic
│ │
│ ├── util/
│ │ └── FileHandler.java # File I/O operations
│ │
│ ├── exception/
│ │ └── StudentException.java # Custom exception handling
│ │
│ └── main/
│ └── Main.java # Console UI / Entry point
│
├── data/
│ └── students.txt # Persistent data storage (auto-created)
│
└── README.md # Project documentation

text

## ✨ Features

### Core Functionality
- ✅ **Add Student** - Add new student with auto-generated ID
- ✅ **View All Students** - Display complete student list
- ✅ **Search Students** - Search by ID, Name, or Course
- ✅ **Update Student** - Modify existing student information
- ✅ **Delete Student** - Remove student from system
- ✅ **Data Persistence** - Automatic save/load from text file
- ✅ **Statistics Dashboard** - View class averages and distributions
- ✅ **Sorting Options** - Sort by name or grade

### Input Validation
- Age: 16-100 years
- Email: Valid format validation
- Grade: 0-100 range
- Duplicate ID/Email prevention

## 🚀 How to Compile and Run

### Prerequisites
- Java JDK 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) OR Command Line

### Compilation Steps (Command Line)

1. **Navigate to source directory:**
```bash
cd StudentManagementSystem/
Compile all Java files:

bash
javac -d . src/model/*.java src/exception/*.java src/util/*.java src/service/*.java src/main/*.java
Run the application:

bash
java main.Main
Running in IDE
Import the project into your IDE

Ensure all packages are correctly recognized

Run Main.java as a Java Application

📝 Usage Guide
Main Menu Options
text
--- MAIN MENU ---
1. Add New Student
2. View All Students
3. Search Students
4. Update Student
5. Delete Student
6. View Statistics
7. View Sorted Students
8. Exit
Sample Interaction
Adding a Student:

text
--- ADD NEW STUDENT ---
Next available ID: 1
Enter name: John Doe
Enter age (16-100): 20
Enter email: john.doe@email.com
Enter course: Computer Science
Enter grade (0-100): 85.5
Student added successfully!
Viewing Statistics:

text
--- STUDENT STATISTICS ---
Total Students: 5
Average Grade: 78.34%
Highest Grade: ID: 2 | Name: Jane Smith | Grade: 95.00 (A)
Lowest Grade: ID: 4 | Name: Bob Wilson | Grade: 62.00 (D)

--- Course Distribution ---
Computer Science: 3 student(s)
Mathematics: 2 student(s)
📊 Data Storage Format
Data is stored in data/students.txt in CSV format:

text
1,John Doe,20,john.doe@email.com,Computer Science,85.5
2,Jane Smith,22,jane.smith@email.com,Mathematics,95.0
3,Bob Johnson,19,bob.j@email.com,Physics,72.3
🔧 Exception Handling
The system implements robust exception handling:

StudentException - Custom exception for business logic errors

Input Validation - Prevents invalid data entry

File I/O Errors - Graceful handling of file operations

User-Friendly Messages - Clear error feedback to users

🧪 Testing Scenarios
Test Cases Covered:
Adding students with valid/invalid data

Preventing duplicate IDs and emails

Searching with partial name matching

Updating with empty fields (keep existing)

Deleting with confirmation

File persistence across application restarts

🎯 Learning Outcomes
This project demonstrates proficiency in:

Object-Oriented Design Patterns

Multi-layer Architecture

File-based Data Persistence

Custom Exception Handling

Stream API and Lambda Expressions

Collections Framework

Input Validation Techniques

Console-based User Interface Design

🔄 Future Enhancements (Potential)
GUI Implementation (JavaFX/Swing)

Database Integration (JDBC/MySQL)

User Authentication System

Export to PDF/Excel

REST API Implementation

Unit Testing with JUnit

Logging with Log4j

👨‍💻 Developer Information
Project: Student Management System
Context: Java Developer Internship - Week 3 Task
Focus: Object-Oriented Programming Implementation

📄 License
This project is created for educational purposes as part of an internship task.

Built with ☕ Java and OOP Principles

text

## Key OOP Concepts Explained

| OOP Concept | How It's Used |
|-------------|---------------|
| **Encapsulation** | `Student` class has private fields, public getters/setters with validation |
| **Abstraction** | `StudentService` hides complex data operations behind simple method calls |
| **Inheritance** | `StudentException` inherits from `Exception` class |
| **Polymorphism** | Method overloading in `addStudent()` - can accept `Student` object or individual parameters |
| **Composition** | `StudentService` contains a `List<Student>` (has-a relationship) |

## Sample Output Screenshot (Text Representation)
========================================
STUDENT MANAGEMENT SYSTEM v1.0
========================================
Loaded 3 students from file.

--- MAIN MENU ---

Add New Student

View All Students

Search Students

Update Student

Delete Student

View Statistics

View Sorted Students

Exit

Enter your choice: 2

--- ALL STUDENTS (3) ---
ID: 1 | Name: Alice Johnson | Age: 20 | Email: alice@email.com | Course: CS | Grade: 88.50 (B)
ID: 2 | Name: Bob Smith | Age: 22 | Email: bob@email.com | Course: Math | Grade: 92.00 (A)
ID: 3 | Name: Carol Davis | Age: 21 | Email: carol@email.com | Course: Physics | Grade: 76.50 (C)

Press Enter to continue...

text

This complete project demonstrates professional Java development practices with proper package organization, separation of concerns, and comprehensive error handling - perfect for a Week 3 internship submission.
