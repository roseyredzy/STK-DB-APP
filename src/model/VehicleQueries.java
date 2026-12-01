package model;

import java.io.FileInputStream;
import java.io.IOException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class VehicleQueries {
    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    /*
    NOTE: use static blocks if u wanna do this in ur own query classes ! ! !
    basically it runs once on the first instance of this class, and can only
    update static variables.
     */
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

    private Vehicle toVehicle(ResultSet rs) throws SQLException {
        return new Vehicle(
            rs.getInt("vehicle_id"),
            rs.getString("vehicle_type"),
            rs.getInt("capacity"),
            rs.getString("license_plate"),
            rs.getString("vehicle_status"),
            rs.getBigDecimal("rate")
        );
    }

    // CREATE
    public int insert(Vehicle vehicle) throws SQLException {
        String query =
            "INSERT INTO vehicle (vehicle_type, capacity, " +
            "license_plate, vehicle_status, rate)" + 
            " VALUES (?, ?, ?, ?, ?)";

        /* 
        try-with-resources closes connection automatically, do it
        + preparedstatement is cleaner than statement
        Cuz it prevents people from just executing SQL statements via input
        */ 
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)
        ) {
            s.setString(1, vehicle.get_type());
            s.setInt(2, vehicle.get_capacity());
            s.setString(3, vehicle.get_license_plate());
            s.setString(4, vehicle.get_status());
            s.setBigDecimal(5, vehicle.get_rate());
            
            int affected_rows = s.executeUpdate();
            if (affected_rows == 0) {
                throw new SQLException("Inserting vehicle failed, no rows affected.");
            }

            try (
                ResultSet keygen = s.getGeneratedKeys()
            ) {
                if (keygen.next()) {
                    int key = keygen.getInt(1);
                    vehicle.set_id(key); 
                    return key;
                } 
                else {
                    throw new SQLException("Inserting vehicle failed, vehicle_id not generated.");
                }
            }
        }
    }

    // READ (by id)
    public Vehicle select(int vehicle_id) throws SQLException {
        String query = "SELECT * FROM vehicle WHERE vehicle_id = ?";
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
        ) {
            s.setInt(1, vehicle_id);
            try (
                ResultSet rs = s.executeQuery()
            ) {
                if(rs.next()) {
                    return toVehicle(rs);
                }
            }
        }
        // if not found
        return null;
    }


    // READ (all)
    public List<Vehicle> select_all() throws SQLException {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = "SELECT * FROM vehicle";
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
            ResultSet rs = s.executeQuery()
        ) {
            while (rs.next()) {
                vehicles.add(toVehicle(rs));
            }
        }
        return vehicles;
    }

    // UPDATE
    public boolean update(Vehicle vehicle) throws SQLException {
        String query = 
            "UPDATE vehicle " +
            "SET vehicle_type = ?, capacity = ?, license_plate = ?, " +
            "vehicle_status = ?, rate = ? " +
            "WHERE vehicle_id = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setString(1, vehicle.get_type());
            s.setInt(2, vehicle.get_capacity());
            s.setString(3, vehicle.get_license_plate());
            s.setString(4, vehicle.get_status());
            s.setBigDecimal(5, vehicle.get_rate());
            s.setInt(6, vehicle.get_id());

            return s.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean delete(int vehicle_id) throws SQLException {
        String query = "DELETE FROM vehicle WHERE vehicle_id = ?";
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, vehicle_id);
            return s.executeUpdate() > 0;
        }
    }

    public List<Vehicle> getByStatus(String status) throws SQLException {
        List<Vehicle> vehicles = new ArrayList<>();
        String query = 
            "SELECT vehicle_id, vehicle_type, capacity, license_plate, vehicle_status, rate " +
            "FROM vehicle WHERE vehicle_status = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setString(1, status);
            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    vehicles.add(toVehicle(rs));
                }
            }
        }
        return vehicles;
    }
}
