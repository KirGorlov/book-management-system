INSERT INTO users (email, password, name, role, is_blocked)
VALUES
    ('admin@library.com', '$2a$10$adminhash', 'Admin', 'ADMIN', false),
    ('user1@mail.com', '$2a$10$user1hash', 'Ivan Ivanov', 'USER', false),
    ('user2@mail.com', '$2a$10$user2hash', 'Petr Petrov', 'USER', true);

INSERT INTO authors (full_name, birth_date)
VALUES
    ('George Orwell', '1903-06-25'),
    ('Fyodor Dostoevsky', '1821-11-11'),
    ('J. K. Rowling', '1965-07-31');

INSERT INTO books (title, genre, publication_year, total_copies, available_copies, status)
VALUES
    ('1984', 'Dystopia', 1949, 3, 1, 'AVAILABLE'),
    ('Crime and Punishment', 'Classic', 1866, 2, 0, 'UNAVAILABLE'),
    ('Harry Potter and the Philosopher''s Stone', 'Fantasy', 1997, 5, 5, 'AVAILABLE');

INSERT INTO book_authors (book_id, author_id)
VALUES
    (1, 1),
    (2, 2),
    (3, 3);

INSERT INTO rents (user_id, book_id, issue_date, due_date, return_date, status)
VALUES
    (2, 1, current_date - 5, current_date + 5, NULL, 'ISSUED'),
    (2, 2, current_date - 20, current_date - 5, NULL, 'OVERDUE'),
    (2, 3, current_date - 15, current_date - 5, current_date - 3, 'RETURNED');