package movierental.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

import movierental.database.DatabaseConnection;
import movierental.model.Customer;
import movierental.model.Rental;
import movierental.model.Movie;

public class RentalDao {
    // SQL Methods

    // Create

    // Check availability and insert rental
    public static boolean insertRental(Rental rental) {
        if (!isMovieAvailable(rental.getMovieID())) {
            return false;
        }

        String query = "INSERT INTO Rentals (movieID, customerID, rental_date, due_date) VALUES (?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, rental.getMovieID());
            pstmt.setInt(2, rental.getCustomerID());
            pstmt.setDate(3, Date.valueOf(rental.getRentalDate()));
            pstmt.setDate(4, Date.valueOf(rental.getDueDate()));

            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.printf("Successfully added rental of movie ID: %d by customer ID: %d.\n", rental.getMovieID(), rental.getCustomerID());
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

        return false;
    }

    // Read

    // Retrieve a specific rental
    public static Rental getRental(int rentalID) {
        String query = "SELECT * FROM Rentals WHERE rentalID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, rentalID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Rental(rs.getInt("rentalID"), rs.getInt("movieID"), rs.getInt("customerID"),
                                  rs.getDate("rental_date").toLocalDate(),
                                  rs.getDate("due_date").toLocalDate());
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return null;
    }

    // Get all active rentals
    public static List<Rental> getAllRentals() {
        String query = "SELECT * FROM Rentals;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            ResultSet rs = pstmt.executeQuery();
            List<Rental> rentals = new ArrayList<>();
            while (rs.next()) {
                Rental r = new Rental(rs.getInt("rentalID"), rs.getInt("movieID"), rs.getInt("customerID"),
                        rs.getDate("rental_date").toLocalDate(),
                        rs.getDate("due_date").toLocalDate());
                rentals.add(r);
            }
            return rentals;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    // Retrieve a customer's active rentals
    public static List<Rental> getCustomerRentals(int customerID) {
        String query = "SELECT * FROM Rentals WHERE customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, customerID);

            ResultSet rs = pstmt.executeQuery();
            List<Rental> rentals = new ArrayList<>();
            while (rs.next()) {
                Rental r = new Rental(rs.getInt("rentalID"), rs.getInt("movieID"), rs.getInt("customerID"),
                        rs.getDate("rental_date").toLocalDate(),
                        rs.getDate("due_date").toLocalDate());
                rentals.add(r);
            }
            return rentals;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    // INVENTORY AND AVAILABILITY

    public static int getRentalCount(int movieID) {
        // Count currently rented copies

        String query = "SELECT COUNT(*) AS rental_count FROM Rentals WHERE movieID = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("rental_count");
            }

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

        return -1;
    }

    public static int getAvailableCopies(int movieID) {
        // Determine remaining available copies

        Movie movie = MovieDao.getMovie(movieID);
        if (movie == null) {
            return -1;
        }

        int rentalCount = getRentalCount(movieID);
        if (rentalCount == -1) {
            return -1;
        }

        if (rentalCount > movie.getTotalCopies()) {
            return -1;
        }

        return movie.getTotalCopies() - rentalCount;

    }

    public static boolean isMovieAvailable(int movieID) {
        // Determine whether a copy is available
        return getAvailableCopies(movieID) >= 1;
    }

    // Delete

    public static boolean returnMovie(int rentalID) {
        // Delete a specific active rental
        String query = "DELETE FROM Rentals WHERE rentalID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, rentalID);
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully deleted rental.");
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQLException: " + se.getMessage());
        }

        return false;
    }
}
