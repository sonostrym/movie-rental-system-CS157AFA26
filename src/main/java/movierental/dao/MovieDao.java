package movierental.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import movierental.database.DatabaseConnection;
import movierental.model.Movie;

public class MovieDao {
    // SQL Methods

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
            System.out.println("Successfully added movie " + title + ".");

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        
    }

    // Get Movie ID from Title
    public static int getMovieID(Connection conn, String title) {
        String query = "SELECT movieID FROM Movies WHERE title = ?;";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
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

}
