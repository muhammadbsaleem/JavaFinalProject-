import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * StaffDatabaseManager
 * --------------------
 * DB operations for non-teaching staff.
 */
public class StaffDatabaseManager {

    public StaffDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS staff (" +
                        " staff_id   VARCHAR(20) PRIMARY KEY," +
                        " name       VARCHAR(100) NOT NULL," +
                        " email      VARCHAR(100) NOT NULL," +
                        " phone      VARCHAR(30)," +
                        " position   VARCHAR(100)," +
                        " salary     DOUBLE," +
                        " staff_type VARCHAR(50)" +   // ADMIN / TECHNICAL / OTHER
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] staff table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create staff table.");
            e.printStackTrace();
        }
    }

    public void addStaff(String id,
                         String name,
                         String email,
                         String phone,
                         String position,
                         double salary,
                         String staffType) {

        String sql =
                "INSERT INTO staff (staff_id, name, email, phone, position, salary, staff_type) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id.trim());
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, position);
            ps.setDouble(6, salary);
            ps.setString(7, staffType);

            ps.executeUpdate();
            System.out.println("[DB] Inserted staff: " + id);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert staff.");
            e.printStackTrace();
        }
    }

    public void listAllStaff() {
        String sql = "SELECT * FROM staff ORDER BY staff_type, name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Staff ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                String id       = rs.getString("staff_id");
                String name     = rs.getString("name");
                String email    = rs.getString("email");
                String type     = rs.getString("staff_type");
                String position = rs.getString("position");
                double salary   = rs.getDouble("salary");

                System.out.printf("%s | %s | %s | %s | %s | %.2f%n",
                        id, name, email, type, position, salary);
            }

            if (!found) {
                System.out.println("No staff records found.");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list staff.");
            e.printStackTrace();
        }
    }

    public void deleteStaff(String id) {
        String sql = "DELETE FROM staff WHERE staff_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id.trim());
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("[DB] Deleted staff: " + id);
            } else {
                System.out.println("[DB] No staff found with id: " + id);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not delete staff.");
            e.printStackTrace();
        }
    }
}
