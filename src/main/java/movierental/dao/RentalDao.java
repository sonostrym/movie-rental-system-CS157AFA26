package movierental.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import movierental.database.DatabaseConnection;
import movierental.model.Rental;

public class RentalDao {
    // SQL Methods

    // Insert Rental
    public static void insertRental(Connection conn, int movieID, int customerID, LocalDate rentalDate, LocalDate dueDate, String rentalStatus) {
        // Check if movie can be rented
        int rented = checkRentalStatus(conn, movieID);
        switch (rented) {
            case 0: 
                break;
            case 1:
                System.out.println("Could not add rental - Movie is already rented.");
                return;
            case -1:
                System.out.println("Could not add rental - SQLException.");
                return;
        }
        
        String query = "INSERT INTO Rentals (movieID, customerID, rental_date, due_date, rental_status) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);
            pstmt.setDate(3, Date.valueOf(rentalDate));
            pstmt.setDate(4, Date.valueOf(dueDate));
            pstmt.setString(5, rentalStatus);

            pstmt.executeUpdate();
            System.out.printf("Successfully added rental of movie ID: %d by customer ID: %d.\n", movieID, customerID);

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
    }

    public static int checkRentalStatus(Connection conn, int movieID) {
        String query = "SELECT * FROM Rentals WHERE movieID = ? AND rental_status = 'RENTED';";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, movieID);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return 1; // Movie is currently rented
            } else {
                return 0; // Movie is not currently rented
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return -1;
    }

    public static void returnMovie(Connection conn, int movieID, int customerID) {
        String query = "DELETE FROM Rentals WHERE movieID = ? AND customerID = ? AND rental_status = 'RENTED';";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);

            if (pstmt.executeUpdate() > 0) {
                System.out.printf("Successfully processed return of movie ID: %d from customer ID: %d", movieID, customerID);
            } else {
                System.out.println("No rental found.");
            }
        }
        catch (SQLException se) {
            System.out.println("SQLException: " + se.getMessage());
        }
    }
}
