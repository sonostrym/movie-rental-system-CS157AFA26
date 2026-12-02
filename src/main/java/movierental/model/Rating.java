package movierental.model;

import java.time.LocalDate;

public class Rating {
    private int ratingID;
    private int movieID;
    private int customerID;
    private int ratingScore;
    private LocalDate reviewDate;

    // Constructors
    public Rating() {}

    // No ID, default to be generated later
    public Rating(int movieID, int customerID, int score, LocalDate reviewDate) {
        this.movieID = movieID;
        this.customerID = customerID;
        setRatingScore(score);
        this.reviewDate = reviewDate;
    }

    public Rating(int ratingID, int movieID, int customerID, int score, LocalDate reviewDate) {
        this.ratingID = ratingID;
        this.movieID = movieID;
        this.customerID = customerID;
        setRatingScore(score);
        this.reviewDate = reviewDate;
    }

    // Get/Sets
    public int getRatingID() {
        return ratingID;
    }
    public void setRatingID(int id) {
        this.ratingID = id;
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

    public int getRatingScore() {
        return ratingScore;
    }
    public void setRatingScore(int score) {
        if (score < 1 || score > 10) {
            throw new IllegalArgumentException("Score out of bounds.");
        }
        this.ratingScore = score;
    }

    public LocalDate getReviewDate() {
        return reviewDate;
    }
    public void setReviewDate(LocalDate date) {
        this.reviewDate = date;
    }

    @Override
    public String toString() {
        return "Rating{Rating ID: " + ratingID + ", Movie ID: " + movieID + ", Customer ID: " + customerID + ", Rating Score: " + ratingScore + ", Review Date: " + reviewDate + "}";
    }
}
