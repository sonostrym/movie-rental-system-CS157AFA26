package movierental.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Customer {
    private int customerID;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;

    // Constructors
    public Customer() {}

    // No ID, default to be generated later
    public Customer(String first, String last, String number, String email) {
        this.firstName = first;
        this.lastName = last;
        this.phoneNumber = number;
        this.email = email;
    }

    public Customer(int id, String first, String last, String number, String email) {
        this.customerID = id;
        this.firstName = first;
        this.lastName = last;
        this.phoneNumber = number;
        this.email = email;
    }

    // Get/Sets
    public int getCustomerID() {
        return customerID;
    }
    public void setCustomerID(int id) {
        this.customerID = id;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String first) {
        this.firstName = first;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String last) {
        this.lastName = last;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String number) {
        this.phoneNumber = number;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{Customer ID: " + customerID + ", First Name: " + firstName + ", Last Name: " + lastName + ", Phone Number: " + phoneNumber + ", Email: " + email + "}";
    }
}
