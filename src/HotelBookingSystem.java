package src;

import java.sql.*;
import java.util.Scanner;

public class HotelBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_booking", "root", "password");
            Statement stmt = conn.createStatement();
            
            System.out.println("Welcome to Hotel Booking System");
            System.out.println("1. Add Booking\n2. View Bookings\n3. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.print("Enter guest name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int room = sc.nextInt();
                    stmt.executeUpdate("INSERT INTO bookings (guest_name, room_number) VALUES ('" + name + "', " + room + ")");
                    System.out.println("Booking added successfully.");
                    break;
                case 2:
                    ResultSet rs = stmt.executeQuery("SELECT * FROM bookings");
                    while(rs.next()) {
                        System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("guest_name") + ", Room: " + rs.getInt("room_number"));
                    }
                    break;
                case 3:
                    System.out.println("Exiting system.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            conn.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
