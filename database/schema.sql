-- Create Database

CREATE DATABASE IF NOT EXISTS rental_system;
USE rental_system;

-- Create Tables

CREATE TABLE IF NOT EXISTS Movies (
    movieID INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    year INT NOT NULL,
    description TEXT,
    runtime INT NOT NULL,
    studio VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS Customers (
    customerID INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone_number VARCHAR(15)
);

CREATE TABLE IF NOT EXISTS Rentals (
    rentalID INT AUTO_INCREMENT PRIMARY KEY,
    movieID INT NOT NULL,
    customerID INT NOT NULL,
    rental_date DATE NOT NULL,
    due_date DATE NOT NULL,
    rental_status ENUM('Rented', 'Returned') NOT NULL DEFAULT 'Rented',
    CONSTRAINT fk_rentals_movie FOREIGN KEY (movieID) REFERENCES Movies(movieID),
    CONSTRAINT fk_rentals_customer FOREIGN KEY (customerID) REFERENCES Customers(customerID)
);

CREATE TABLE IF NOT EXISTS Ratings (
    ratingID INT AUTO_INCREMENT PRIMARY KEY,
    movieID INT NOT NULL,
    customerID INT NOT NULL,
    rating_score INT NOT NULL,
    review_date DATE NOT NULL,
    CONSTRAINT fk_ratings_movie FOREIGN KEY (movieID) REFERENCES Movies(movieID),
    CONSTRAINT fk_ratings_customer FOREIGN KEY (customerID) REFERENCES Customers(customerID),
    CONSTRAINT chk_rating_score CHECK (rating_score BETWEEN 1 AND 10)
);


-- Create Indexes
CREATE INDEX idx_rentals_movieID ON Rentals(MovieID);
CREATE INDEX idx_rentals_customerID ON Rentals(customerID);
CREATE INDEX idx_ratings_movieID ON Ratings(movieID);
CREATE INDEX idx_ratings_customerID ON Ratings(customerID); 