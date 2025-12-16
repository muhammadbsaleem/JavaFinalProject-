import java.util.Scanner;

/**
 * Main
 * ----
 * Entry point of the Smart University Management System.
 * Console-based only, as required by the project.
 *
 * NOW includes:
 *  - Option 0: Populate Sample Data (for viva/testing)
 *    which uses TestDataGenerator to insert demo records.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create DB managers (tables are auto-created in constructors)
        StudentDatabaseManager studentDb = new StudentDatabaseManager();
        FacultyDatabaseManager facultyDb = new FacultyDatabaseManager();
        StaffDatabaseManager staffDb = new StaffDatabaseManager();
        CourseDatabaseManager courseDb = new CourseDatabaseManager();
        EnrollmentDatabaseManager enrollmentDb = new EnrollmentDatabaseManager();
        DepartmentDatabaseManager departmentDb = new DepartmentDatabaseManager();
        LibraryDatabaseManager libraryDb = new LibraryDatabaseManager();
        PaymentDatabaseManager paymentDb = new PaymentDatabaseManager();

        // Create modules
        RegistrationModule registrationModule =
                new RegistrationModule(studentDb, facultyDb, staffDb, scanner);

        CourseEnrollmentModule courseEnrollmentModule =
                new CourseEnrollmentModule(courseDb, enrollmentDb, scanner);

        GradingModule gradingModule =
                new GradingModule(enrollmentDb, scanner);

        LibraryModule libraryModule =
                new LibraryModule(libraryDb, scanner);

        FinanceModule financeModule =
                new FinanceModule(paymentDb, scanner);

        AdminModule adminModule =
                new AdminModule(studentDb, facultyDb, staffDb, departmentDb, scanner);

        // Test data generator (for viva/demo)
        TestDataGenerator testDataGenerator =
                new TestDataGenerator(studentDb, facultyDb, staffDb, courseDb,
                        enrollmentDb, departmentDb, libraryDb, paymentDb);

        boolean running = true;

        while (running) {
            System.out.println("\n========== SMART UNIVERSITY MANAGEMENT SYSTEM ==========");
            System.out.println("0. Populate Sample Data");
            System.out.println("1. Registration Module");
            System.out.println("2. Course & Enrollment Module");
            System.out.println("3. Grading Module");
            System.out.println("4. Library Module");
            System.out.println("5. Finance Module");
            System.out.println("6. Admin Module");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0" -> testDataGenerator.populateAllSampleData();
                case "1" -> registrationModule.showMenu();
                case "2" -> courseEnrollmentModule.showMenu();
                case "3" -> gradingModule.showMenu();
                case "4" -> libraryModule.showMenu();
                case "5" -> financeModule.showMenu();
                case "6" -> adminModule.showMenu();
                case "7" -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default -> System.out.println("Invalid choice, please try again.");
            }
        }

        scanner.close();
    }
}
