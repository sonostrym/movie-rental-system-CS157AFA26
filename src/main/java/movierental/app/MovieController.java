package movierental.app;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import movierental.model.Customer;
import movierental.model.Movie;
import movierental.dao.MovieDao;
import movierental.model.Rental;
import movierental.dao.RentalDao;
import javafx.scene.control.Label;
import javafx.beans.property.SimpleIntegerProperty;

public class MovieController {
    // Columns
    @FXML private TableView<Movie> movieTable;
    @FXML private TableColumn<Movie, Integer> idCol;
    @FXML private TableColumn<Movie, String> titleCol;
    @FXML private TableColumn<Movie, Integer> yearCol;
    @FXML private TableColumn<Movie, Integer> runtimeCol;
    @FXML private TableColumn<Movie, String> descriptionCol;
    @FXML private TableColumn<Movie, String> studioCol;
    @FXML private TableColumn<Movie, Integer> copyCol;
    @FXML private TableColumn<Movie, Integer> availableCol;

    // Labels
    @FXML private Label welcomeLabel;
    @FXML private Label feedbackLabel;

    private Customer currentCustomer;

    public void setCurrentCustomer(Customer customer) {
        this.currentCustomer = customer;
        welcomeLabel.setText("Welcome, " + customer.getFirstName());
    }

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("movieID"));
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        yearCol.setCellValueFactory(new PropertyValueFactory<>("year"));
        runtimeCol.setCellValueFactory(new PropertyValueFactory<>("runtime"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        studioCol.setCellValueFactory(new PropertyValueFactory<>("studioName"));
        copyCol.setCellValueFactory(new PropertyValueFactory<>("totalCopies"));

        // Calculate available copies for each movie
        availableCol.setCellValueFactory(cellData -> {
            Movie movie = cellData.getValue();
            int availableCopies = RentalDao.getAvailableCopies(movie.getMovieID());

            return new SimpleIntegerProperty(availableCopies).asObject();
        });

        refreshTable();
    }

    @FXML
    private void handleRentMovie() {
        feedbackLabel.setText("");

        Movie selectedMovie = movieTable.getSelectionModel().getSelectedItem();
        if (selectedMovie == null) {
            showError("Movie not selected.");
            return;
        }

        if (currentCustomer == null) {
            showError("Invalid customer.");
            return;
        }

        Rental newRental = new Rental(selectedMovie.getMovieID(), currentCustomer.getCustomerID());

        if (RentalDao.insertRental(newRental)) {
            feedbackLabel.setStyle("-fx-text-fill: green;");
            feedbackLabel.setText("Successfully rented "
                    + selectedMovie.getTitle() + "!");

            refreshTable();
        } else {
            showError("Unable to rent " + selectedMovie.getTitle()
                    + ". The movie may be unavailable.");
        }
    }


    @FXML
    private void refreshTable() {
        movieTable.setItems(FXCollections.observableArrayList(MovieDao.getAllMovies()));
    }

    private void showError(String message) {
        feedbackLabel.setStyle("-fx-text-fill: red;");
        feedbackLabel.setText(message);
    }
}
