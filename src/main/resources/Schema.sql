DROP TABLE IF EXISTS sports;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(255),
                       sur_name VARCHAR(255),
                       age INT
);

CREATE TABLE sports (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        sport_name VARCHAR(255),
                        sport_price INT
);