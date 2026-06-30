package nilaimahasiswa;

import java.sql.*;
import nilaimahasiswa.config.DBConnection;

public class DBCheck {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connection successful: " + (conn != null));
            if (conn != null) {
                DatabaseMetaData meta = conn.getMetaData();
                ResultSet tables = meta.getTables(null, null, "%", new String[] { "TABLE" });
                System.out.println("Tables in database:");
                while (tables.next()) {
                    System.out.println(" - " + tables.getString("TABLE_NAME"));
                }
                
                System.out.println("\nChecking 'users' table content:");
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM users");
                int userCount = 0;
                while (rs.next()) {
                    userCount++;
                    System.out.println("User: ID=" + rs.getInt("id") + ", Username=" + rs.getString("username") + ", Role=" + rs.getString("role") + ", Password=" + rs.getString("password"));
                }
                System.out.println("Total users: " + userCount);
                if (userCount == 0) {
                    System.out.println("No users found! Inserting a default admin user...");
                    int rows = stmt.executeUpdate("INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')");
                    System.out.println("Inserted default admin user: " + (rows > 0));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
