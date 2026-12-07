package movierental.app;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Label;

import javafx.stage.Stage;
import movierental.model.Customer;
import movierental.model.Rental;
import movierental.dao.RentalDao;
import movierental.model.Movie;
import movierental.dao.CustomerDao;
import movierental.dao.MovieDao;


public class RentalController {

    private Customer currentCustomer;
    private final Map<Integer, String> movieTitles = new HashMap<>();

    @FXML private Label feedbackLabel;

    // Columns
    @FXML private TableView<Rental> rentalTable;
    @FXML private TableColumn<Rental, Integer> movieIDCol;
    @FXML private TableColumn<Rental, String> titleCol;
    @FXML private TableColumn<Rental, Integer> rentalIDCol;
    @FXML private TableColumn<Rental, String> rentalDateCol;
    @FXML private TableColumn<Rental, String> dueDateCol;

    @FXML
    public void initialize() {
        movieIDCol.setCellValueFactory(new PropertyValueFactory<>("movieID"));
        rentalIDCol.setCellValueFactory(new PropertyValueFactory<>("rentalID"));
        rentalDateCol.setCellValueFactory(new PropertyValueFactory<>("rentalDate"));
        dueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));

        titleCol.setCellValueFactory(cellData -> {
            int movieID = cellData.getValue().getMovieID();
            String title = MovieDao.getMovie(movieID).getTitle();
            return new SimpleStringProperty(title);
        });

    }

    // Return the selected Movie
    @FXML
    private void handleReturnMovie() {
        feedbackLabel.setText("");

        Rental selectedRental = rentalTable.getSelectionModel().getSelectedItem();
        if (selectedRental == null) {
            showError("Rental not selected.");
            return;
        }

        if (currentCustomer == null) {
            showError("Invalid customer.");
            return;
        }

        if (RentalDao.returnMovie(selectedRental.getRentalID())) {
            feedbackLabel.setStyle("-fx-text-fill: green;");
            feedbackLabel.setText("Successfully returned "
                    + MovieDao.getMovie(selectedRental.getMovieID()).getTitle() + "!");

            refreshTable();
        } else {
            showError("Unable to return " + MovieDao.getMovie(selectedRental.getMovieID()).getTitle());
        }
    }

    @FXML
    private void handlePageBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/movierental/app/movie.fxml"));
            Scene home = new Scene(loader.load(), 1280, 720);

            MovieController controller = loader.getController();
            controller.setCurrentCustomer(currentCustomer);

            Stage stage = (Stage) rentalTable.getScene().getWindow();
            stage.setTitle("Movie Rental System");
            stage.setScene(home);

        } catch (IOException e) {
           // 7. Display an error message
            showError("Unable to load movie screen.");
            e.printStackTrace();
        }
    }

    public void setCurrentCustomer(Customer customer) {
        this.currentCustomer = customer;
        refreshTable();
    }

    @FXML
    private void refreshTable() {
        rentalTable.setItems(FXCollections.observableArrayList(RentalDao.getCustomerRentals(currentCustomer.getCustomerID())));
    }

    private void showError(String message) {
        feedbackLabel.setStyle("-fx-text-fill: red;");
        feedbackLabel.setText(message);
    }
    
}
