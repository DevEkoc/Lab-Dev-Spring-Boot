DROP DATABASE lab_dev_spring_boot;
CREATE DATABASE lab_dev_spring_boot;

-- CREATE TYPE LOCALISATION AS (latitude DOUBLE PRECISION, longitude DOUBLE PRECISION);

CREATE TABLE city (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE stop (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    city_id INT NOT NULL,
    FOREIGN KEY (city_id) REFERENCES city(id)
);

CREATE TABLE usr (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    city_id INT NOT NULL,
    FOREIGN KEY (city_id) REFERENCES city(id)
);

CREATE TABLE report (
    id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    type VARCHAR(255) NOT NULL, -- Enum en java
    description VARCHAR(255) NOT NULL,
    status VARCHAR(255) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    user_id INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES usr(id)
);

CREATE INDEX idx_email_user ON usr(email);
CREATE INDEX idx_name_stop ON stop(name);
CREATE INDEX idx_name_city ON city(name);
CREATE INDEX idx_type_report ON report(type);
CREATE INDEX idx_type_status ON report(status);
CREATE INDEX idx_latitude_stop ON stop(latitude);
CREATE INDEX idx_longitude_stop ON stop(longitude);
CREATE INDEX idx_latitude_report ON report(latitude);
CREATE INDEX idx_longitude_report ON report(longitude);