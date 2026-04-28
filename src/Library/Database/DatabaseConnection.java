package Library.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Create Books Table
            stmt.execute("CREATE TABLE IF NOT EXISTS books (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "title TEXT NOT NULL, " +
                         "category TEXT, " +
                         "isbn TEXT, " +
                         "edition INTEGER, " +
                         "year INTEGER, " +
                         "price REAL, " +
                         "available INTEGER, " +
                         "publisher_id INTEGER)");

            // Create Members Table
            stmt.execute("CREATE TABLE IF NOT EXISTS members (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "name TEXT NOT NULL, " +
                         "phone TEXT, " +
                         "email TEXT, " +
                         "address TEXT, " +
                         "membership_date TEXT, " +
                         "books_issued INTEGER, " +
                         "fine REAL)");

            // Create Publishers Table
            stmt.execute("CREATE TABLE IF NOT EXISTS publishers (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "name TEXT NOT NULL, " +
                         "address TEXT, " +
                         "phone TEXT)");

            // Create Authors Table
            stmt.execute("CREATE TABLE IF NOT EXISTS authors (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "name TEXT NOT NULL, " +
                         "country TEXT, " +
                         "email TEXT)");

            // Create Librarians Table
            stmt.execute("CREATE TABLE IF NOT EXISTS librarians (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "name TEXT NOT NULL, " +
                         "phone TEXT, " +
                         "email TEXT, " +
                         "address TEXT, " +
                         "shift TEXT, " +
                         "salary REAL)");

            // Create Issues Table
            stmt.execute("CREATE TABLE IF NOT EXISTS issues (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "book_id INTEGER, " +
                         "member_id INTEGER, " +
                         "issue_date TEXT, " +
                         "due_date TEXT)");

            // Create Returns Table
            stmt.execute("CREATE TABLE IF NOT EXISTS returns (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                         "book_id INTEGER, " +
                         "member_id INTEGER, " +
                         "return_date TEXT, " +
                         "fine_amount REAL)");

            System.out.println("Database connection successful and tables initialized.");
            
        } catch (SQLException e) {
            System.out.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
