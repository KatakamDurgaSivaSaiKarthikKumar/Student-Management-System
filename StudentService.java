import java.util.ArrayList;

/**
 * StudentService manages the collection of students.
 *
 * Main.java reads the menu and user input.
 * This class performs the actual add, view, search, update, and delete work.
 */
public class StudentService {

    // ArrayList can grow and shrink. Each item in the list is one Student object.
    private ArrayList<Student> students;

    public StudentService() {
        students = new ArrayList<Student>();
    }

    /**
     * Adds a student only when the ID is not already present.
     * Returns true when the student is stored.
     * Returns false when the ID is a duplicate.
     */
    public boolean addStudent(Student student) {
        Student existingStudent = searchStudent(student.getStudentId());

        if (existingStudent != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    /**
     * Prints every student in the list.
     * If the list is empty, it prints a message instead of a blank screen.
     */
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students are registered.");
            return;
        }

        System.out.println();
        System.out.println("===== All Students =====");

        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            student.displayStudent();
        }
    }

    /**
     * Looks for a student by ID.
     * Returns the Student object when the ID matches.
     * Returns null when no student has that ID.
     *
     * Other methods call this method instead of writing the same loop again.
     */
    public Student searchStudent(int studentId) {
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);

            if (student.getStudentId() == studentId) {
                return student;
            }
        }

        return null;
    }

    /**
     * Updates name, age, department, and marks for the given ID.
     * The student ID itself is not changed.
     * Returns true when the student exists and the update is saved.
     * Returns false when the ID is not found.
     */
    public boolean updateStudent(int studentId, String name, int age, String department, double marks) {
        Student student = searchStudent(studentId);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setMarks(marks);
        return true;
    }

    /**
     * Removes the student with the given ID.
     * Returns true when a record is deleted.
     * Returns false when the ID is not found.
     *
     * searchStudent returns the same object that is stored in the list.
     * ArrayList.remove(student) deletes that object from the list.
     */
    public boolean deleteStudent(int studentId) {
        Student student = searchStudent(studentId);

        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }
}
