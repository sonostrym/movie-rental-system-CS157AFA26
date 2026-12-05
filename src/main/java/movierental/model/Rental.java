package movierental.model;

import java.time.LocalDate;

public class Rental {
    private int rentalID;
    private int movieID;
    private int customerID;
    private LocalDate rentalDate;
    private LocalDate dueDate;

    // Constructors
    public Rental() {}

    // No ID, default to be generated later, default dates
    public Rental(int movieID, int customerID) {
        this.movieID = movieID;
        this.customerID = customerID;
        this.rentalDate = LocalDate.now();
        this.dueDate = this.rentalDate.plusDays(7); // Default due is a week
    }

    public Rental(int rentalID, int movieID, int customerID, LocalDate rentalDate, LocalDate dueDate) {
        this.rentalID = rentalID;
        this.movieID = movieID;
        this.customerID = customerID;
        this.rentalDate = rentalDate;
        this.dueDate = dueDate;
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


    public boolean isOverdue() {
        if (dueDate == null) {
            throw new IllegalStateException("Due date is null.");
        }
        return dueDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return "Rental{Rental ID: " + rentalID + ", Movie ID: " + movieID + ", Customer ID: " + customerID + ", Rental Date: " + rentalDate + ", Due Date: " + dueDate + "}";
    }
}
