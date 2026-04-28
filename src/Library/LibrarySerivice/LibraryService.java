package Library.LibrarySerivice;

import Library.Model.*;
import Library.transaction.*;
import Library.Database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class LibraryService {

    public void addBook(Book b) {
        String sql = "INSERT INTO books(title, category, isbn, edition, year, price, available, publisher_id) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, b.getTitle());
            pstmt.setString(2, b.getCategory());
            pstmt.setString(3, b.getIsbn());
            pstmt.setInt(4, b.getEdition());
            pstmt.setInt(5, b.getYear());
            pstmt.setDouble(6, b.getPrice());
            pstmt.setInt(7, b.isAvailable() ? 1 : 0);
            pstmt.setInt(8, b.getPublisherId());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) { b.setBookId(rs.getInt(1)); }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBook(Book b) {
        String sql = "UPDATE books SET available = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, b.isAvailable() ? 1 : 0);
            pstmt.setInt(2, b.getBookId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addMember(Member m) {
        String sql = "INSERT INTO members(name, phone, email, address, membership_date, books_issued, fine) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, m.getName());
            pstmt.setString(2, m.getPhone());
            pstmt.setString(3, m.getEmail());
            pstmt.setString(4, m.getAddress());
            pstmt.setString(5, m.getMembershipDate());
            pstmt.setInt(6, m.getBooksIssued());
            pstmt.setDouble(7, m.getFine());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) { m.setId(rs.getInt(1)); }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMember(Member m) {
        String sql = "UPDATE members SET books_issued = ?, fine = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, m.getBooksIssued());
            pstmt.setDouble(2, m.getFine());
            pstmt.setInt(3, m.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addPublisher(Publisher p) {
        String sql = "INSERT INTO publishers(name, address, phone) VALUES(?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, p.getName());
            pstmt.setString(2, p.getAddress());
            pstmt.setString(3, p.getPhone());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) { p.setPublisherId(rs.getInt(1)); }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addAuthor(Author a) {
        String sql = "INSERT INTO authors(name, country, email) VALUES(?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, a.getName());
            pstmt.setString(2, a.getCountry());
            pstmt.setString(3, a.getEmail());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) { a.setAuthorId(rs.getInt(1)); }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addLibrarian(Librarian l) {
        String sql = "INSERT INTO librarians(name, phone, email, address, shift, salary) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, l.getName());
            pstmt.setString(2, l.getPhone());
            pstmt.setString(3, l.getEmail());
            pstmt.setString(4, l.getAddress());
            pstmt.setString(5, l.getShift());
            pstmt.setDouble(6, l.getSalary());
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) { l.setId(rs.getInt(1)); }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addIssue(Issue i) {
        String sql = "INSERT INTO issues(book_id, member_id, issue_date, due_date) VALUES(?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, i.getBookId());
            pstmt.setInt(2, i.getMemberId());
            pstmt.setString(3, i.getIssueDate());
            pstmt.setString(4, i.getDueDate());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addReturn(Return r) {
        String sql = "INSERT INTO returns(book_id, member_id, return_date, fine_amount) VALUES(?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, r.getBookId());
            pstmt.setInt(2, r.getMemberId());
            pstmt.setString(3, r.getReturnDate());
            pstmt.setDouble(4, r.getFineAmount());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Available Books ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("ID: " + rs.getInt("id") + " | Title: " + rs.getString("title") + 
                    " | Category: " + rs.getString("category") + " | ISBN: " + rs.getString("isbn") + 
                    " | Price: $" + rs.getDouble("price") + " | Available: " + (rs.getInt("available") == 1) +
                    " | PublisherID: " + rs.getInt("publisher_id"));
                
                if (rs.getInt("publisher_id") != 0) {
                    Publisher p = findPublisher(rs.getInt("publisher_id"));
                    if (p != null) {
                        System.out.println("    -> Publisher: " + p.getName() + " (ID=" + p.getPublisherId() + ")");
                    }
                }
            }
            if (!hasData) System.out.println("No books available!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showPublishers() {
        String sql = "SELECT * FROM publishers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Publishers ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("Publisher ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + 
                    " | Phone: " + rs.getString("phone") + " | Address: " + rs.getString("address"));
            }
            if (!hasData) System.out.println("No publishers registered!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showAuthors() {
        String sql = "SELECT * FROM authors";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Authors ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("Author ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + 
                    " | Country: " + rs.getString("country") + " | Email: " + rs.getString("email"));
            }
            if (!hasData) System.out.println("No authors registered!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showLibrarians() {
        String sql = "SELECT * FROM librarians";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Librarians ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("Librarian ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + 
                    " | Shift: " + rs.getString("shift") + " | Salary: $" + rs.getDouble("salary"));
            }
            if (!hasData) System.out.println("No librarians registered!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void showMembers() {
        String sql = "SELECT * FROM members";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Registered Members ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("ID: " + rs.getInt("id") + " | Name: " + rs.getString("name") + 
                    " | Phone: " + rs.getString("phone") + " | Membership Date: " + rs.getString("membership_date") +
                    " | Books Issued: " + rs.getInt("books_issued") + " | Fine: $" + rs.getDouble("fine"));
            }
            if (!hasData) System.out.println("No members registered!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void showIssues() {
        String sql = "SELECT * FROM issues";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Issued Books ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("Issue ID: " + rs.getInt("id") + " | Book ID: " + rs.getInt("book_id") + 
                    " | Member ID: " + rs.getInt("member_id") + " | Issue Date: " + rs.getString("issue_date") +
                    " | Due Date: " + rs.getString("due_date"));
            }
            if (!hasData) System.out.println("No issued books!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void showReturns() {
        String sql = "SELECT * FROM returns";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            boolean hasData = false;
            System.out.println("\n=== Returned Books ===");
            while (rs.next()) {
                hasData = true;
                System.out.println("Return ID: " + rs.getInt("id") + " | Book ID: " + rs.getInt("book_id") + 
                    " | Member ID: " + rs.getInt("member_id") + " | Return Date: " + rs.getString("return_date") +
                    " | Fine: $" + rs.getDouble("fine_amount"));
            }
            if (!hasData) System.out.println("No returned books!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Member findMember(int memberId) {
        String sql = "SELECT * FROM members WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memberId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Member m = new Member(
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("membership_date")
                    );
                    m.setId(rs.getInt("id"));
                    m.setBooksIssued(rs.getInt("books_issued"));
                    m.setFine(rs.getDouble("fine"));
                    return m;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public Book findBook(int bookId) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Book b = new Book(
                        rs.getString("title"),
                        rs.getString("category"),
                        rs.getInt("edition"),
                        rs.getInt("year"),
                        rs.getDouble("price"),
                        rs.getInt("publisher_id")
                    );
                    b.setBookId(rs.getInt("id"));
                    b.setIsbn(rs.getString("isbn"));
                    b.setAvailable(rs.getInt("available") == 1);
                    return b;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Publisher findPublisher(int pubId) {
        String sql = "SELECT * FROM publishers WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pubId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Publisher p = new Publisher(
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("phone")
                    );
                    p.setPublisherId(rs.getInt("id"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Author findAuthor(int authorId) {
        String sql = "SELECT * FROM authors WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, authorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Author a = new Author(
                        rs.getString("name"),
                        rs.getString("country"),
                        rs.getString("email")
                    );
                    a.setAuthorId(rs.getInt("id"));
                    return a;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Librarian findLibrarian(int librarianId) {
        String sql = "SELECT * FROM librarians WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, librarianId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Librarian l = new Librarian(
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("shift"),
                        rs.getDouble("salary")
                    );
                    l.setId(rs.getInt("id"));
                    return l;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ArrayList<Publisher> getPublishers() {
        ArrayList<Publisher> list = new ArrayList<>();
        String sql = "SELECT * FROM publishers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Publisher p = new Publisher(
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phone")
                );
                p.setPublisherId(rs.getInt("id"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ------- persistence helpers (no-op since using DB) -------
    public void loadData(String bookFile, String memberFile, String publisherFile) {
        // No longer needed, database is persistent
    }

    public void saveData(String bookFile, String memberFile, String publisherFile) {
        // No longer needed, database automatically saves changes
    }
}
