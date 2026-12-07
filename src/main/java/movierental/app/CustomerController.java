package movierental.app;

import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import movierental.model.Customer;
import movierental.dao.CustomerDao;

public class CustomerController {
    // Inputs
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;

    // Columns
    @FXML private TableView<Customer> customerTable;
    @FXML private TableColumn<Customer, Integer> idCol;
    @FXML private TableColumn<Customer, String> firstNameCol;
    @FXML private TableColumn<Customer, String> lastNameCol;
    @FXML private TableColumn<Customer, String> phoneCol;
    @FXML private TableColumn<Customer, String> emailCol;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("customerID"));
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        customerTable.setItems(FXCollections.observableArrayList(CustomerDao.getAllCustomers()));
        refreshTable();
    }

    @FXML
    private void handleCustomerAdd() {
        // Insert into table
        Customer newCustomer = new Customer(0, firstNameField.getText(), lastNameField.getText(), phoneField.getText(), emailField.getText());
        CustomerDao.insertCustomer(newCustomer);

        // Clear fields & refresh
        firstNameField.clear();
        lastNameField.clear();
        phoneField.clear();
        emailField.clear();
        refreshTable();

        // Return to login
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/movierental/app/login.fxml"));
            Scene signup = new Scene(loader.load(), 1280, 720);

            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle("Movie Rental System - Login");
            stage.setScene(signup);
            stage.show();
            
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }


    @FXML
    private void refreshTable() {
        customerTable.setItems(FXCollections.observableArrayList(CustomerDao.getAllCustomers()));
    }
}
