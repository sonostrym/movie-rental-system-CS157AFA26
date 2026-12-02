package movierental.database;

import java.sql.*;

import com.mysql.cj.x.protobuf.MysqlxPrepare.Prepare;

public class DatabaseConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/rental_system";
        String user = "root"; // Local mySQL username
        String password = ""; // Local mySQL password
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Database connection successful.");

            // Test statement
            insertCustomer(conn, "John", "Smith", "johnsmith@gmail.com", "(555)-555-5555");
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

    // Insertion Functions

    // Insert Customer
    public static int insertCustomer(Connection conn, String firstName, String lastName, String email, String phoneNumber) {
        String query = "INSERT INTO Customers (first_name, last_name, email, phone_number) VALUES (?, ?, ?, ?);";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, firstName);
            pstmt.setString(2, lastName);
            pstmt.setString(3, email);
            pstmt.setString(4, phoneNumber);
            
            pstmt.executeUpdate();
            System.out.printf("Successfully added customer %s %s.\n", firstName, lastName);
        }
        catch (SQLException se) {
            System.out.println("SQL Error - " + se.getMessage());
        }
                return -1;
    }

}
