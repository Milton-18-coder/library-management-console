package Library.Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ViewDatabase {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            System.out.println("## Books");
            ResultSet rsBooks = stmt.executeQuery("SELECT * FROM books");
            while(rsBooks.next()) {
                System.out.println("- ID: " + rsBooks.getInt("id") + ", Title: " + rsBooks.getString("title") + 
                                   ", Category: " + rsBooks.getString("category") + 
                                   ", Price: $" + rsBooks.getDouble("price"));
            }

            System.out.println("\n## Members");
            ResultSet rsMembers = stmt.executeQuery("SELECT * FROM members");
            while(rsMembers.next()) {
                System.out.println("- ID: " + rsMembers.getInt("id") + ", Name: " + rsMembers.getString("name") + 
                                   ", Email: " + rsMembers.getString("email"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
