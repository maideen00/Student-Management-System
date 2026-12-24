
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Assign Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        String id = sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        manager.enrollStudent(
                            new Student(id, name, dept, 0)
                        );
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        id = sc.nextLine();

                        System.out.print("Enter Grade: ");
                        double grade = Double.parseDouble(sc.nextLine());

                        manager.assignGrade(id, grade);
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        id = sc.nextLine();

                        manager.searchStudent(id);
                        break;

                    case 4:
                        manager.generateReport();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
