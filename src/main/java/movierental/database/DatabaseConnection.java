package movierental.database;

import java.sql.*;
import java.time.LocalDate;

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
            //insertCustomer(conn, "John", "Smith", "johnsmith@gmail.com", "(555)-555-5555");
            //insertMovie(conn, "The Odyssey", 2026, "Odysseus undergoes a long and perilous journey home to reunite with his son and wife.", 173, "Universal Pictures");
            //insertRental(conn, 1, getCustomerID(conn, "johnsmith@gmail.com"), LocalDate.now(), LocalDate.now().plusDays(7), "RENTED");
            insertRating(conn, getMovieID(conn, "The Odyssey"), getCustomerID(conn, "johnsmith@gmail.com"), 8, LocalDate.now());
            //returnMovie(conn, getMovieID(conn, "The Odyssey"), getCustomerID(conn, "johnsmith@gmail.com"));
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
            System.out.println("Successfully added movie " + title + ".");

        }
        catch (SQLException se) {
            System.out.println("SQL Exception - " + se.getMessage());
        }
        
    }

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
    
    // Helper Methods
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
