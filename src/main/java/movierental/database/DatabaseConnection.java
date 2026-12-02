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

            // Test statements
            insertCustomer(conn, "John", "Smith", "johnsmith@gmail.com", "(555)-555-5555");
            insertMovie(conn, "The Odyssey", 2026, "Odysseus undergoes a long and perilous journey home to reunite with his son and wife.", 173, "Universal Pictures");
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
    public static void insertCustomer(Connection conn, String firstName, String lastName, String email, String phoneNumber) {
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
            System.out.println("SQL Exception - " + se.getMessage());
        }
    }

    // Insert Movie
    public static void insertMovie(Connection conn, String title, int year, String desc, int runtime, String studio) {
        String query = "INSERT INTO Movies (title, year, description, runtime, studio) VALUES (?, ?, ?, ?, ?);";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, title);
            pstmt.setInt(2, year);
            pstmt.setString(3, desc);
            pstmt.setInt(4, runtime);
            pstmt.setString(5, studio);

            pstmt.executeUpdate();
            System.out.println("Successfully added movie " + title);

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        
    }

}
