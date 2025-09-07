# Hotel Booking System

This is a console-based Hotel Booking System developed in Java using SQL for database management. It allows adding bookings and viewing all reservations.

## Features
- Add guest bookings with name and room number
- View all bookings
- Persistent storage using MySQL database

## Requirements
- Java JDK 8 or above
- MySQL server
- JDBC connector for MySQL

## Instructions
1. Import the `hotel_booking_db.sql` into your MySQL server.
2. Update the database connection in `HotelBookingSystem.java` if needed.
3. Compile and run the Java program:
   ```
   javac src/HotelBookingSystem.java
   java src/HotelBookingSystem
   ```
