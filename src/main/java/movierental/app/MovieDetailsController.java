package movierental.app;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.time.LocalDate;

import movierental.model.Movie;
import movierental.model.Customer;
import movierental.model.Rating;
import movierental.dao.RatingDao;
import movierental.dao.RentalDao;

public class MovieDetailsController {

    // Movie Information
    @FXML private Label titleLabel;
    @FXML private Label yearLabel;
    @FXML private Label runtimeLabel;
    @FXML private Label studioLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label availableCopiesLabel;

    // Rating Information
    @FXML private Label averageRatingLabel;
    @FXML private Label ratingCountLabel;

    // Rating Controls
    @FXML private ComboBox<Integer> ratingComboBox;
    @FXML private Button rateButton;
    @FXML private Button deleteRatingButton;

    // Feedback
    @FXML private Label feedbackLabel;

    // Current Objects
    private Movie currentMovie;
    private Customer currentCustomer;
    private Rating currentRating;

    @FXML
    public void initialize() {
        for (int i = 1; i <= 10; i++) {
            ratingComboBox.getItems().add(i);
        }
        feedbackLabel.setText("");
    }

    // Receive movie and customer from MovieController
    public void setMovieDetails(Movie movie, Customer customer) {
        currentMovie = movie;
        currentCustomer = customer;

        displayMovieDetails();
        refreshRatingDetails();
    }

    // Display selected movie information
    private void displayMovieDetails() {
        titleLabel.setText(currentMovie.getTitle());
        yearLabel.setText("Year: " + currentMovie.getYear());
        runtimeLabel.setText("Runtime: " + currentMovie.getRuntime() + " minutes");
        studioLabel.setText("Studio: " + currentMovie.getStudioName());
        descriptionLabel.setText(currentMovie.getDescription());
        if (RentalDao.getAvailableCopies(currentMovie.getMovieID()) < 0) {
            availableCopiesLabel.setText("Available copies: N/A");
        } else {
            availableCopiesLabel.setText("Available copies: " + RentalDao.getAvailableCopies(currentMovie.getMovieID()) +
                    "/" + currentMovie.getTotalCopies());
        }
    }

    // Retrieve and display rating information
    private void refreshRatingDetails() {
        double avg = RatingDao.getAverageRating(currentMovie.getMovieID());

        int ratingCount = RatingDao.getRatingCount(currentMovie.getMovieID());

        if (ratingCount < 0) {
            showError("No ratings or invalid rating count.");
            return;
        } else if (ratingCount == 0) {
            ratingCountLabel.setText("No ratings yet.");
            averageRatingLabel.setText("Average rating: N/A");
        } else {
            ratingCountLabel.setText("Total ratings: " + ratingCount);
            if (avg < 1 || avg > 10) {
                showError("Invalid average.");
                return;
            } else {
                averageRatingLabel.setText("Average rating: " + String.format("%.2f", avg));
            }
        }

        currentRating = RatingDao.getCustomerMovieRating(currentMovie.getMovieID(),
                currentCustomer.getCustomerID());

        if (currentRating != null) {
            ratingComboBox.setValue(currentRating.getRatingScore());
            rateButton.setText("Update rating");
            deleteRatingButton.setDisable(false);
        } else {
            ratingComboBox.getSelectionModel().clearSelection();
            ratingComboBox.setValue(null);
            rateButton.setText("Submit rating");
            deleteRatingButton.setDisable(true);
        }
    }

    // Submit or update a rating
    @FXML
    private void handleRating() {
        feedbackLabel.setText("");

        if (currentMovie == null) {
            showError("Movie not selected.");
            return;
        }
        if (currentCustomer == null) {
            showError("Invalid customer.");
            return;
        }

        Integer score = ratingComboBox.getValue();
        if (score == null) {
            showError("Invalid rating.");
            return;
        }
        if (score < 1 || score > 10) {
            showError("Invalid rating.");
            return;
        }

        currentRating = RatingDao.getCustomerMovieRating(currentMovie.getMovieID(),
                currentCustomer.getCustomerID());

        boolean success;

        if (currentRating == null) {
            Rating newRating = new Rating(currentMovie.getMovieID(), currentCustomer.getCustomerID(),
            score, LocalDate.now());
            success = RatingDao.insertRating(newRating);
        } else {
            currentRating.setRatingScore(score);
            currentRating.setReviewDate(LocalDate.now());
            success = RatingDao.updateRating(currentRating);
        }

        if (success) {
            showSuccess("Movie successfully rated.");
            refreshRatingDetails();
        } else {
            showError("Rating could not be processed.");
            refreshRatingDetails();
        }
    }

    // Delete customer's existing rating
    @FXML
    private void handleDeleteRating() {
        feedbackLabel.setText("");

        currentRating = RatingDao.getCustomerMovieRating(currentMovie.getMovieID(),
                currentCustomer.getCustomerID());
        if (currentRating == null) {
            showError("No rating to delete.");
            return;
        }

        boolean success;

        success = RatingDao.deleteRating(currentRating.getRatingID());

        if (success) {
            showSuccess("Rating successfully deleted.");
            refreshRatingDetails();
        } else {
            showError("Rating could not be deleted.");
            refreshRatingDetails();
        }
    }

    // Close movie details window
    @FXML
    private void handleClose() {
        Stage stage = (Stage) titleLabel.getScene().getWindow();

        stage.close();
    }

    // Display success messages
    private void showSuccess(String message) {
        feedbackLabel.setStyle("-fx-text-fill: green;");
        feedbackLabel.setText(message);
    }

    // Display error messages
    private void showError(String message) {
        feedbackLabel.setStyle("-fx-text-fill: red;");
        feedbackLabel.setText(message);
    }
}

