CREATE DATABASE IF NOT EXISTS jubamanagement;
USE jubamanagement;

CREATE TABLE events (
    event_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category ENUM('Cultural','Sports','Educational','Community Service'),
    date_time DATETIME,
    venue VARCHAR(100),
    capacity INT,
    current_registrations INT DEFAULT 0,
    status ENUM('Active','Full','Cancelled','Completed'),
    organizer_name VARCHAR(100)
);

CREATE TABLE participants (
    participant_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20)
);

CREATE TABLE registrations (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    event_id INT,
    participant_id INT,
    registration_timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (event_id) REFERENCES events(event_id),
    FOREIGN KEY (participant_id) REFERENCES participants(participant_id)
);

INSERT INTO events (name, category, date_time, venue, capacity, current_registrations, status, organizer_name)
VALUES
('Cultural Fair', 'Cultural', '2025-11-20 10:00:00', 'Community Hall', 100, 10, 'Active', 'John Doe'),
('Sports Day', 'Sports', '2025-12-05 09:00:00', 'Stadium', 200, 45, 'Active', 'Mary Smith');
