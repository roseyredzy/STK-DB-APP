package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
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

    private Booking toBooking(ResultSet rs) throws SQLException {
        return new Booking(
            rs.getInt("booking_id"),
            rs.getInt("vehicle_id"),
            rs.getInt("renter_id"),
            rs.getDate("rental_start_date"),
            rs.getDate("rental_end_date"),
            rs.getString("purpose"),
            rs.getBigDecimal("rental_cost")
        );
    }

    // insert booking
    public int insert(Booking booking) throws SQLException {
        String query = 
            "INSERT INTO booking (vehicle_id, renter_id, rental_start_date, rental_end_date, purpose, rental_cost)" +
            " VALUES (?, ?, ?, ?, ?, ?)";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, booking.get_vehicle());
            s.setInt(2, booking.get_renter());
            s.setDate(3, booking.get_start());
            s.setDate(4, booking.get_end());
            s.setString(5, booking.get_purpose());
            s.setBigDecimal(6, booking.get_cost());
            s.executeUpdate();

            int affected_rows = s.executeUpdate();
            if (affected_rows == 0) {
                throw new SQLException("Inserting booking failed, no rows affected.");
            }

            try (
                ResultSet k = s.getGeneratedKeys()
            ) {
                if (k.next()) {
                    int key = k.getInt(1);
                    booking.set_id(key);
                    return key;
                } 
                else {
                    throw new SQLException("Inserting booking failed, booking_id not generated.");
                }
            }
        }   
    }

    // delete booking
    public boolean delete(int id) throws SQLException {
        String query =
            "DELETE FROM booking" +
            "WHERE booking_id=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
        ) {
            s.setInt(1, id);
            return s.executeUpdate() > 0;
        }
    }

    // update booking
    public boolean update(Booking booking) throws SQLException {
        String query = 
            "UPDATE FROM booking" +
            " SET vehicle_id=?, renter_id=?, rental_state_date=?, rental_end_date=?, purpose=?, rental_cost=?" +
            " WHERE booking_id=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
        ) {
            s.setInt(1, booking.get_vehicle());
            s.setInt(2, booking.get_renter());
            s.setDate(3, booking.get_start());
            s.setDate(4, booking.get_end());
            s.setString(5, booking.get_purpose());
            s.setBigDecimal(6, booking.get_cost());
            s.setInt(7, booking.get_id());

            return s.executeUpdate() > 0;
        }
    }

    // read all
    public List<Booking> select_all() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT * FROM booking";
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
            ResultSet rs = s.executeQuery()
        ) {
            while (rs.next()) {
                bookings.add(toBooking(rs));
            }
        }
        return bookings;
    }

    // read one
    public Booking select(int id) throws SQLException {
        String query = "SELECT * FROM booking WHERE vehicle_id=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareCall(query);
        ) {
            s.setInt(1, id);
            try (
                ResultSet rs = s.executeQuery()
            ) {
                if(rs.next()) {
                    return toBooking(rs);
                }
            }
        }
        return null;
    }

    // check if fks exist in other tables
    public boolean check_vehicle(int id) throws SQLException {
        String query = "SELECT * FROM vehicle WHERE vehicle_id=?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareCall(query);
        ) {
            s.setInt(1, id);
            try (
                ResultSet rs = s.executeQuery()
            ) {
                if(rs.next()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean check_renter(int id) throws SQLException {
        String query = "SELECT * FROM renter WHERE renter_id=?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareCall(query);
        ) {
            s.setInt(1, id);
            try (
                ResultSet rs = s.executeQuery()
            ) {
                if(rs.next()) {
                    return true;
                }
            }
        }
        return false;
    }
}