package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class MaintenanceQueries {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;


    static {
        Properties env = new Properties();

        try (FileInputStream fis = new FileInputStream(".env")) {
            env.load(fis);
        } 
        catch (IOException e) {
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

    
    public int insert(Maintenace m) throws SQLException {

        String query =
        "INSERT INTO maintenance (vehicle_id, maintenance_date, " +
            "next_maintenance, maintenance_type, cost)" + 
            " VALUES (?, ?, ?, ?, ?)";

        Connection c = null;
        try {
            c = getConnection();
            c.setAutoCommit(false); // Start transaction

            int generatedKey;

            try (
                PreparedStatement s = c.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)

            ) {
                s.setInt(1, m.getVehicle_id());
                s.setDate(2, m.getMaintenance_date());
                s.setDate(3, m.getNext_maintenance());
                s.setString(4, m.getMaintenance_type());
                s.setBigDecimal(5, m.getService_cost());

                int affected_rows = s.executeUpdate();
                if (affected_rows == 0) {
                    throw new SQLException("Inserting maintenance log failed, no rows affected.");
                }

                try (ResultSet k = s.getGeneratedKeys()) {
                    if (k.next()) {
                        generatedKey = k.getInt(1);
                    } else {
                        throw new SQLException("Inserting maintenance log failed, booking_id not generated.");
                    }
                }
            }

            c.commit();
            m.setLog_id(generatedKey);
            return generatedKey;
        }
        catch (SQLException e) {
            if (c != null) {
                try {
                    c.rollback(); 
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
            }
            throw e;
        }
        finally {
            if (c != null) {
                try {
                    c.setAutoCommit(true);
                    c.close();
                } catch (SQLException ignored) {}
            }
        }
        
    }

    private Maintenace toMaintenance(ResultSet rs) throws SQLException {
        return new Maintenace(
            rs.getInt("log_id"),
            rs.getInt("vehicle_id"),
            rs.getDate("maintenance_date"),
            rs.getDate("next_maintenance"),
            rs.getString("maintenance_type"),
            rs.getBigDecimal("cost")
        );
    }

    public List<Maintenace> select_all() throws SQLException {
        List<Maintenace> m = new ArrayList<>();
        String query = "SELECT * FROM maintenance";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
            ResultSet rs = s.executeQuery()
        ) {
            while (rs.next()) {
                m.add(toMaintenance(rs));
            }
        }
        return m;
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


    public Maintenace select(int id)  throws SQLException{
        String query = "SELECT * FROM maintenance WHERE log_id=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareCall(query);
        ) {
            s.setInt(1, id);
            try (
                ResultSet rs = s.executeQuery()
            ) {
                if(rs.next()) {
                    return toMaintenance(rs);
                }
            }
        }
        return null;
    }


    public boolean update(Maintenace m) throws SQLException {
        String query = 
            "UPDATE FROM maintenance" +
            " SET vehicle_id=?, maintenance_date=?, next_maintenance=?, maintenance_type=?, cost=?" +
            " WHERE maintenance=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
        ) {
            s.setInt(1, m.getVehicle_id());
            s.setDate(2, m.getMaintenance_date());
            s.setDate(3, m.getNext_maintenance());
            s.setString(4, m.getMaintenance_type());
            s.setBigDecimal(5, m.getService_cost());

            return s.executeUpdate() > 0;
        }
    }


    public boolean delete(int id) throws SQLException {
        String query =
            "DELETE FROM maintenance" +
            "WHERE maintenance_id=?";
        
        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
        ) {
            s.setInt(1, id);
            return s.executeUpdate() > 0;
        }
    }
    
}
