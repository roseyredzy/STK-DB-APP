package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class BookingQueries {
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;
    static {
        Properties env = new Properties();
        try (FileInputStream fis = new FileInputStream(".env")) {
            env.load(fis);
        } catch (IOException e) {
            throw new RuntimeException(
                ".env file not found for connection credentials." +
                "\nError message: " + e.getMessage()
            );
        }

        URL = env.getProperty("URL");
        USER = env.getProperty("USER");
        PASSWORD = env.getProperty("PASS");
    }

    // connects to the local db
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insert(Booking booking) throws SQLException {
        String query = 
            "INSERT INTO booking (booking_id, vehicle_id, renter_id, rental_start_date, rental_end_date, purpose, rental_cost)" +
            " VALUES (?, ?, ?, ?, ?, ?, ?)";

        /* 
        try-with-resources closes connection automatically, do it
        + preparedstatement is cleaner than statement
        Cuz it prevents people from just executing SQL statements via input
        */ 
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, booking.get_id());
            s.setInt(2, booking.get_vehicle());
            s.setInt(3, booking.get_renter());
            s.setDate(4, booking.get_start());
            s.setDate(5, booking.get_end());
            s.setString(6, booking.get_purpose());
            s.setBigDecimal(7, booking.get_cost());
            s.executeUpdate();
        }   
    }
}