package movierental.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/rental_system";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // When setting up MySQL Workbench, replace with your own password

    // Establish and return connection to database
    // Lets DAO classes access connection easily
    // Import this class into DAO classes to get the connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
