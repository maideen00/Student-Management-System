
public class Student {

    private String id;
    private String name;
    private String department;
    private double grade;

    public Student(String id, String name,
                   String department, double grade) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String toString() {
        return String.format("%-10s %-20s %-15s %.2f",
                id, name, department, grade);
    }
}
