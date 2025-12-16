import java.util.Scanner;

/**
 * CourseEnrollmentModule
 * ----------------------
 * Module 2: Courses + Enrollment.
 */
public class CourseEnrollmentModule {

    private final CourseDatabaseManager courseDb;
    private final EnrollmentDatabaseManager enrollmentDb;
    private final Scanner scanner;

    public CourseEnrollmentModule(CourseDatabaseManager courseDb,
                                  EnrollmentDatabaseManager enrollmentDb,
                                  Scanner scanner) {
        this.courseDb = courseDb;
        this.enrollmentDb = enrollmentDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course & Enrollment Module ---");
            System.out.println("1. Add Course");
            System.out.println("2. List Courses");
            System.out.println("3. Delete Course");
            System.out.println("4. Enroll Student in Course");
            System.out.println("5. View Student Enrollments");
            System.out.println("6. View Student Courses (detailed JOIN)");
            System.out.println("7. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addCourse();
                case "2" -> courseDb.listAllCourses();
                case "3" -> deleteCourse();
                case "4" -> enrollStudent();
                case "5" -> listEnrollments();
                case "6" -> listCoursesWithDetails();
                case "7" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addCourse() {
        System.out.println("\n[Add New Course]");
        System.out.print("Course code: ");
        String code = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Credit hours: ");
        int ch = Integer.parseInt(scanner.nextLine());

        System.out.print("Capacity: ");
        int cap = Integer.parseInt(scanner.nextLine());

        System.out.print("Course type (UNDERGRAD / GRAD / LAB): ");
        String type = scanner.nextLine();

        System.out.print("Department: ");
        String department = scanner.nextLine();

        System.out.print("Instructor ID (optional): ");
        String instructorId = scanner.nextLine();
        if (instructorId.isBlank()) {
            instructorId = null;
        }

        courseDb.addCourse(code, title, ch, cap, type, department, instructorId);
    }

    private void deleteCourse() {
        System.out.print("Enter course code to delete: ");
        String code = scanner.nextLine();
        courseDb.deleteCourse(code);
    }

    private void enrollStudent() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Course code: ");
        String code = scanner.nextLine();

        System.out.print("Term (e.g., Fall2025): ");
        String term = scanner.nextLine();

        enrollmentDb.enrollStudent(studentId, code, term);
    }

    private void listEnrollments() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();
        enrollmentDb.listEnrollmentByStudent(studentId);
    }

    private void listCoursesWithDetails() {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine();
        enrollmentDb.listStudentCoursesWithDetails(studentId);
    }
}
