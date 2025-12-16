import java.util.List;
import java.util.Scanner;

/**
 * AdminModule
 * -----------
 * Admin-level overview: departments + quick reports.
 */

public class AdminModule {

    private final StudentDatabaseManager studentDb;
    private final FacultyDatabaseManager facultyDb;
    private final StaffDatabaseManager staffDb;
    private final DepartmentDatabaseManager departmentDb;
    private final Scanner scanner;

    public AdminModule(StudentDatabaseManager studentDb,
                       FacultyDatabaseManager facultyDb,
                       StaffDatabaseManager staffDb,
                       DepartmentDatabaseManager departmentDb,
                       Scanner scanner) {
        this.studentDb = studentDb;
        this.facultyDb = facultyDb;
        this.staffDb = staffDb;
        this.departmentDb = departmentDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== ADMIN MODULE ===");
            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. View Students (quick report)");
            System.out.println("4. View Faculty (quick report)");
            System.out.println("5. View Staff (quick report)");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addDepartment();
                case "2" -> departmentDb.listAllDepartments();
                case "3" -> listStudentsReport();
                case "4" -> facultyDb.listAllFaculty();
                case "5" -> staffDb.listAllStaff();
                case "6" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addDepartment() {
        System.out.println("\n[Add Department]");
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Building: ");
        String building = scanner.nextLine();

        System.out.print("Budget: ");
        double budget = Double.parseDouble(scanner.nextLine());

        departmentDb.addDepartment(name, building, budget);
    }

    private void listStudentsReport() {
        System.out.println("\n[Admin Student Report]");
        List<Student> students = studentDb.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.printf("%s | %s | %s | %s%n",
                    s.getId(), s.getName(), s.getProgram(), s.getEmail());
        }
    }
}
