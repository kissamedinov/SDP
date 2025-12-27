import java.util.List;
import java.util.Scanner;

public class StudentView {
    private final Scanner scanner = new Scanner(System.in);

    public int showMenuAndGetChoice() {
        System.out.println("Choose an option:");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. View Student");
        System.out.println("4. Update Student");
        System.out.println("5. View All Students");
        System.out.println("6. Exit");
        return scanner.nextInt();
    }

    public Student getStudentDetails() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        return new Student(id, name, age);
    }

    public int getStudentId() {
        System.out.print("Enter student ID: ");
        return scanner.nextInt();
    }

    public void displayStudent(Student student) {
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    public void displayAllStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            students.forEach(System.out::println);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}