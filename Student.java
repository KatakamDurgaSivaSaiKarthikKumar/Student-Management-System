/**
 * Student stores the details of one student.
 *
 * This class only holds data. It does not add, search, update, or delete records.
 * StudentService keeps many Student objects inside an ArrayList.
 */
public class Student {

    // private fields: other classes cannot change these variables directly.
    // They must use the getter and setter methods. This is encapsulation.
    private int studentId;
    private String name;
    private int age;
    private String department;
    private double marks;

    /**
     * Constructor: runs when we create a new Student object with "new Student(...)".
     * "this" means the current object. It separates the field from the parameter
     * when both have the same name.
     */
    public Student(int studentId, String name, int age, String department, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    // There is no setStudentId() method.
    // The update feature must keep the student ID unchanged.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Prints every detail of this one student.
     * View, search, and update use this method so the output format stays the same.
     */
    public void displayStudent() {
        System.out.println("--------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
        System.out.println("--------------------------------");
    }
}
