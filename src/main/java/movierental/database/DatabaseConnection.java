package movierental.database;

import java.sql.*;
import java.time.LocalDate;

import com.mysql.cj.x.protobuf.MysqlxPrepare.Prepare;
import movierental.dao.*;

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
            //CustomerDao.insertCustomer(conn, "John", "Smith", "johnsmith@gmail.com", "(555)-555-5555");
            //MovieDao.insertMovie(conn, "The Odyssey", 2026, "Odysseus undergoes a long and perilous journey home to reunite with his son and wife.", 173, "Universal Pictures");
            //RentalDao.insertRental(conn, 1, CustomerDao.getCustomerID(conn, "johnsmith@gmail.com"), LocalDate.now(), LocalDate.now().plusDays(7), "RENTED");
            //RatingDao.insertRating(conn, MovieDao.getMovieID(conn, "The Odyssey"), CustomerDao.getCustomerID(conn, "johnsmith@gmail.com"), 8, LocalDate.now());
            //RentalDao.returnMovie(conn, MovieDao.getMovieID(conn, "The Odyssey"), CustomerDao.getCustomerID(conn, "johnsmith@gmail.com"));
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
}
