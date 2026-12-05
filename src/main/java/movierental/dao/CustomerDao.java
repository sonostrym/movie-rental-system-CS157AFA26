package movierental.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import movierental.database.DatabaseConnection;
import movierental.model.Customer;

public class CustomerDao {
    // SQL Methods

    // Create

    // Insert Customer
    public static boolean insertCustomer(Customer customer) {
        String query = "INSERT INTO Customers (first_name, last_name, phone_number, email) VALUES (?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getPhoneNumber());
            pstmt.setString(4, customer.getEmail());

            // Should return 1 to indicate 1 customer was inserted
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully inserted customer: " + customer.getFirstName() + ", " + customer.getLastName());
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

        return false;
    }

    // Get Customer ID from Email
    public static int getCustomerID(String email) {
        String query = "SELECT customerID FROM Customers WHERE email = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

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

    public static Customer getCustomer(int customerID) {
        String query = "SELECT * FROM Customers WHERE customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, customerID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Customer(rs.getInt("customerID"), rs.getString("first_name"), rs.getString("last_name"),
                        rs.getString("phone_number"), rs.getString("email"));
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return null;
    }

    // Get all customers from the table
    public static List<Customer> getAllCustomers() {
        String query = "SELECT * FROM Customers;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            ResultSet rs = pstmt.executeQuery();
            List<Customer> customers = new ArrayList<>();
            while (rs.next()) {
                Customer c = new Customer(rs.getInt("customerID"), rs.getString("first_name"), rs.getString("last_name"),
                        rs.getString("phone_number"), rs.getString("email"));

                customers.add(c);
            }
            return customers;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    // Update
    public static boolean updateCustomer(Customer customer) {
        String query = "UPDATE Customers SET first_name = ?, last_name = ?, phone_number = ?, email = ? WHERE customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getPhoneNumber());
            pstmt.setString(4, customer.getEmail());
            pstmt.setInt(5, customer.getCustomerID());

            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully updated customer: " + customer.getFirstName() + ", " + customer.getLastName());
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }

    // Delete
    public static boolean deleteCustomer(int customerID) {
        String query = "DELETE FROM Customers WHERE customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, customerID);
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully deleted customer.");
                return true;
            }
        } catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }
}
