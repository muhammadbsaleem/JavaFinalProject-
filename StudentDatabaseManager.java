import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDatabaseManager
 * ----------------------
 * Handles all DB operations for the "students" table.
 */
public class StudentDatabaseManager {

    public StudentDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS students (" +
                        " student_id   VARCHAR(20) PRIMARY KEY," +
                        " name         VARCHAR(100) NOT NULL," +
                        " email        VARCHAR(100) NOT NULL," +
                        " phone        VARCHAR(30)," +
                        " program      VARCHAR(100)," +
                        " year_level   INT," +
                        " card_number  VARCHAR(50)," +
                        " level        VARCHAR(20)," +   // UNDERGRAD / GRAD / PHD
                        " gpa          DOUBLE" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] students table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create students table.");
            e.printStackTrace();
        }
    }

    public void addStudent(Student student, String level) {
        String sql =
                "INSERT INTO students " +
                        "(student_id, name, email, phone, program, year_level, card_number, level, gpa) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getId().trim());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getProgram());
            ps.setInt(6, student.getYearLevel());
            ps.setString(7, student.getIdCard().getCardNumber());
            ps.setString(8, level.toUpperCase());
            ps.setDouble(9, student.getGpa());

            ps.executeUpdate();
            System.out.println("[DB] Inserted student: " + student.getId());

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert student.");
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch students.");
            e.printStackTrace();
        }
        return students;
    }

    public Student getStudentById(String id) {
        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not fetch student id=" + id);
            e.printStackTrace();
        }
        return null;
    }

    public void updateStudent(Student student, String level) {
        String sql =
                "UPDATE students SET " +
                        " name = ?," +
                        " email = ?," +
                        " phone = ?," +
                        " program = ?," +
                        " year_level = ?," +
                        " card_number = ?," +
                        " level = ?," +
                        " gpa = ? " +
                        "WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getProgram());
            ps.setInt(5, student.getYearLevel());
            ps.setString(6, student.getIdCard().getCardNumber());
            ps.setString(7, level.toUpperCase());
            ps.setDouble(8, student.getGpa());
            ps.setString(9, student.getId().trim());

            ps.executeUpdate();
            System.out.println("[DB] Updated student: " + student.getId());

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not update student.");
            e.printStackTrace();
        }
    }

    public void deleteStudent(String id) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id.trim());
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("[DB] Deleted student: " + id);
            } else {
                System.out.println("[DB] No student found with ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not delete student id=" + id);
            e.printStackTrace();
        }
    }

    public List<Student> searchStudentsByName(String pattern) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + pattern + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    students.add(mapRowToStudent(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not search students.");
            e.printStackTrace();
        }
        return students;
    }

    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        String id      = rs.getString("student_id");
        String name    = rs.getString("name");
        String email   = rs.getString("email");
        String phone   = rs.getString("phone");
        String program = rs.getString("program");
        int yearLevel  = rs.getInt("year_level");
        String cardNum = rs.getString("card_number");
        String level   = rs.getString("level");

        if ("GRAD".equalsIgnoreCase(level)) {
            return new GraduateStudent(id, name, email, phone, program, yearLevel, cardNum);
        } else if ("PHD".equalsIgnoreCase(level)) {
            return new PhDStudent(id, name, email, phone, program, yearLevel, cardNum);
        } else {
            return new UndergraduateStudent(id, name, email, phone, program, yearLevel, cardNum);
        }
    }
}
