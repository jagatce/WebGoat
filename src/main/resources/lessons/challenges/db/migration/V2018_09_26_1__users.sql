--Challenge 5 - Creating tables for users
CREATE TABLE challenge_users(
  userid varchar(250),
  email varchar(30),
  password_hash varchar(256)
);

-- Replace with secure hashed passwords, for example:
-- INSERT INTO challenge_users VALUES ('larry', 'larry@webgoat.org', '<bcrypt-hash-of-larryknows>');
-- Do not store plaintext passwords.