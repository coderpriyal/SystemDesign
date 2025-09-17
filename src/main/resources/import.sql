-- -- Users
-- INSERT INTO users (name, email, password_hash) 
-- VALUES ('Priyal', 'priyal@example.com', 'hashedpass');

-- -- Movies
-- INSERT INTO movie (title, language, genre, duration)
-- VALUES 
-- ('Inception', 'English', 'Sci-Fi', 148),
-- ('3 Idiots', 'Hindi', 'Comedy/Drama', 171),
-- ('Avengers: Endgame', 'English', 'Action', 181);

-- -- Theaters
-- INSERT INTO theater (name, city)
-- VALUES 
-- ('PVR Phoenix', 'Mumbai'),
-- ('INOX R City', 'Mumbai'),
-- ('Cinepolis Seawoods', 'Navi Mumbai');

-- -- Shows
-- INSERT INTO show_table (movie_id, theater_id, show_time, screen_no)
-- VALUES
-- (1, 1, '2025-09-18 18:30:00', 1),
-- (2, 1, '2025-09-18 21:30:00', 2),
-- (3, 2, '2025-09-18 19:00:00', 1),
-- (1, 3, '2025-09-19 20:00:00', 1);

-- -- Seats (for show_id=1)
-- INSERT INTO seat (show_id, seat_number, status)
-- VALUES
-- (1, 'A1', 'AVAILABLE'),
-- (1, 'A2', 'AVAILABLE'),
-- (1, 'A3', 'AVAILABLE'),
-- (1, 'B1', 'AVAILABLE'),
-- (1, 'B2', 'AVAILABLE');
