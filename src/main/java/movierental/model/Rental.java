package movierental.model;

import java.time.LocalDate;

public class Rental {
    private int rentalID;
    private int movieID;
    private int customerID;
    private LocalDate rentalDate;
    private LocalDate dueDate;
    private String rentalStatus;

    // Constructors
    public Rental() {}

    // No ID, default to be generated later, default dates and status
    public Rental(int movieID, int customerID) {
        this.movieID = movieID;
        this.customerID = customerID;
        this.rentalDate = LocalDate.now();
        this.dueDate = this.rentalDate.plusDays(7); // Default due is a week
        this.rentalStatus = "RENTED";
    }

    public Rental(int rentalID, int movieID, int customerID, LocalDate rentalDate, LocalDate dueDate, String rentalStatus) {
        this.rentalID = rentalID;
        this.movieID = movieID;
        this.customerID = customerID;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
        this.rentalStatus = rentalStatus;
    }

    // Get/Sets
    public int getRentalID() {
        return rentalID;
    }
    public void setRentalID(int id) {
        this.rentalID = id;
    }

    public int getMovieID() {
        return movieID;
    }
    public void setMovieID(int id) {
        this.movieID = id;
    }

    public int getCustomerID() {
        return customerID;
    }
    public void setCustomerID(int id) {
        this.customerID = id;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }
    public void setRentalDate(LocalDate date) {
        this.rentalDate = date;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDate date) {
        this.dueDate = date;
    }

    public String getRentalStatus() {
        return rentalStatus;
    }
    public void setRentalStatus(String status) {
        this.rentalStatus = status;
    }

    public boolean isOverdue() {
        if ("RENTED".equals(rentalStatus)) {
            if (dueDate == null) {
                throw new IllegalStateException("Due date is null.");
            }
            if (dueDate.isBefore(LocalDate.now())) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "Rental{Rental ID: " + rentalID + ", Movie ID: " + movieID + ", Customer ID: " + customerID + ", Rental Date: " + rentalDate + ", Due Date: " + dueDate + ", Rental Status: " + rentalStatus + "}";
    }
}
