-- Movie Rental System - development/demo seed data
-- Run schema.sql first.
-- 15 entries in each table.
-- For use with MySQL Workbench (at least, what we used for when we were testing)

USE rental_system;

-- Preserve Workbench's safe-update setting and allow full-table deletes.
SET @previous_safe_updates = @@SESSION.SQL_SAFE_UPDATES;
SET SESSION SQL_SAFE_UPDATES = 0;
SET @seed_today = CURRENT_DATE();

START TRANSACTION;

-- Delete child rows before parent rows to preserve foreign-key integrity.
DELETE FROM Ratings;
DELETE FROM Rentals;
DELETE FROM Customers;
DELETE FROM Movies;

-- 15 Movies. total_copies is total inventory, not available inventory.
-- Explicit IDs
INSERT INTO Movies (movieID, title, year, description, runtime, studio, total_copies)
VALUES
    (1, 'Interstellar', 2014, 'Explorers travel through a wormhole in search of a new home for humanity.', 169, 'Paramount Pictures', 5),
    (2, 'Inception', 2010, 'A thief enters dreams to steal secrets and implant an idea.', 148, 'Warner Bros.', 3),
    (3, 'The Dark Knight', 2008, 'Batman faces the Joker as Gotham City descends into chaos.', 152, 'Warner Bros.', 2),
    (4, 'The Matrix', 1999, 'A hacker discovers that the world around him is a simulation.', 136, 'Warner Bros.', 1),
    (5, 'Arrival', 2016, 'A linguist attempts to communicate with extraterrestrial visitors.', 116, 'Paramount Pictures', 0),
    (6, 'Jurassic Park', 1993, 'A dinosaur theme park becomes dangerous when its security systems fail.', 127, 'Universal Pictures', 4),
    (7, 'Spider-Man', 2002, 'A teenager gains extraordinary abilities and learns the responsibility that comes with them.', 121, 'Columbia Pictures', 3),
    (8, 'Spider-Man', 1977, 'Peter Parker gains spider-like powers and confronts a criminal plot.', 92, 'Columbia Pictures', 2),
    (9, 'The Shawshank Redemption', 1994, 'Two prisoners form a lasting friendship while holding on to hope.', 142, 'Castle Rock Entertainment', 2),
    (10, 'The Lord of the Rings: The Fellowship of the Ring', 2001, 'A hobbit and his companions set out to destroy a powerful ring.', 178, 'New Line Cinema', 3),
    (11, 'WALL-E', 2008, 'A small waste-collecting robot embarks on a journey that could change humanity.', 98, 'Pixar', 1),
    (12, 'The Truman Show', 1998, 'A man begins to suspect that his entire life is a television show.', 103, 'Paramount Pictures', 3),
    (13, 'Finding Nemo', 2003, 'A clownfish crosses the ocean to find his missing son.', 100, 'Pixar', 4),
    (14, 'Back to the Future', 1985, 'A teenager travels into the past and must restore his own timeline.', 116, 'Universal Pictures', 2),
    (15, 'The Princess Bride', 1987, 'A young couple faces pirates, villains and other obstacles in a fairy-tale adventure.', 98, '20th Century Fox', 2);

-- 15 fictional Customers. Use email to login
INSERT INTO Customers (customerID, first_name, last_name, phone_number, email)
VALUES
    (1, 'John', 'Smith', '555-0101', 'john@example.com'),
    (2, 'Jane', 'Doe', '555-0102', 'jane@example.com'),
    (3, 'Alice', 'Johnson', '555-0103', 'alice@example.com'),
    (4, 'Daniel', 'Lee', '555-0104', 'daniel@example.com'),
    (5, 'Maya', 'Patel', '555-0105', 'maya@example.com'),
    (6, 'Noah', 'Garcia', '555-0106', 'noah@example.com'),
    (7, 'Emma', 'Wilson', '555-0107', 'emma@example.com'),
    (8, 'Lucas', 'Brown', '555-0108', 'lucas@example.com'),
    (9, 'Sophia', 'Kim', '555-0109', 'sophia@example.com'),
    (10, 'Ethan', 'Davis', '555-0110', 'ethan@example.com'),
    (11, 'Olivia', 'Chen', '555-0111', 'olivia@example.com'),
    (12, 'Liam', 'Martinez', '555-0112', 'liam@example.com'),
    (13, 'Isabella', 'Clark', '555-0113', 'isabella@example.com'),
    (14, 'Aiden', 'Taylor', '555-0114', 'aiden@example.com'),
    (15, 'Amelia', 'Moore', '555-0115', 'amelia@example.com');

-- 15 active Rentals, each representing one copy.
-- Every rental has a seven-day term; overdue rentals remain active.
-- Dates are relative to the day the seed is run.
INSERT INTO Rentals (rentalID, movieID, customerID, rental_date, due_date)
VALUES
    (1, 1, 1, DATE_SUB(@seed_today, INTERVAL 2 DAY), DATE_ADD(@seed_today, INTERVAL 5 DAY)),
    (2, 1, 1, DATE_SUB(@seed_today, INTERVAL 2 DAY), DATE_ADD(@seed_today, INTERVAL 5 DAY)),
    (3, 1, 2, DATE_SUB(@seed_today, INTERVAL 10 DAY), DATE_SUB(@seed_today, INTERVAL 3 DAY)),
    (4, 2, 2, DATE_SUB(@seed_today, INTERVAL 7 DAY), @seed_today),
    (5, 2, 3, DATE_SUB(@seed_today, INTERVAL 1 DAY), DATE_ADD(@seed_today, INTERVAL 6 DAY)),
    (6, 3, 1, DATE_SUB(@seed_today, INTERVAL 9 DAY), DATE_SUB(@seed_today, INTERVAL 2 DAY)),
    (7, 3, 4, DATE_SUB(@seed_today, INTERVAL 3 DAY), DATE_ADD(@seed_today, INTERVAL 4 DAY)),
    (8, 4, 5, DATE_SUB(@seed_today, INTERVAL 4 DAY), DATE_ADD(@seed_today, INTERVAL 3 DAY)),
    (9, 6, 6, DATE_SUB(@seed_today, INTERVAL 6 DAY), DATE_ADD(@seed_today, INTERVAL 1 DAY)),
    (10, 6, 7, DATE_SUB(@seed_today, INTERVAL 8 DAY), DATE_SUB(@seed_today, INTERVAL 1 DAY)),
    (11, 7, 8, @seed_today, DATE_ADD(@seed_today, INTERVAL 7 DAY)),
    (12, 8, 9, DATE_SUB(@seed_today, INTERVAL 5 DAY), DATE_ADD(@seed_today, INTERVAL 2 DAY)),
    (13, 9, 10, DATE_SUB(@seed_today, INTERVAL 3 DAY), DATE_ADD(@seed_today, INTERVAL 4 DAY)),
    (14, 10, 1, DATE_SUB(@seed_today, INTERVAL 1 DAY), DATE_ADD(@seed_today, INTERVAL 6 DAY)),
    (15, 11, 11, DATE_SUB(@seed_today, INTERVAL 12 DAY), DATE_SUB(@seed_today, INTERVAL 5 DAY));

-- 15 Ratings. One rating per movie/customer pair; scores are inclusive 1-10.
-- Customers can rate any movie, even one that is not currently rented.
INSERT INTO Ratings (ratingID, movieID, customerID, rating_score, review_date)
VALUES
    (1, 1, 1, 8, DATE_SUB(@seed_today, INTERVAL 5 DAY)),
    (2, 1, 2, 9, DATE_SUB(@seed_today, INTERVAL 4 DAY)),
    (3, 1, 3, 10, DATE_SUB(@seed_today, INTERVAL 3 DAY)),
    (4, 2, 2, 9, DATE_SUB(@seed_today, INTERVAL 2 DAY)),
    (5, 2, 4, 7, DATE_SUB(@seed_today, INTERVAL 1 DAY)),
    (6, 3, 1, 10, DATE_SUB(@seed_today, INTERVAL 7 DAY)),
    (7, 3, 5, 8, DATE_SUB(@seed_today, INTERVAL 6 DAY)),
    (8, 4, 6, 1, DATE_SUB(@seed_today, INTERVAL 5 DAY)),
    (9, 5, 7, 10, DATE_SUB(@seed_today, INTERVAL 4 DAY)),
    (10, 6, 6, 8, DATE_SUB(@seed_today, INTERVAL 3 DAY)),
    (11, 6, 8, 9, DATE_SUB(@seed_today, INTERVAL 2 DAY)),
    (12, 7, 9, 8, DATE_SUB(@seed_today, INTERVAL 1 DAY)),
    (13, 8, 10, 6, @seed_today),
    (14, 9, 12, 10, @seed_today),
    (15, 10, 13, 9, @seed_today);

COMMIT;

-- Restore the original connection setting.
SET SESSION SQL_SAFE_UPDATES = @previous_safe_updates;

-- Verification: expect 15 in each of the four rows.
SELECT 'Movies' AS table_name, COUNT(*) AS row_count FROM Movies
UNION ALL
SELECT 'Customers', COUNT(*) FROM Customers
UNION ALL
SELECT 'Rentals', COUNT(*) FROM Rentals
UNION ALL
SELECT 'Ratings', COUNT(*) FROM Ratings;

-- Verification: expect zero rows (no movie is over-rented).
SELECT m.movieID, m.title, m.total_copies, COUNT(r.rentalID) AS rented_copies
FROM Movies m
LEFT JOIN Rentals r ON r.movieID = m.movieID
GROUP BY m.movieID, m.title, m.total_copies
HAVING COUNT(r.rentalID) > m.total_copies;

-- Verification: expected inventory and ratings in the GUI.
-- Aggregate independently to avoid multiplying rentals by ratings.
SELECT m.movieID, m.title, m.year, m.total_copies,
       m.total_copies - COALESCE(r.rented_copies, 0) AS available_copies,
       ROUND(a.average_rating, 2) AS average_rating,
       COALESCE(a.rating_count, 0) AS rating_count
FROM Movies m
LEFT JOIN (
    SELECT movieID, COUNT(*) AS rented_copies FROM Rentals GROUP BY movieID
) r ON r.movieID = m.movieID
LEFT JOIN (
    SELECT movieID, AVG(rating_score) AS average_rating, COUNT(*) AS rating_count
    FROM Ratings GROUP BY movieID
) a ON a.movieID = m.movieID
ORDER BY m.movieID;
