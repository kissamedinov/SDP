public class ReportGenerator implements Observer {
    @Override
    public void update(Student student) {
        System.out.println("Generating report for: " + student.getName());
    }
}