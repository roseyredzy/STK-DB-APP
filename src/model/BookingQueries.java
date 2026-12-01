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
        String insertBookingQuery = 
            "INSERT INTO booking (vehicle_id, renter_id, rental_start_date, rental_end_date, purpose, rental_cost)" +
            " VALUES (?, ?, ?, ?, ?, ?)";
        String updateVehicleQuery = 
            "UPDATE vehicle SET vehicle_status = 'Booked' WHERE vehicle_id = ?";

        Connection c = null;
        try {
            c = getConnection();
            c.setAutoCommit(false); // Start transaction

            int generatedKey;

            try (PreparedStatement s = c.prepareStatement(insertBookingQuery, Statement.RETURN_GENERATED_KEYS)) {
                s.setInt(1, booking.get_vehicle());
                s.setInt(2, booking.get_renter());
                s.setDate(3, booking.get_start());
                s.setDate(4, booking.get_end());
                s.setString(5, booking.get_purpose());
                s.setBigDecimal(6, booking.get_cost());

                int affected_rows = s.executeUpdate();
                if (affected_rows == 0) {
                    throw new SQLException("Inserting booking failed, no rows affected.");
                }

                try (ResultSet k = s.getGeneratedKeys()) {
                    if (k.next()) {
                        generatedKey = k.getInt(1);
                    } else {
                        throw new SQLException("Inserting booking failed, booking_id not generated.");
                    }
                }
            }

            // set vehicle to booked
            try (PreparedStatement vStmt = c.prepareStatement(updateVehicleQuery)) {
                vStmt.setInt(1, booking.get_vehicle());
                int updatedVehicles = vStmt.executeUpdate();
                if (updatedVehicles == 0) {
                    throw new SQLException("Updating vehicle status failed, vehicle_id not found.");
                }
            }

            c.commit();
            booking.set_id(generatedKey);
            return generatedKey;

        } catch (SQLException e) {
            if (c != null) {
                try {
                    c.rollback(); // Undo booking insert if vehicle update fails
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
            }
            throw e;
        } finally {
            if (c != null) {
                try {
                    c.setAutoCommit(true);
                    c.close();
                } catch (SQLException ignored) {}
            }
        }
    }

    // delete booking
    public boolean delete(int id) throws SQLException {
        String selectVehicleQuery = "SELECT vehicle_id FROM booking WHERE booking_id = ?";
        String deleteBookingQuery = "DELETE FROM booking WHERE booking_id = ?";
        String updateVehicleQuery = "UPDATE vehicle SET vehicle_status = 'Available' WHERE vehicle_id = ?";

        Connection c = null;
        try {
            c = getConnection();
            c.setAutoCommit(false); // Start transaction

            // find vehicle
            int vehicleId;
            try (PreparedStatement selectStmt = c.prepareStatement(selectVehicleQuery)) {
                selectStmt.setInt(1, id);
                try (ResultSet rs = selectStmt.executeQuery()) {
                    if (rs.next()) {
                        vehicleId = rs.getInt("vehicle_id");
                    } else {
                        c.rollback();
                        return false; // Booking ID did not exist
                    }
                }
            }

            // delete booking
            try (PreparedStatement deleteStmt = c.prepareStatement(deleteBookingQuery)) {
                deleteStmt.setInt(1, id);
                if (deleteStmt.executeUpdate() == 0) {
                    c.rollback();
                    return false;
                }
            }

            // vehicle to available
            try (PreparedStatement updateStmt = c.prepareStatement(updateVehicleQuery)) {
                updateStmt.setInt(1, vehicleId);
                updateStmt.executeUpdate();
            }

            c.commit();
            return true;

        } catch (SQLException e) {
            if (c != null) {
                try {
                    c.rollback(); // Undo delete if vehicle status update fails
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
            }
            throw e;
        } finally {
            if (c != null) {
                try {
                    c.setAutoCommit(true);
                    c.close();
                } catch (SQLException ignored) {}
            }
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
    public List<Booking> select_all(String purpose) throws SQLException {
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

    public List<Booking> select_by_purpose(String purpose) throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT * FROM booking WHERE purpose=?";
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setString(1, purpose);
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    bookings.add(toBooking(rs));
                }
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

    public boolean is_vehicle_available(int id) throws SQLException {
        String query = "SELECT 1 FROM vehicle WHERE vehicle_id = ? AND vehicle_status = 'Available' LIMIT 1";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, id);
            try (ResultSet rs = s.executeQuery()) {
                return rs.next();
            }
        }
    }
    
}