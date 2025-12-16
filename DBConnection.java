import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// DB Connection

public class DBConnection {

    // Change ONLY the password (and user/url if your setup is different)
    private static final String URL = "jdbc:mysql://localhost:3306/smart_university";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            // Load MySQL JDBC Driver once when the class is loaded
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found. Did you add the connector JAR?", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
