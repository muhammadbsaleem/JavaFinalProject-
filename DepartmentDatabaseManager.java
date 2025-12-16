import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DepartmentDatabaseManager
 * -------------------------
 * Simple departments table, used by Admin module.
 */
public class DepartmentDatabaseManager {

    public DepartmentDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS departments (" +
                        " dept_id   INT AUTO_INCREMENT PRIMARY KEY," +
                        " name      VARCHAR(100) UNIQUE NOT NULL," +
                        " building  VARCHAR(100)," +
                        " budget    DOUBLE" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] departments table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create departments table.");
            e.printStackTrace();
        }
    }

    public void addDepartment(String name, String building, double budget) {
        String sql =
                "INSERT INTO departments (name, building, budget) " +
                        "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, building);
            ps.setDouble(3, budget);

            ps.executeUpdate();
            System.out.println("[DB] Added department: " + name);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert department.");
            e.printStackTrace();
        }
    }

    public void listAllDepartments() {
        String sql = "SELECT * FROM departments ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Departments ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.printf("%d | %s | %s | budget: %.2f%n",
                        rs.getInt("dept_id"),
                        rs.getString("name"),
                        rs.getString("building"),
                        rs.getDouble("budget"));
            }

            if (!found) {
                System.out.println("No departments found.");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list departments.");
            e.printStackTrace();
        }
    }
}
