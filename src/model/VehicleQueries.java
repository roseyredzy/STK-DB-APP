package model;

import java.io.File;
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
    // i recommend just copy pasting this for all the query classes tho

    // connects to the local db
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // CREATE
    public void insert(Vehicle vehicle) throws SQLException {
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
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, vehicle.get_id());
            s.setString(2, vehicle.get_type());
            s.setInt(3, vehicle.get_capacity());
            s.setString(4, vehicle.get_license_plate());
            s.setString(5, vehicle.get_status());
            s.setBigDecimal(6, vehicle.get_rate());
            
            int affected_rows = s.executeUpdate();
            if (affected_rows == 0) {
                throw new SQLException("Inserting vehicle failed, no rows affected.");
            }
        }
    }

    /*
    // READ
    public List<Vehicle> select() throws SQLException {
        
    }

    // READ (all)
    public List<Vehicle> select_all() throws SQLException {

    }

    // UPDATE
    public void update() throws SQLException {
        
    }

    // DELETE
    public void delete() throws SQLException {
        
    }
    */
}
