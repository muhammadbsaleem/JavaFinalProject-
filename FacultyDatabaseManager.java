import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * FacultyDatabaseManager
 * ----------------------
 * DB operations for faculty table.
 */
public class FacultyDatabaseManager {

    public FacultyDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS faculty (" +
                        " faculty_id   VARCHAR(20) PRIMARY KEY," +
                        " name         VARCHAR(100) NOT NULL," +
                        " email        VARCHAR(100) NOT NULL," +
                        " phone        VARCHAR(30)," +
                        " department   VARCHAR(100)," +
                        " salary       DOUBLE," +
                        " faculty_rank VARCHAR(50)," +   // e.g. Professor, Assistant Professor
                        " office_room  VARCHAR(50)," +
                        " research_area VARCHAR(200)" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] faculty table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create faculty table.");
            e.printStackTrace();
        }
    }

    public void addFaculty(String facultyId,
                           String name,
                           String email,
                           String phone,
                           String department,
                           double salary,
                           String facultyRank,
                           String officeRoom,
                           String researchArea) {

        String sql =
                "INSERT INTO faculty " +
                        "(faculty_id, name, email, phone, department, salary, faculty_rank, office_room, research_area) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, facultyId.trim());
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, department);
            ps.setDouble(6, salary);
            ps.setString(7, facultyRank);
            ps.setString(8, officeRoom);
            ps.setString(9, researchArea);

            ps.executeUpdate();
            System.out.println("[DB] Inserted faculty: " + facultyId);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert faculty.");
            e.printStackTrace();
        }
    }

    public void listAllFaculty() {
        String sql = "SELECT * FROM faculty ORDER BY department, name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Faculty ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                String id          = rs.getString("faculty_id");
                String name        = rs.getString("name");
                String email       = rs.getString("email");
                String dept        = rs.getString("department");
                double salary      = rs.getDouble("salary");
                String rank        = rs.getString("faculty_rank");
                String officeRoom  = rs.getString("office_room");

                System.out.printf("%s | %s | %s | %s | %s | %.2f | %s%n",
                        id, name, email, dept, rank, salary, officeRoom);
            }

            if (!found) {
                System.out.println("No faculty records found.");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list faculty.");
            e.printStackTrace();
        }
    }

    public void deleteFaculty(String facultyId) {
        String sql = "DELETE FROM faculty WHERE faculty_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, facultyId.trim());
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("[DB] Deleted faculty: " + facultyId);
            } else {
                System.out.println("[DB] No faculty found with id: " + facultyId);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not delete faculty.");
            e.printStackTrace();
        }
    }
}
