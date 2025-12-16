import java.util.ArrayList;
import java.util.List;

/**
 * TestDataGenerator
 * It uses the existing *DatabaseManager classes* to insert:
 *  - Departments
 *  - Students (undergrad, grad)
 *  - Faculty
 *  - Staff
 *  - Courses
 *  - Enrollments + Grades
 *  - Library books + one borrow
 *  - Payments
 *
 */
public class TestDataGenerator {

    private final StudentDatabaseManager studentDb;
    private final FacultyDatabaseManager facultyDb;
    private final StaffDatabaseManager staffDb;
    private final CourseDatabaseManager courseDb;
    private final EnrollmentDatabaseManager enrollmentDb;
    private final DepartmentDatabaseManager departmentDb;
    private final LibraryDatabaseManager libraryDb;
    private final PaymentDatabaseManager paymentDb;

    public TestDataGenerator(StudentDatabaseManager studentDb,
                             FacultyDatabaseManager facultyDb,
                             StaffDatabaseManager staffDb,
                             CourseDatabaseManager courseDb,
                             EnrollmentDatabaseManager enrollmentDb,
                             DepartmentDatabaseManager departmentDb,
                             LibraryDatabaseManager libraryDb,
                             PaymentDatabaseManager paymentDb) {
        this.studentDb = studentDb;
        this.facultyDb = facultyDb;
        this.staffDb = staffDb;
        this.courseDb = courseDb;
        this.enrollmentDb = enrollmentDb;
        this.departmentDb = departmentDb;
        this.libraryDb = libraryDb;
        this.paymentDb = paymentDb;
    }

    //High-level method to populate EVERYTHING.

    public void populateAllSampleData() {
        System.out.println("\n[TEST DATA] Populating sample data for viva/testing...\n");

        addDepartments();
        addFaculty();
        addStaff();
        addStudents();
        addCourses();
        addEnrollmentsAndGrades();
        addLibraryData();
        addPayments();

        System.out.println("\n[TEST DATA] Sample data inserted successfully.");
        System.out.println("You can now browse modules to demonstrate:");
        System.out.println(" - Student enrollment");
        System.out.println(" - Faculty teaching courses");
        System.out.println(" - Grade updates");
        System.out.println(" - Book issuing/returning");
        System.out.println(" - Fee payments");
        System.out.println(" - Searching and listing records");
    }

    // Departments

    private void addDepartments() {
        System.out.println("[TEST DATA] Adding departments...");

        departmentDb.addDepartment("Computer Science", "CS Building", 5_000_000);
        departmentDb.addDepartment("Business", "Business Block", 3_500_000);
        departmentDb.addDepartment("Humanities", "Main Block", 2_000_000);
    }

    // Faculty

    private void addFaculty() {
        System.out.println("[TEST DATA] Adding faculty...");

        facultyDb.addFaculty("F001", "Dr. Ali Khan", "ali.khan@uni.edu", "0300-1111111",
                "Computer Science", 180000, "Professor", "CS-101", "Artificial Intelligence");

        facultyDb.addFaculty("F002", "Ms. Sara Ahmed", "sara.ahmed@uni.edu", "0300-2222222",
                "Computer Science", 120000, "Assistant Professor", "CS-102", "Data Structures");

        facultyDb.addFaculty("F003", "Mr. John Smith", "john.smith@uni.edu", "0300-3333333",
                "Business", 130000, "Lecturer", "BUS-201", "Marketing");
    }

    //  Staff

    private void addStaff() {
        System.out.println("[TEST DATA] Adding staff...");

        staffDb.addStaff("S001", "Ayesha Admin", "ayesha.admin@uni.edu", "0300-4444444",
                "Registrar", 90000, "ADMIN");

        staffDb.addStaff("S002", "Bilal Tech", "bilal.tech@uni.edu", "0300-5555555",
                "Lab Technician", 70000, "TECHNICAL");
    }

    //  Students

    private void addStudents() {
        System.out.println("[TEST DATA] Adding students...");

        // Undergrad students
        Student u1 = new UndergraduateStudent(
                "STU001", "Fatima Iqbal", "fatima.iqbal@uni.edu", "0301-1111111",
                "BSCS", 2, "CARD-1001"
        );
        Student u2 = new UndergraduateStudent(
                "STU002", "Ahmed Raza", "ahmed.raza@uni.edu", "0301-2222222",
                "BSCS", 1, "CARD-1002"
        );

        // Graduate student
        Student g1 = new GraduateStudent(
                "STU003", "Zara Malik", "zara.malik@uni.edu", "0301-3333333",
                "MSCS", 1, "CARD-2001"
        );

        // Could also add a PhD student if you like
        Student p1 = new PhDStudent(
                "STU004", "Imran Ali", "imran.ali@uni.edu", "0301-4444444",
                "PhDCS", 1, "CARD-3001"
        );

        studentDb.addStudent(u1, "UNDERGRAD");
        studentDb.addStudent(u2, "UNDERGRAD");
        studentDb.addStudent(g1, "GRAD");
        studentDb.addStudent(p1, "PHD");
    }

    //  Courses

    private void addCourses() {
        System.out.println("[TEST DATA] Adding courses...");

        courseDb.addCourse("CS101", "Introduction to Programming", 3, 40,
                "UNDERGRAD", "Computer Science", "F002");

        courseDb.addCourse("CS201", "Data Structures", 3, 35,
                "UNDERGRAD", "Computer Science", "F002");

        courseDb.addCourse("CS501", "Advanced AI", 3, 20,
                "GRAD", "Computer Science", "F001");

        courseDb.addCourse("BUS101", "Principles of Marketing", 3, 45,
                "UNDERGRAD", "Business", "F003");
    }

    //  Enrollment + Grades

    private void addEnrollmentsAndGrades() {
        System.out.println("[TEST DATA] Adding enrollments + sample grades...");

        // Enroll Fatima in CS101, CS201, BUS101
        enrollmentDb.enrollStudent("STU001", "CS101", "Fall2025");
        enrollmentDb.enrollStudent("STU001", "CS201", "Fall2025");
        enrollmentDb.enrollStudent("STU001", "BUS101", "Fall2025");

        // Enroll Ahmed in CS101 only
        enrollmentDb.enrollStudent("STU002", "CS101", "Fall2025");

        // Enroll Zara (grad) in CS501
        enrollmentDb.enrollStudent("STU003", "CS501", "Fall2025");

        // Now assign a few grades manually by enrollment ID (you can adjust IDs in viva)
        // NOTE: We don't know the auto-generated IDs without querying.
        // For the sake of demo in viva, you can:
        //  - First call "View Student Enrollments" to see the IDs
        //  - Then use "Update Grade" option.
        // Here, we'll just show the call, but it's optional in seeding.
        // enrollmentDb.updateGrade(1, "A");
        // enrollmentDb.updateGrade(2, "B+");
    }

    // Library

    private void addLibraryData() {
        System.out.println("[TEST DATA] Adding library books and one borrow...");

        libraryDb.addBook("ISBN-001", "Clean Code", "Robert C. Martin");
        libraryDb.addBook("ISBN-002", "Introduction to Algorithms", "Cormen et al.");
        libraryDb.addBook("ISBN-003", "Design Patterns", "Gamma et al.");

        // Borrow one book for Fatima (STU001)
        libraryDb.borrowBook("ISBN-001", "STU001");
        // You can later demonstrate returning it from the Library Module menu.
    }

    // Payments

    private void addPayments() {
        System.out.println("[TEST DATA] Adding payments...");

        // Student fee payments
        paymentDb.addPayment("STU001", "STUDENT", 120000, "Tuition Fee - Fall 2025");
        paymentDb.addPayment("STU002", "STUDENT", 120000, "Tuition Fee - Fall 2025");
        paymentDb.addPayment("STU003", "STUDENT", 150000, "Tuition Fee - Fall 2025");

        // Faculty salaries
        paymentDb.addPayment("F001", "FACULTY", 180000, "Salary - October 2025");
        paymentDb.addPayment("F002", "FACULTY", 120000, "Salary - October 2025");
        paymentDb.addPayment("F003", "FACULTY", 130000, "Salary - October 2025");

        // Staff salaries
        paymentDb.addPayment("S001", "STAFF", 90000, "Salary - October 2025");
        paymentDb.addPayment("S002", "STAFF", 70000, "Salary - October 2025");
    }
}
