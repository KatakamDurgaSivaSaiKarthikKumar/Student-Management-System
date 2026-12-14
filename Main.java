import java.util.Scanner;

/**
 * Main is the starting point of the program.
 *
 * It shows the menu, reads input, checks that the input is valid,
 * and calls StudentService to work with student records.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService service = new StudentService();
        boolean running = true;

        System.out.println("===== Student Management System =====");

        while (running) {
            displayMenu();
            int choice = readMenuChoice(scanner);

            if (choice == 1) {
                handleAddStudent(scanner, service);
            } else if (choice == 2) {
                service.viewStudents();
            } else if (choice == 3) {
                handleSearchStudent(scanner, service);
            } else if (choice == 4) {
                handleUpdateStudent(scanner, service);
            } else if (choice == 5) {
                handleDeleteStudent(scanner, service);
            } else if (choice == 6) {
                running = false;
                System.out.println("Thank you for using the Student Management System.");
                System.out.println("Application closed.");
            } else {
                System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }

        scanner.close();
    }

    /**
     * Prints the menu. The loop in main() calls this method again after every operation.
     */
    private static void displayMenu() {
        System.out.println();
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    /**
     * Reads the menu choice.
     * If the user types text instead of a number, this method returns -1.
     * main() then prints "Invalid choice" and shows the menu again.
     * The program does not crash.
     */
    private static int readMenuChoice(Scanner scanner) {
        System.out.print("Enter your choice: ");
        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return -1;
        }
    }

    private static void handleAddStudent(Scanner scanner, StudentService service) {
        int studentId = readPositiveInt(scanner, "Enter student ID: ");

        // Check the ID before asking for the remaining details.
        if (service.searchStudent(studentId) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        String name = readNonEmptyText(scanner, "Enter name: ");
        int age = readPositiveInt(scanner, "Enter age: ");
        String department = readNonEmptyText(scanner, "Enter department: ");
        double marks = readMarks(scanner);

        Student student = new Student(studentId, name, age, department, marks);
        boolean added = service.addStudent(student);

        if (added) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with this ID already exists.");
        }
    }

    private static void handleSearchStudent(Scanner scanner, StudentService service) {
        int studentId = readPositiveInt(scanner, "Enter student ID to search: ");
        Student student = service.searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found:");
            student.displayStudent();
        }
    }

    private static void handleUpdateStudent(Scanner scanner, StudentService service) {
        int studentId = readPositiveInt(scanner, "Enter student ID to update: ");
        Student student = service.searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current details:");
        student.displayStudent();
        System.out.println("Enter the new details. Student ID will not change.");

        String name = readNonEmptyText(scanner, "Enter new name: ");
        int age = readPositiveInt(scanner, "Enter new age: ");
        String department = readNonEmptyText(scanner, "Enter new department: ");
        double marks = readMarks(scanner);

        boolean updated = service.updateStudent(studentId, name, age, department, marks);

        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void handleDeleteStudent(Scanner scanner, StudentService service) {
        int studentId = readPositiveInt(scanner, "Enter student ID to delete: ");
        Student student = service.searchStudent(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student found:");
        student.displayStudent();
        System.out.print("Delete this student? Type Y to confirm, or N to cancel: ");
        String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("Y")) {
            boolean deleted = service.deleteStudent(studentId);

            if (deleted) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    /**
     * Keeps asking until the user enters a whole number greater than 0.
     * Used for student ID and age.
     */
    private static int readPositiveInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);

                if (value <= 0) {
                    System.out.println("Please enter a positive number.");
                } else {
                    return value;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /**
     * Keeps asking until the user enters text that is not blank.
     * trim() removes spaces at the start and end, so a line of only spaces is rejected.
     */
    private static String readNonEmptyText(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("This field cannot be empty.");
            } else {
                return input;
            }
        }
    }

    /**
     * Keeps asking until the user enters a number from 0 to 100, including 0 and 100.
     */
    private static double readMarks(Scanner scanner) {
        while (true) {
            System.out.print("Enter marks (0 to 100): ");
            String input = scanner.nextLine().trim();

            try {
                double marks = Double.parseDouble(input);

                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                } else {
                    return marks;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
