CREATE TABLE access_control_users(
  username varchar(40),
  password_hash varchar(60),
  admin boolean
);

INSERT INTO access_control_users VALUES ('Tom', '$2b$12$hashedTom', false);
INSERT INTO access_control_users VALUES ('Jerry', '$2b$12$hashedJerry', true);
INSERT INTO access_control_users VALUES ('Sylvester', '$2b$12$hashedSylvester', false);