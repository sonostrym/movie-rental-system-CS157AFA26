package movierental.model;


public class Movie {
    private int movieID;
    private String title;
    private int year;
    private String description;
    private int runtime;
    private String studioName;
    private int totalCopies = 1;

    // Constructors
    public Movie() {}

    // No ID, default to be generated later
    public Movie(String title, int year, String description, int runtime, String studio, int numCopies) {
        this.title = title;
        this.year = year;
        this.description = description;
        this.runtime = runtime;
        this.studioName = studio;
        this.totalCopies = numCopies;
    }

    public Movie(int id, String title, int year, String description, int runtime, String studio, int numCopies) {
        this.movieID = id;
        this.title = title;
        this.year = year;
        this.description = description;
        this.runtime = runtime;
        this.studioName = studio;
        this.totalCopies = numCopies;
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

    public int getTotalCopies() {
        return totalCopies;
    }
    public void setTotalCopies(int numCopies) {
        this.totalCopies = numCopies;
    }

    @Override
    public String toString() {
        return "Movie{Movie ID: " + movieID + ", Title: " + title + ", Year: " + year + ", Description: " + description + ", Runtime: " + runtime + ", Studio: " + studioName + ", Copies: " + totalCopies + "}";
    }
}
