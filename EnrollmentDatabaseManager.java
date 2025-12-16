import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * EnrollmentDatabaseManager
 * -------------------------
 * Handles enrollment table + detailed JOIN.
 */
public class EnrollmentDatabaseManager {

    public EnrollmentDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS enrollment (" +
                        " enrollment_id INT AUTO_INCREMENT PRIMARY KEY," +
                        " student_id    VARCHAR(20) NOT NULL," +
                        " course_code   VARCHAR(20) NOT NULL," +
                        " term          VARCHAR(20)," +
                        " grade         VARCHAR(5)," +
                        " CONSTRAINT fk_enroll_student FOREIGN KEY (student_id) REFERENCES students(student_id)," +
                        " CONSTRAINT fk_enroll_course  FOREIGN KEY (course_code) REFERENCES courses(course_code)" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] enrollment table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create enrollment table.");
            e.printStackTrace();
        }
    }

    public void enrollStudent(String studentId, String courseCode, String term) {

        studentId = studentId.trim();
        courseCode = courseCode.trim().toUpperCase();
        term = term.trim();

        String sql =
                "INSERT INTO enrollment (student_id, course_code, term, grade) " +
                        "VALUES (?, ?, ?, NULL)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setString(2, courseCode);
            ps.setString(3, term);

            ps.executeUpdate();
            System.out.println("[DB] Enrolled " + studentId + " in " + courseCode + " (" + term + ")");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not enroll student.");
            e.printStackTrace();
        }
    }

    public void updateGrade(int enrollmentId, String grade) {

        grade = grade.trim().toUpperCase();

        String sql = "UPDATE enrollment SET grade = ? WHERE enrollment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, grade);
            ps.setInt(2, enrollmentId);

            ps.executeUpdate();
            System.out.println("[DB] Updated grade for enrollment " + enrollmentId);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not update grade.");
            e.printStackTrace();
        }
    }

    public void listEnrollmentByStudent(String studentId) {

        studentId = studentId.trim();
        String sql = "SELECT * FROM enrollment WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- Enrollments for student " + studentId + " ---");
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.printf("ID %d | course %s | term %s | grade %s%n",
                            rs.getInt("enrollment_id"),
                            rs.getString("course_code"),
                            rs.getString("term"),
                            rs.getString("grade"));
                }

                if (!found) {
                    System.out.println("No enrollments found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list enrollments.");
            e.printStackTrace();
        }
    }

    public void listStudentCoursesWithDetails(String studentId) {

        studentId = studentId.trim();

        String sql =
                "SELECT e.enrollment_id, e.term, e.grade, " +
                        "       c.course_code, c.title, c.credit_hours " +
                        "FROM enrollment e " +
                        "JOIN courses c ON e.course_code = c.course_code " +
                        "WHERE e.student_id = ? " +
                        "ORDER BY e.term, c.course_code";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- Detailed courses for student " + studentId + " ---");
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.printf(
                            "EnrollID %d | %s - %s (%d CH) | Term: %s | Grade: %s%n",
                            rs.getInt("enrollment_id"),
                            rs.getString("course_code"),
                            rs.getString("title"),
                            rs.getInt("credit_hours"),
                            rs.getString("term"),
                            rs.getString("grade")
                    );
                }

                if (!found) {
                    System.out.println("No enrollments found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list detailed enrollments.");
            e.printStackTrace();
        }
    }
}
