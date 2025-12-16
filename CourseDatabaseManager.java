import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * CourseDatabaseManager
 * ---------------------
 * DB operations for courses.
 */
public class CourseDatabaseManager {

    public CourseDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS courses (" +
                        " course_code  VARCHAR(20) PRIMARY KEY," +
                        " title        VARCHAR(150) NOT NULL," +
                        " credit_hours INT," +
                        " capacity     INT," +
                        " course_type  VARCHAR(20)," +   // UNDERGRAD / GRAD / LAB
                        " department   VARCHAR(100)," +
                        " instructor_id VARCHAR(20)" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] courses table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create courses table.");
            e.printStackTrace();
        }
    }

    public void addCourse(String code,
                          String title,
                          int creditHours,
                          int capacity,
                          String type,
                          String department,
                          String instructorId) {

        String sql =
                "INSERT INTO courses " +
                        "(course_code, title, credit_hours, capacity, course_type, department, instructor_id) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, code.trim().toUpperCase());
            ps.setString(2, title);
            ps.setInt(3, creditHours);
            ps.setInt(4, capacity);
            ps.setString(5, type);
            ps.setString(6, department);
            ps.setString(7, (instructorId == null || instructorId.isBlank()) ? null : instructorId.trim());

            ps.executeUpdate();
            System.out.println("[DB] Inserted course: " + code);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert course.");
            e.printStackTrace();
        }
    }

    public void listAllCourses() {
        String sql = "SELECT * FROM courses ORDER BY department, course_code";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Courses ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.printf("%s | %s | %d CH | capacity %d | %s | %s | instructor: %s%n",
                        rs.getString("course_code"),
                        rs.getString("title"),
                        rs.getInt("credit_hours"),
                        rs.getInt("capacity"),
                        rs.getString("course_type"),
                        rs.getString("department"),
                        rs.getString("instructor_id"));
            }

            if (!found) {
                System.out.println("No courses found.");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list courses.");
            e.printStackTrace();
        }
    }

    public void deleteCourse(String code) {
        String sql = "DELETE FROM courses WHERE course_code = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, code.trim().toUpperCase());
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("[DB] Deleted course: " + code);
            } else {
                System.out.println("[DB] No course found with code: " + code);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not delete course.");
            e.printStackTrace();
        }
    }
}
