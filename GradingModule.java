import java.util.Scanner;

/**
 * GradingModule
 * -------------
 * Module 3: grading per enrollment.
 */
public class GradingModule {

    private final EnrollmentDatabaseManager enrollmentDb;
    private final Scanner scanner;

    public GradingModule(EnrollmentDatabaseManager enrollmentDb, Scanner scanner) {
        this.enrollmentDb = enrollmentDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Grading Module ---");
            System.out.println("1. View Enrollments for Student");
            System.out.println("2. Update Grade for Enrollment");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> viewEnrollments();
                case "2" -> updateGrade();
                case "3" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void viewEnrollments() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();
        enrollmentDb.listStudentCoursesWithDetails(studentId);
    }

    private void updateGrade() {
        System.out.print("Enrollment ID: ");
        int enrollmentId = Integer.parseInt(scanner.nextLine());

        System.out.print("New grade (e.g. A, B+, C): ");
        String grade = scanner.nextLine();

        enrollmentDb.updateGrade(enrollmentId, grade);
    }
}
