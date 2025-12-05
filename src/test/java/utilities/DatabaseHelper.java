package utilities;

import java.sql.*;

public class DatabaseHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";
    private static final String PASSWORD = "password";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static String getProductNameFromDB() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM products LIMIT 1")) {
            
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (SQLException e) {
            System.out.println(" Database error: " + e.getMessage());
        }
        return "Sauce Labs Backpack"; // Default value
    }
    
    public static void saveTestResult(String testName, String status) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                 "INSERT INTO test_results (test_name, status, execution_time) VALUES (?, ?, NOW())")) {
            
            pstmt.setString(1, testName);
            pstmt.setString(2, status);
            pstmt.executeUpdate();
            System.out.println(" Test result saved to database: " + testName);
            
        } catch (SQLException e) {
            System.out.println(" Could not save test result: " + e.getMessage());
        }
    }
}