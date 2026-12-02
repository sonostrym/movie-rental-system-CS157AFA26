package movierental.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Movie {
    private int movieID;
    private String title;
    private int year;
    private String description;
    private int runtime;
    private String studioName;

    // Constructors
    public Movie() {}

    // No ID, default to be generated later
    public Movie(String title, int year, String description, int runtime, String studio) {
        this.title = title;
        this.year = year;
        this.description = description;
        this.runtime = runtime;
        this.studioName = studio;
    }

    public Movie(int id, String title, int year, String description, int runtime, String studio) {
        this.movieID = id;
        this.title = title;
        this.year = year;
        this.description = description;
        this.runtime = runtime;
        this.studioName = studio;
    }

    // Get/Sets
    public int getMovieID() {
        return movieID;
    }
    public void setMovieID(int id) {
        this.movieID = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public int getRuntime() {
        return runtime;
    }
    public void setRuntime(int runtime) {
        this.runtime = runtime;
    }

    public String getStudioName() {
        return studioName;
    }
    public void setStudioName(String studio) {
        this.studioName = studio;
    }

    @Override
    public String toString() {
        return "Movie{Movie ID: " + movieID + ", Title: " + title + ", Year: " + year + ", Description: " + description + ", Runtime: " + runtime + ", Studio: " + studioName + "}";
    }
}
