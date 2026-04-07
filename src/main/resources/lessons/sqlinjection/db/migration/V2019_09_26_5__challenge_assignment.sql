CREATE TABLE sql_challenge_users(
  userid varchar(250),
  email varchar(30),
  password_hash varchar(60)
);

-- Hash the passwords with a proper password-hashing function in your application code before inserting, e.g.:
INSERT INTO sql_challenge_users VALUES ('larry', 'larry@webgoat.org', '$2b$10$VtysdjkHKOT3i6d...');
INSERT INTO sql_challenge_users VALUES ('tom', 'tom@webgoat.org', '$2b$10$8XYSGI8ffMdG...');
INSERT INTO sql_challenge_users VALUES ('alice', 'alice@webgoat.org', '$2b$10$1LL0YrMa....');
INSERT INTO sql_challenge_users VALUES ('eve', 'eve@webgoat.org', '$2b$10$zj88uUEEr..');