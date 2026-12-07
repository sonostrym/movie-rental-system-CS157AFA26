package movierental.app;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import movierental.model.Customer;
import movierental.model.Movie;
import movierental.dao.MovieDao;

public class MovieController {
    // Inputs
    @FXML private TextField titleField;
    @FXML private TextField yearField;
    @FXML private TextField runtimeField;
    @FXML private TextField descriptionField;
    @FXML private TextField studioField;
    @FXML private TextField copyField;

    // Columns
    @FXML private TableView<Movie> movieTable;
    @FXML private TableColumn<Customer, Integer> idCol;
    @FXML private TableColumn<Customer, String> titleCol;
    @FXML private TableColumn<Customer, Integer> yearCol;
    @FXML private TableColumn<Customer, Integer> runtimeCol;
    @FXML private TableColumn<Customer, String> descriptionCol;
    @FXML private TableColumn<Customer, String> studioCol;
    @FXML private TableColumn<Customer, Integer> copyCol;

    private Customer currentCustomer;

    public void setCurrentCustomer(Customer customer) {
        this.currentCustomer = customer;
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

        refreshTable();
    }

    @FXML
    private void handleMovieAdd() {
        // Insert into table
        Movie newMovie = new Movie(0, titleField.getText(), Integer.parseInt(yearField.getText()), descriptionCol.getText(), Integer.parseInt(runtimeField.getText()), studioField.getText(), Integer.parseInt(copyField.getText()));
        MovieDao.insertMovie(newMovie);

        // Clear fields & refresh
        titleField.clear();
        yearField.clear();
        runtimeField.clear();
        descriptionField.clear();
        studioField.clear();
        copyField.clear();
        refreshTable();

    }


    @FXML
    private void refreshTable() {
        movieTable.setItems(FXCollections.observableArrayList(MovieDao.getAllMovies()));
    }
}
