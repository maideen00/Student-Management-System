
import java.util.ArrayList;

public class StudentManager implements StudentOperations {

    private ArrayList<Student> students;

    public StudentManager() {
        students = FileHandler.loadStudents();
    }

    @Override
    public void enrollStudent(Student student) {

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(student.getId())) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        FileHandler.saveStudents(students);

        System.out.println("Student enrolled successfully!");
    }

    @Override
    public void assignGrade(String id, double grade) {

        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100.");
            return;
        }

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {

                s.setGrade(grade);
                FileHandler.saveStudents(students);

                System.out.println("Grade updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    @Override
    public void searchStudent(String id) {

        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("\nStudent Found:");
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found!");
    }

    @Override
    public void generateReport() {

        System.out.println("\n----- STUDENT REPORT -----");

        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        System.out.printf("%-10s %-20s %-15s %s%n",
                "ID", "Name", "Department", "Grade");

        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("\nTotal Students: " + students.size());
    }
}
