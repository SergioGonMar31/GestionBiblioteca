DROP USER IF EXISTS 'biblioteca'@'localhost';
CREATE USER IF NOT EXISTS 'biblioteca'@'localhost' IDENTIFIED BY 'biblioteca12340!';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE ON biblioteca.* TO 'biblioteca'@'localhost';
FLUSH PRIVILEGES;

DROP DATABASE IF EXISTS biblioteca;
CREATE DATABASE IF NOT EXISTS biblioteca;