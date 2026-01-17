CREATE TABLE IF NOT EXISTS users
(
    id BIGSERIAL PRIMARY KEY ,
    email VARCHAR(64) NOT NULL UNIQUE ,
    password VARCHAR(255) NOT NULL ,
    name VARCHAR(32) ,
    role VARCHAR(32) ,
    is_blocked BOOLEAN NOT NULL DEFAULT false
);

CREATE TABLE IF NOT EXISTS authors
(
    id BIGSERIAL PRIMARY KEY ,
    full_name VARCHAR(128) NOT NULL ,
    birth_date DATE
);

CREATE TABLE IF NOT EXISTS books
(
    id BIGSERIAL PRIMARY KEY ,
    title VARCHAR(128) NOT NULL ,
    genre VARCHAR(64),
    publication_year INT,
    total_copies INT ,
    available_copies INT ,
    status VARCHAR(32)
);

CREATE TABLE IF NOT EXISTS book_authors
(
    id BIGSERIAL PRIMARY KEY ,
    book_id BIGINT REFERENCES books (id) ON DELETE CASCADE ,
    author_id BIGINT REFERENCES authors (id) ON DELETE CASCADE ,
    UNIQUE (book_id, author_id)
);

CREATE TABLE IF NOT EXISTS rents
(
    id BIGSERIAL PRIMARY KEY ,
    user_id BIGINT NOT NULL REFERENCES users (id) ,
    book_id BIGINT NOT NULL REFERENCES books (id) ,
    issue_date DATE NOT NULL ,
    due_date DATE NOT NULL ,
    return_date DATE ,
    status VARCHAR(32)
);