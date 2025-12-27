import java.util.Scanner;

public class StudentController {
    private final StudentManager manager;
    private final StudentView view;
    public Scanner scanner = new Scanner(System.in);

    public StudentController(StudentManager manager, StudentView view) {
        this.manager = manager;
        this.view = view;
    }

    public void run() {
        while (true) {
            int choice = view.showMenuAndGetChoice();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> viewStudent();
                case 4 -> updateStudent();
                case 5 -> viewAllStudents();
                case 6 -> {
                    view.displayMessage("Exiting...");
                    System.exit(0);
                }
                default -> view.displayMessage("Invalid option. Please try again.");
            }
        }
    }

    private void addStudent() {
        Student student = view.getStudentDetails();
        manager.addStudent(student);
        view.displayMessage("Student added successfully.");
    }

    private void removeStudent() {
        int id = view.getStudentId();
        manager.removeStudent(id);
        view.displayMessage("Student removed successfully.");
    }

    private void viewStudent() {
        int id = view.getStudentId();
        Student student = manager.getStudent(id);
        view.displayStudent(student);
    }

    private void updateStudent() {
        int id = view.getStudentId();
        System.out.print("Enter new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new age: ");
        int age = scanner.nextInt();
        manager.updateStudent(id, name, age);
        view.displayMessage("Student updated successfully.");
    }

    private void viewAllStudents() {
        view.displayAllStudents(manager.getAllStudents());
    }
}