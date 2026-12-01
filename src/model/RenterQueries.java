package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class RenterQueries {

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

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private Renter toRenter(ResultSet rs) throws SQLException {
        return new Renter(
            rs.getInt("renter_id"),
            rs.getString("renter_name"),
            rs.getString("email"),
            rs.getString("contact_number"),
            rs.getString("payment_type"),
            rs.getString("license_number"),
            rs.getString("license_type")
        );
    }


    public int insert(Renter renter) throws SQLException {

        String query =
            "INSERT INTO renter " +
            "(renter_name, email, contact_number, payment_type, license_number, license_type) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)
        ) {
            s.setString(1, renter.get_name());
            s.setString(2, renter.get_email());
            s.setString(3, renter.get_contact());
            s.setString(4, renter.get_payment_type());
            s.setString(5, renter.get_license_number());
            s.setString(6, renter.get_license_type());

            int affected_rows = s.executeUpdate();

            if (affected_rows == 0) {
                throw new SQLException("Inserting renter failed, no rows affected.");
            }

            try (ResultSet keygen = s.getGeneratedKeys()) {
                if (keygen.next()) {
                    int key = keygen.getInt(1);
                    renter.set_id(key);
                    return key;
                } else {
                    throw new SQLException("Inserting renter failed, renter_id not generated.");
                }
            }
        }
    }


    public Renter select(int renter_id) throws SQLException {

        String query = "SELECT * FROM renter WHERE renter_id = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, renter_id);

            try (ResultSet rs = s.executeQuery()) {
                if (rs.next()) {
                    return toRenter(rs);
                }
            }
        }

        // Nothing was found
        return null;
    }


    public List<Renter> select_all() throws SQLException {

        List<Renter> renters = new ArrayList<>();
        String query = "SELECT * FROM renter";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
            ResultSet rs = s.executeQuery()
        ) {
            while (rs.next()) {
                renters.add(toRenter(rs));
            }
        }

        return renters;
    }


    public List<Renter> select_by_payment_type(String paymentType) throws SQLException {

        List<Renter> renters = new ArrayList<>();
        String query = "SELECT * FROM renter WHERE payment_type = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setString(1, paymentType);

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    renters.add(toRenter(rs));
                }
            }
        }

        return renters;
    }


    public boolean update(Renter renter) throws SQLException {

        String query =
            "UPDATE renter " +
            "SET renter_name = ?, email = ?, contact_number = ?, " +
            "payment_type = ?, license_number = ?, license_type = ? " +
            "WHERE renter_id = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setString(1, renter.get_name());
            s.setString(2, renter.get_email());
            s.setString(3, renter.get_contact());
            s.setString(4, renter.get_payment_type());
            s.setString(5, renter.get_license_number());
            s.setString(6, renter.get_license_type());
            s.setInt(7, renter.get_id());

            return s.executeUpdate() > 0;
        }
    }


    public boolean delete(int renter_id) throws SQLException {

        String query = "DELETE FROM renter WHERE renter_id = ?";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, renter_id);

            return s.executeUpdate() > 0;
        }
    }
}
