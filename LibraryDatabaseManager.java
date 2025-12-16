import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * LibraryDatabaseManager
 * ----------------------
 * Manages books + borrow/return logs.
 */
public class LibraryDatabaseManager {

    public LibraryDatabaseManager() {
        createTablesIfNotExist();
    }

    private void createTablesIfNotExist() {
        String booksSql =
                "CREATE TABLE IF NOT EXISTS library_books (" +
                        " isbn        VARCHAR(20) PRIMARY KEY," +
                        " title       VARCHAR(150) NOT NULL," +
                        " author      VARCHAR(100)," +
                        " is_borrowed BOOLEAN DEFAULT FALSE," +
                        " borrowed_by VARCHAR(20)" +
                        ")";

        String txSql =
                "CREATE TABLE IF NOT EXISTS library_transactions (" +
                        " transaction_id INT AUTO_INCREMENT PRIMARY KEY," +
                        " isbn           VARCHAR(20) NOT NULL," +
                        " borrower_id    VARCHAR(20) NOT NULL," +
                        " borrow_date    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP," +
                        " return_date    DATETIME NULL," +
                        " CONSTRAINT fk_tx_book FOREIGN KEY (isbn) REFERENCES library_books(isbn)" +
                        ")";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(booksSql);
            stmt.executeUpdate(txSql);
            System.out.println("[DB] library_books & library_transactions tables ready.");

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not create library tables.");
            e.printStackTrace();
        }
    }

    public void addBook(String isbn, String title, String author) {
        String sql =
                "INSERT INTO library_books (isbn, title, author, is_borrowed, borrowed_by) " +
                        "VALUES (?, ?, ?, FALSE, NULL)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, isbn.trim().toUpperCase());
            ps.setString(2, title);
            ps.setString(3, author);

            ps.executeUpdate();
            System.out.println("[DB] Inserted book: " + isbn);

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not insert book.");
            e.printStackTrace();
        }
    }

    public void listAllBooks() {
        String sql = "SELECT * FROM library_books ORDER BY title";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Library Books ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.printf("%s | %s | %s | borrowed: %s by %s%n",
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getBoolean("is_borrowed") ? "YES" : "NO",
                        rs.getString("borrowed_by"));
            }

            if (!found) {
                System.out.println("No books found in the library.");
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not list books.");
            e.printStackTrace();
        }
    }

    public void borrowBook(String isbn, String borrowerId) {
        String updateBook =
                "UPDATE library_books " +
                        "SET is_borrowed = TRUE, borrowed_by = ? " +
                        "WHERE isbn = ? AND is_borrowed = FALSE";

        String insertTx =
                "INSERT INTO library_transactions (isbn, borrower_id) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psBook = conn.prepareStatement(updateBook);
                 PreparedStatement psTx = conn.prepareStatement(insertTx)) {

                psBook.setString(1, borrowerId.trim());
                psBook.setString(2, isbn.trim().toUpperCase());

                int updated = psBook.executeUpdate();
                if (updated == 0) {
                    System.out.println("[DB] Book already borrowed or not found.");
                    conn.rollback();
                    return;
                }

                psTx.setString(1, isbn.trim().toUpperCase());
                psTx.setString(2, borrowerId.trim());
                psTx.executeUpdate();

                conn.commit();
                System.out.println("[DB] Book borrowed: " + isbn + " by " + borrowerId);

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not borrow book.");
            e.printStackTrace();
        }
    }

    public void returnBook(String isbn, String borrowerId) {
        String updateBook =
                "UPDATE library_books " +
                        "SET is_borrowed = FALSE, borrowed_by = NULL " +
                        "WHERE isbn = ? AND borrowed_by = ?";

        String updateTx =
                "UPDATE library_transactions " +
                        "SET return_date = CURRENT_TIMESTAMP " +
                        "WHERE isbn = ? AND borrower_id = ? AND return_date IS NULL";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psBook = conn.prepareStatement(updateBook);
                 PreparedStatement psTx = conn.prepareStatement(updateTx)) {

                psBook.setString(1, isbn.trim().toUpperCase());
                psBook.setString(2, borrowerId.trim());
                int updated = psBook.executeUpdate();
                if (updated == 0) {
                    System.out.println("[DB] No matching active loan found.");
                    conn.rollback();
                    return;
                }

                psTx.setString(1, isbn.trim().toUpperCase());
                psTx.setString(2, borrowerId.trim());
                psTx.executeUpdate();

                conn.commit();
                System.out.println("[DB] Book returned: " + isbn);

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("[DB ERROR] Could not return book.");
            e.printStackTrace();
        }
    }
}
