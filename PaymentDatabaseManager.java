import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * PaymentDatabaseManager
 * ----------------------
 * Finance: tuition, fees, salaries, etc.
 */
public class PaymentDatabaseManager {

    public PaymentDatabaseManager() {
        createTableIfNotExists();
    }

    private void createTableIfNotExists() {
        String sql =
                "CREATE TABLE IF NOT EXISTS payments (" +
                        " payment_id   INT AUTO_INCREMENT PRIMARY KEY," +
                        " person_id    VARCHAR(20) NOT NULL," +
                        " person_role  VARCHAR(20)," +  // STUDENT / FACULTY / STAFF
                        " amount       DOUBLE NOT NULL," +
                        " description  VARCHAR(255)," +
                        " payment_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("[DB] payments table ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create payments table.");
            e.printStackTrace();
        }
    }

    public void addPayment(String personId, String role, double amount, String description) {
        String sql =
                "INSERT INTO payments (person_id, person_role, amount, description) " +
                        "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, personId.trim());
            ps.setString(2, role.toUpperCase());
            ps.setDouble(3, amount);
            ps.setString(4, description);

            ps.executeUpdate();
            System.out.println("[DB] Added payment for " + personId);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not add payment.");
            e.printStackTrace();
        }
    }

    public void listPaymentsForPerson(String personId) {
        String sql = "SELECT * FROM payments WHERE person_id = ? ORDER BY payment_date DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, personId.trim());

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- Payments for " + personId + " ---");
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    System.out.printf("ID %d | %.2f | %s | %s (%s)%n",
                            rs.getInt("payment_id"),
                            rs.getDouble("amount"),
                            rs.getString("description"),
                            rs.getTimestamp("payment_date").toString(),
                            rs.getString("person_role"));
                }

                if (!found) {
                    System.out.println("No payments found for this person.");
                }
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list payments.");
            e.printStackTrace();
        }
    }
}
