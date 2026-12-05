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
import movierental.model.Rating;
import movierental.model.Movie;
import movierental.model.Rental;

public class RatingDao {
    // SQL Methods

    // Insert Rating
    public static boolean insertRating(Rating rating) {
        // Check if a customer has already rated this movie
        if (hasCustomerRated(rating.getMovieID(), rating.getCustomerID())) {
            System.out.printf("Rating for movie ID: %d by customer ID: %d already exists.\n", rating.getMovieID(), rating.getCustomerID());
            return false;
        }
        String query = "INSERT INTO Ratings (movieID, customerID, rating_score, review_date) VALUES (?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, rating.getMovieID());
            pstmt.setInt(2, rating.getCustomerID());
            pstmt.setInt(3, rating.getRatingScore());
            pstmt.setDate(4, Date.valueOf(rating.getReviewDate()));

            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.printf("Successfully added rating of movie ID: %d by customer ID: %d with score %d.\n", rating.getMovieID(), rating.getCustomerID(), rating.getRatingScore());
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }

    // Read

    public static Rating getRating(int ratingID) {
        String query = "SELECT * FROM Ratings WHERE ratingID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, ratingID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Rating(rs.getInt("ratingID"), rs.getInt("movieID"),
                        rs.getInt("customerID"), rs.getInt("rating_score"),
                        rs.getDate("review_date").toLocalDate());
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return null;
    }

    public static List<Rating> getAllRatings() {
        String query = "SELECT * FROM Ratings;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            ResultSet rs = pstmt.executeQuery();
            List<Rating> ratings = new ArrayList<>();
            while (rs.next()) {
                Rating r = new Rating(rs.getInt("ratingID"), rs.getInt("movieID"),
                        rs.getInt("customerID"), rs.getInt("rating_score"),
                        rs.getDate("review_date").toLocalDate());
                ratings.add(r);
            }
            return ratings;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    public static List<Rating> getMovieRatings(int movieID) {
        String query = "SELECT * FROM Ratings WHERE movieID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);

            ResultSet rs = pstmt.executeQuery();
            List<Rating> ratings = new ArrayList<>();
            while (rs.next()) {
                Rating r = new Rating(rs.getInt("ratingID"), rs.getInt("movieID"),
                        rs.getInt("customerID"), rs.getInt("rating_score"),
                        rs.getDate("review_date").toLocalDate());
                ratings.add(r);
            }
            return ratings;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    public static List<Rating> getCustomerRatings(int customerID) {
        String query = "SELECT * FROM Ratings WHERE customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, customerID);

            ResultSet rs = pstmt.executeQuery();
            List<Rating> ratings = new ArrayList<>();
            while (rs.next()) {
                Rating r = new Rating(rs.getInt("ratingID"), rs.getInt("movieID"),
                        rs.getInt("customerID"), rs.getInt("rating_score"),
                        rs.getDate("review_date").toLocalDate());
                ratings.add(r);
            }
            return ratings;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    public static Rating getCustomerMovieRating(int movieID, int customerID) {
        String query = "SELECT * FROM Ratings WHERE movieID = ? AND customerID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Rating(rs.getInt("ratingID"), rs.getInt("movieID"),
                        rs.getInt("customerID"), rs.getInt("rating_score"),
                        rs.getDate("review_date").toLocalDate());
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return null;
    }

    // Update

    public static boolean updateRating(Rating rating) {
        String query = "UPDATE Ratings SET movieID = ?, customerID = ?, rating_score = ?, review_date = ? WHERE ratingID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, rating.getMovieID());
            pstmt.setInt(2, rating.getCustomerID());
            pstmt.setInt(3, rating.getRatingScore());
            pstmt.setDate(4, Date.valueOf(rating.getReviewDate()));
            pstmt.setInt(5, rating.getRatingID());

            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully updated rating: ratingID  " + rating.getRatingID() + ".");
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }

    // Delete

    public static boolean deleteRating(int ratingID) {
        String query = "DELETE FROM Ratings WHERE ratingID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, ratingID);
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully deleted rating.");
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQLException: " + se.getMessage());
        }

        return false;
    }

    // Rating Validation

    public static boolean hasCustomerRated(int movieID, int customerID) {
        String query = "SELECT ratingID FROM Ratings WHERE movieID = ? AND customerID = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);

            ResultSet rs = pstmt.executeQuery();
            return rs.next();

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }

    // rating utilities

    public static double getAverageRating(int movieID) {
        String query = "SELECT AVG(rating_score) AS average_rating\n" +
                "FROM Ratings\n" +
                "WHERE movieID = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                double average = rs.getDouble("average_rating");
                if (rs.wasNull()) {
                    return -1.0;
                }
                return average;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return -1.0;
    }

    public static int getRatingCount(int movieID) {
        // Count ratings for a movie

        String query = "SELECT COUNT(*) AS rating_count FROM Ratings WHERE movieID = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("rating_count");
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return -1;
    }
}
