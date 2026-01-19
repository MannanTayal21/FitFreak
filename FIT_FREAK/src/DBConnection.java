import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the MySQL database
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/gym_db", // DB name
                    "root",                               // Default username in XAMPP
                    ""                                    // Default password is empty in XAMPP
            );

            System.out.println("✅ Connected to gym_db successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Connection failed: " + e.getMessage());
        }

        return conn;
    }

    public static void main(String[] args) {
        getConnection();  // Run this to test the connection
    }
}
