CREATE TABLE users
(
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(500) NOT NULL,
    email VARCHAR(254) NOT NULL
);

CREATE TABLE authorities (
    user_id BIGINT NOT NULL REFERENCES users(id),
    authority VARCHAR(50) NOT NULL
);

CREATE UNIQUE INDEX ix_auth_username ON authorities (user_id,authority);

-- Для ускорения поиска по логину, тк, hash дает наибольшее ускорения при поиске на равенство
CREATE INDEX ON users USING hash(username);
