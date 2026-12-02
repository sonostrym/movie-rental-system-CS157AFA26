package movierental.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import movierental.database.DatabaseConnection;
import movierental.model.Customer;

public class CustomerDao {
    // SQL Methods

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

    // Get Customer ID from Email
    public static int getCustomerID(Connection conn, String email) {
        String query = "SELECT customerID FROM Customers WHERE email = ?;";

        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("customerID");
            }
            
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return -1;
    }
}
