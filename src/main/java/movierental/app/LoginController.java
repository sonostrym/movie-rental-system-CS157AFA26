package movierental.app;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

import movierental.dao.CustomerDao;
import movierental.model.Customer;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        errorLabel.setText("");
    }

    // Handle login button or Enter key
    @FXML
    private void handleLogin() {
        errorLabel.setText("");

        String email = emailField.getText().trim();
        if (email.isEmpty()) {
            showError("Please enter your email address.");
            return;
        }

        int customerID = CustomerDao.getCustomerID(email);
        if (customerID == -1) {
            showError("Unable to find a customer with that email.");
            return;
        }

        Customer customer = CustomerDao.getCustomer(customerID);
        if (customer == null) {
            showError("Unable to retrieve customer information.");
            return;
        }

        System.out.println("Successfully logged in as "
                + customer.getFirstName() + " "
                + customer.getLastName());

        openMovieScreen(customer);
    }

    // Navigate to the movie catalog
    private void openMovieScreen(Customer customer) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/movierental/app/movie.fxml"));
            Scene home = new Scene(loader.load(), 1280, 720);

            MovieController controller = loader.getController();
            controller.setCurrentCustomer(customer);

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Movie Rental System");
            stage.setScene(home);

        } catch (IOException e) {
           // 7. Display an error message
            showError("Unable to load movie screen.");
            e.printStackTrace();
        }
    }

    // Opens sign up screen to insert new customers
    @FXML
    private void openSignupScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/movierental/app/customer.fxml"));
            Scene signup = new Scene(loader.load(), 1280, 720);

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Movie Rental System - Sign Up");
            stage.setScene(signup);
            stage.show();
            
        }
        catch (IOException e) {
            showError("Unable to load signup screen.");
            e.printStackTrace();
        }
    }

    // Display login errors
    private void showError(String message) {
        errorLabel.setText(message);
    }
}

