
public interface StudentOperations {

    void enrollStudent(Student student);

    void assignGrade(String id, double grade);

    void searchStudent(String id);

    void generateReport();
}
