package Library.Database;

import Library.Model.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MigrationTool {
    public static void migrateData() {
        System.out.println("Starting data migration...");
        try (Connection conn = DatabaseConnection.getConnection()) {
            
            Book[] books = Book.loadAllFromFile("books.txt");
            String sqlBook = "INSERT OR IGNORE INTO books(id, title, category, isbn, edition, year, price, available, publisher_id) VALUES(?,?,?,?,?,?,?,?,?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlBook)) {
                for (Book b : books) {
                    if (b == null) continue;
                    pstmt.setInt(1, b.getBookId());
                    pstmt.setString(2, b.getTitle());
                    pstmt.setString(3, b.getCategory());
                    pstmt.setString(4, b.getIsbn());
                    pstmt.setInt(5, b.getEdition());
                    pstmt.setInt(6, b.getYear());
                    pstmt.setDouble(7, b.getPrice());
                    pstmt.setInt(8, b.isAvailable() ? 1 : 0);
                    pstmt.setInt(9, b.getPublisherId());
                    pstmt.executeUpdate();
                }
            }

            Member[] members = Member.loadAllFromFile("members.txt");
            String sqlMember = "INSERT OR IGNORE INTO members(id, name, phone, email, address, membership_date, books_issued, fine) VALUES(?,?,?,?,?,?,?,?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlMember)) {
                for (Member m : members) {
                    if (m == null) continue;
                    pstmt.setInt(1, m.getId());
                    pstmt.setString(2, m.getName());
                    pstmt.setString(3, m.getPhone());
                    pstmt.setString(4, m.getEmail());
                    pstmt.setString(5, m.getAddress());
                    pstmt.setString(6, m.getMembershipDate());
                    pstmt.setInt(7, m.getBooksIssued());
                    pstmt.setDouble(8, m.getFine());
                    pstmt.executeUpdate();
                }
            }

            Publisher[] pubs = Publisher.loadAllFromFile("publishers.txt");
            String sqlPub = "INSERT OR IGNORE INTO publishers(id, name, address, phone) VALUES(?,?,?,?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlPub)) {
                for (Publisher p : pubs) {
                    if (p == null) continue;
                    pstmt.setInt(1, p.getPublisherId());
                    pstmt.setString(2, p.getName());
                    pstmt.setString(3, p.getAddress());
                    pstmt.setString(4, p.getPhone());
                    pstmt.executeUpdate();
                }
            }

            System.out.println("Migration complete!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        DatabaseConnection.initializeDatabase();
        migrateData();
    }
}
