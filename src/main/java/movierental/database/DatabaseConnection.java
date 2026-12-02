package movierental.database;

import java.sql.*;

public class DatabaseConnection {
    public static void main(String[] args) {
        String user = "root"; // Local mySQL username
        String password = ""; // Local mySQL password
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/?user=root", user, password);
            System.out.println("Database connection successful.");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            if (conn != null) {
                try {
                conn.close();
                } 
                catch (SQLException se) {
                se.printStackTrace();;
                }
            }
            
        }
    }
}
