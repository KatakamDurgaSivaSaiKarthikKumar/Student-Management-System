# Student Management System

## 1. Project Overview

The Student Management System is a simple Java console-based application developed using Core Java.

This project helps users manage student information easily. Users can add new students, view all students, search for a student, update student details, and delete student records.

The main objective of this project is to understand and implement Java programming concepts such as Object-Oriented Programming (OOP), ArrayList, methods, constructors, encapsulation, and exception handling.

## 2. Features

- **Add Student:** Add a new student with details such as ID, name, age, department, and marks.
- **View Students:** Display all student records.
- **Search Student:** Search for a student using their unique ID.
- **Update Student:** Modify the details of an existing student.
- **Delete Student:** Remove a student record using their ID.
- **Input Validation:** Handle invalid inputs and prevent duplicate student IDs.

## 3. Technologies Used

- Java
- Core Java
- Object-Oriented Programming (OOP)
- ArrayList
- Scanner
- Exception Handling
- Visual Studio Code / Cursor IDE

## 4. Project Structure

```text
StudentManagementSystem/
│
├── Student.java
├── StudentService.java
├── Main.java
└── README.md
```

### File Descriptions

- **Student.java:** Defines the Student class and stores student details.
- **StudentService.java:** Contains methods to add, view, search, update, and delete student records.
- **Main.java:** Contains the main method and displays the menu to interact with the application.
- **README.md:** Contains project information and execution instructions.

## 5. Requirements

Before running this project, make sure you have:

1. Java Development Kit (JDK) installed.
2. Command Prompt or PowerShell.
3. Git (optional, for cloning the repository).

To check whether Java is installed, open Command Prompt or PowerShell and execute:

```bash
java -version
```

To check the Java compiler:

```bash
javac -version
```

If both commands display version information, Java is installed successfully.

If these commands are not recognized, install a JDK and configure its PATH environment variable.

## 6. How to Download the Project

### Option 1: Clone Using Git

Open Command Prompt or PowerShell and execute:

```bash
git clone https://github.com/YOUR_USERNAME/Student-Management-System.git
```

Replace `YOUR_USERNAME` with your GitHub username.

Navigate to the project folder:

```bash
cd Student-Management-System
```

### Option 2: Download ZIP

1. Open the GitHub repository.
2. Click the green **Code** button.
3. Select **Download ZIP**.
4. Extract the downloaded ZIP file.
5. Open Command Prompt or PowerShell.
6. Navigate to the extracted project folder.

## 7. How to Compile and Run the Project

Follow these steps to execute the application.

### Step 1: Open the Project Folder

Open Command Prompt or PowerShell.

Navigate to the folder containing `Student.java`, `StudentService.java`, and `Main.java`.

Example:

```bash
cd D:\Projects\StudentManagementSystem
```

**Note:** Use the actual location of your project folder if it is different.

### Step 2: Compile the Java Files

Execute the following command:

```bash
javac Student.java StudentService.java Main.java
```

This command compiles all three Java source files and generates their corresponding `.class` files.

### Step 3: Run the Application

After successful compilation, execute:

```bash
java Main
```

The Student Management System will start in the command-line interface.

### Step 4: Use the Application

Follow the menu displayed on the screen.

You can select the available options to:

1. Add a student.
2. View all students.
3. Search for a student.
4. Update student details.
5. Delete a student.
6. Exit the application.

## 8. Concepts Implemented

This project demonstrates the following Java concepts:

- Classes and Objects
- Encapsulation
- Constructors
- Methods
- ArrayList
- Scanner Class
- Loops and Conditional Statements
- Exception Handling
- Basic Input Validation

## 9. Data Storage

This beginner-level version stores student records using an ArrayList.

**Important:** Student records are stored in memory. Therefore, the records are not permanently saved and will be lost when the application is closed.

## 10. Future Enhancements

- Integrate MySQL database using JDBC.
- Add permanent student record storage.
- Develop a graphical user interface.
- Add student login and authentication.
- Generate student reports.

## 11. Author

Developed as a beginner-friendly Java project to practice Core Java and Object-Oriented Programming concepts.

---

**Thank you for visiting the Student Management System repository!**
