import java.util.List;
import java.util.Scanner;

/**
 * RegistrationModule
 * ------------------
 * Module 1: register Students, Faculty, Staff.
 */
public class RegistrationModule {

    private final StudentDatabaseManager studentDb;
    private final FacultyDatabaseManager facultyDb;
    private final StaffDatabaseManager staffDb;
    private final Scanner scanner;

    public RegistrationModule(StudentDatabaseManager studentDb,
                              FacultyDatabaseManager facultyDb,
                              StaffDatabaseManager staffDb,
                              Scanner scanner) {
        this.studentDb = studentDb;
        this.facultyDb = facultyDb;
        this.staffDb = staffDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Registration Module ---");
            System.out.println("1. Register Student");
            System.out.println("2. Register Faculty");
            System.out.println("3. Register Staff");
            System.out.println("4. List Students");
            System.out.println("5. List Faculty");
            System.out.println("6. List Staff");
            System.out.println("7. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> registerStudent();
                case "2" -> registerFaculty();
                case "3" -> registerStaff();
                case "4" -> listStudents();
                case "5" -> facultyDb.listAllFaculty();
                case "6" -> staffDb.listAllStaff();
                case "7" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void registerStudent() {
        System.out.println("\n[Register New Student]");
        System.out.print("Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Program (e.g. BSCS): ");
        String program = scanner.nextLine();

        System.out.print("Year level (1-4): ");
        int yearLevel = Integer.parseInt(scanner.nextLine());

        System.out.print("Card number: ");
        String cardNum = scanner.nextLine();

        System.out.print("Level (UNDERGRAD / GRAD / PHD): ");
        String level = scanner.nextLine();

        Student student = new UndergraduateStudent(id, name, email, phone, program, yearLevel, cardNum);
        studentDb.addStudent(student, level);
    }

    private void listStudents() {
        System.out.println("\n[All Students]");
        List<Student> students = studentDb.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.printf("%s | %s | %s | %s%n",
                    s.getId(), s.getName(), s.getEmail(), s.getProgram());
        }
    }

    private void registerFaculty() {
        System.out.println("\n[Register New Faculty]");
        System.out.print("Faculty ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Department: ");
        String department = scanner.nextLine();

        System.out.print("Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());

        System.out.print("Rank (Professor / Assistant Professor / Lecturer): ");
        String rank = scanner.nextLine();

        System.out.print("Office room: ");
        String office = scanner.nextLine();

        System.out.print("Research area: ");
        String researchArea = scanner.nextLine();

        facultyDb.addFaculty(id, name, email, phone, department, salary, rank, office, researchArea);
    }

    private void registerStaff() {
        System.out.println("\n[Register New Staff]");
        System.out.print("Staff ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Position: ");
        String position = scanner.nextLine();

        System.out.print("Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());

        System.out.print("Staff Type (ADMIN / TECHNICAL / OTHER): ");
        String staffType = scanner.nextLine();

        staffDb.addStaff(id, name, email, phone, position, salary, staffType);
    }
}
