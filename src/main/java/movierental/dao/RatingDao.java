package movierental.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import movierental.database.DatabaseConnection;
import movierental.model.Rating;

public class RatingDao {
    // SQL Methods

    // Insert Rating
    public static void insertRating(Connection conn, int movieID, int customerID, int ratingScore, LocalDate reviewDate) {
        // Check if a customer has already rated this movie
        String query = "SELECT * FROM Ratings WHERE movieID = ? AND customerID = ?;";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.printf("Rating for movie ID: %d by customer ID: %d already exists.\n", movieID, customerID);
                return;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        
        query = "INSERT INTO Ratings (movieID, customerID, rating_score, review_date) VALUES (?, ?, ?, ?);";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, movieID);
            pstmt.setInt(2, customerID);
            pstmt.setInt(3, ratingScore);
            pstmt.setDate(4, Date.valueOf(reviewDate));

            pstmt.executeUpdate();
            System.out.printf("Successfully added rating of movie ID: %d by customer ID: %d with score %d.\n", movieID, customerID, ratingScore);
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

    }
}
