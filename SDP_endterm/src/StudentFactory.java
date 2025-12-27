public class StudentFactory {
    public static Student createStudent(String type, int studentId, String name, int age) {
        return switch (type.toLowerCase()) {
            case "full-time" -> new FullTimeStudent(studentId, name, age);
            case "part-time" -> new PartTimeStudent(studentId, name, age);
            default -> throw new IllegalArgumentException("Invalid student type");
        };
    }
}
