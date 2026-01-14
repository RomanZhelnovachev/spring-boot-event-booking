--Create notifications table
CREATE TABLE notifications(
id UUID PRIMARY KEY,
status VARCHAR(10) NOT NULL CHECK(status IN('ON', 'OFF')),
created_at TIMESTAMP NOT NULL,
updated_at TIMESTAMP);

--Create users table
CREATE TABLE users(
id UUID PRIMARY KEY,
email VARCHAR(50) NOT NULL UNIQUE,
password VARCHAR(255) NOT NULL,
role VARCHAR(20) NOT NULL CHECK(role IN('USER', 'ADMIN')),
notification_id UUID,
created_at TIMESTAMP NOT NULL,
updated_at TIMESTAMP,
FOREIGN KEY(notification_id) REFERENCES notifications(id));

--Create locations table
CREATE TABLE locations(
id UUID PRIMARY KEY,
address VARCHAR(255) NOT NULL,
created_at TIMESTAMP NOT NULL,
updated_at TIMESTAMP);

--Create events table
CREATE TABLE events(
id UUID PRIMARY KEY,
name VARCHAR(100) NOT NULL,
description VARCHAR(255),
location_id UUID NOT NULL,
date_event TIMESTAMP NOT NULL,
price DECIMAL NOT NULL,
total_seats INTEGER NOT NULL,
available_seats INTEGER NOT NULL,
created_at TIMESTAMP NOT NULL,
updated_at TIMESTAMP,
FOREIGN KEY(location_id) REFERENCES locations(id));

--Create bookings table
CREATE TABLE bookings(
id UUID PRIMARY KEY,
user_id UUID NOT NULL,
status VARCHAR(50) NOT NULL CHECK(status IN('PENDING', 'CONFIRMED', 'CANCELLED')),
event_id UUID NOT NULL,
created_at TIMESTAMP NOT NULL,
updated_at TIMESTAMP,
FOREIGN KEY(user_id) REFERENCES users(id),
FOREIGN KEY(event_id) REFERENCES events(id));