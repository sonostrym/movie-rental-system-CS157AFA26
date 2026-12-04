package movierental.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;

import movierental.database.DatabaseConnection;
import movierental.model.Movie;

public class MovieDao {
    // SQL Methods

    // CRUD format

    // Create

    // Insert movie obj
    public static boolean insertMovie(Movie movie) {
        String query = "INSERT INTO Movies (title, year, description, runtime, studio) VALUES (?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setInt(2, movie.getYear());
            pstmt.setString(3, movie.getDescription());
            pstmt.setInt(4, movie.getRuntime());
            pstmt.setString(5, movie.getStudioName());

            // Should return 1 to indicate 1 movie was inserted
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully added movie " + movie.getTitle() + ".");
                return true;
            }


        } catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

        return false;
    }

    // Read

    // get movie ID by title
    public static int getMovieID(String title) {
        String query = "SELECT movieID FROM Movies WHERE title = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, title);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("movieID");
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return -1;
    }

    public static Movie getMovie(int movieID) {

    }

    public static List<Movie> getAllMovies() {

    }

    // Update
    public static void updateMovie(Movie movie) {

    }

    // Delete
    public static void deleteMovie(int movieID) {

    }

}
