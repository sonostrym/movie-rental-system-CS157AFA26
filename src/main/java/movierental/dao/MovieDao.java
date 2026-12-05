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
        String query = "INSERT INTO Movies (title, year, description, runtime, studio, total_copies) VALUES (?, ?, ?, ?, ?, ?);";
        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setInt(2, movie.getYear());
            pstmt.setString(3, movie.getDescription());
            pstmt.setInt(4, movie.getRuntime());
            pstmt.setString(5, movie.getStudioName());
            pstmt.setInt(6, movie.getTotalCopies());

            // Should return 1 to indicate 1 movie was inserted
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully added movie " + movie.getTitle() + ".");
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }

        return false;
    }

    // Read

    // get movie by title (accounts for duplicate titles)
    public static List<Movie> searchMoviesByTitle(String title) {
        String query = "SELECT * FROM Movies WHERE title = ?;";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, title);
            ResultSet rs = pstmt.executeQuery();
            List<Movie> movies = new ArrayList<>();
            while (rs.next()) {
                Movie m = new Movie(rs.getInt("movieID"), rs.getString("title"),
                        rs.getInt("year"), rs.getString("description"),
                        rs.getInt("runtime"), rs.getString("studio"),
                        rs.getInt("total_copies"));

                movies.add(m);
            }
            return movies;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    // get movie by movie ID
    public static Movie getMovie(int movieID) {
        String query = "SELECT * FROM Movies WHERE movieID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    return new Movie(rs.getInt("movieID"), rs.getString("title"),
                                    rs.getInt("year"), rs.getString("description"),
                                    rs.getInt("runtime"), rs.getString("studio"),
                                    rs.getInt("total_copies"));
                }
            }
            catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
            }
            return null;
        }

    // Get all movies in the table
    public static List<Movie> getAllMovies() {
        String query = "SELECT * FROM Movies;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            ResultSet rs = pstmt.executeQuery();
            List<Movie> movies = new ArrayList<>();
            while (rs.next()) {
                Movie m = new Movie(rs.getInt("movieID"), rs.getString("title"),
                        rs.getInt("year"), rs.getString("description"),
                        rs.getInt("runtime"), rs.getString("studio"),
                        rs.getInt("total_copies"));

                movies.add(m);
            }
            return movies;
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return new ArrayList<>();
    }

    // Update
    public static boolean updateMovie(Movie movie) {
        String query = "UPDATE Movies SET title = ?, year = ?, description = ?, runtime = ?, studio = ?, total_copies = ? WHERE movieID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, movie.getTitle());
            pstmt.setInt(2, movie.getYear());
            pstmt.setString(3, movie.getDescription());
            pstmt.setInt(4, movie.getRuntime());
            pstmt.setString(5, movie.getStudioName());
            pstmt.setInt(6, movie.getTotalCopies());
            pstmt.setInt(7, movie.getMovieID());

            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully updated movie " + movie.getTitle() + ".");
                return true;
            }
        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }

    // Delete
    public static boolean deleteMovie(int movieID) {
        String query = "DELETE FROM Movies WHERE movieID = ?;";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, movieID);
            int result = pstmt.executeUpdate();
            if (result == 1) {
                System.out.println("Successfully deleted movie.");
                return true;
            }
        } catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        return false;
    }
}
