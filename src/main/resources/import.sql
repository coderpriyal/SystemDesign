-- Insert Movies
INSERT INTO movie (movie_id, title, language, genre, duration)
VALUES 
(gen_random_uuid(), 'Inception', 'English', 'Sci-Fi', 148),
(gen_random_uuid(), '3 Idiots', 'Hindi', 'Comedy-Drama', 170);

-- Insert Theater
INSERT INTO theater (theater_id, name, city)
VALUES 
('11111111-1111-1111-1111-111111111111', 'PVR Cinemas', 'Mumbai');

-- Insert Show
INSERT INTO show (show_id, movie_id, theater_id, show_time, screen_no)
VALUES
('33333333-3333-3333-3333-333333333333',
 (SELECT movie_id FROM movie WHERE title = 'Inception'),
 '11111111-1111-1111-1111-111111111111',
 '2025-09-20 18:30:00', 1);

-- Insert Seats for the Show
INSERT INTO seat (seat_id, show_id, seat_number, status, version) VALUES
(gen_random_uuid(), '33333333-3333-3333-3333-333333333333', 'A1', 'AVAILABLE', 0),
(gen_random_uuid(), '33333333-3333-3333-3333-333333333333', 'A2', 'AVAILABLE', 0),
(gen_random_uuid(), '33333333-3333-3333-3333-333333333333', 'A3', 'AVAILABLE', 0),
(gen_random_uuid(), '33333333-3333-3333-3333-333333333333', 'A4', 'AVAILABLE', 0),
(gen_random_uuid(), '33333333-3333-3333-3333-333333333333', 'A5', 'AVAILABLE', 0);
