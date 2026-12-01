package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ReportQueries {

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

    public List<Object[]> getUpcomingMaintenanceReport() throws SQLException {
        List<Object[]> rows = new ArrayList<>();

        String query =
            "SELECT v.vehicle_id, v.vehicle_type, v.license_plate, v.vehicle_status, " +
            "m.maintenance_type, m.maintenance_date, m.next_maintenance, m.cost " +
            "FROM vehicle v " +
            "INNER JOIN maintenance m ON v.vehicle_id = m.vehicle_id " +
            "INNER JOIN ( " +
            "SELECT vehicle_id, MAX(log_id) AS latest_log_id " +
            "FROM maintenance " +
            "GROUP BY vehicle_id " +
            ") latest ON m.log_id = latest.latest_log_id " +
            "WHERE m.next_maintenance BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 6 MONTH) " +
            "ORDER BY m.next_maintenance ASC";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query);
            ResultSet rs = s.executeQuery()
        ) {
            while (rs.next()) {
                rows.add(new Object[] {
                    rs.getInt("vehicle_id"),
                    rs.getString("vehicle_type"),
                    rs.getString("license_plate"),
                    rs.getString("vehicle_status"),
                    rs.getString("maintenance_type"),
                    rs.getDate("maintenance_date").toLocalDate(),
                    rs.getDate("next_maintenance").toLocalDate(),
                    rs.getBigDecimal("cost")
                });
            }
        }
        return rows;
    }

    public List<Object[]> getRenterActivityReport(int year, int month) throws SQLException {
        List<Object[]> rows = new ArrayList<>();

        String query =
            "SELECT r.renter_id, r.renter_name, " +
            "COUNT(b.booking_id) AS total_bookings, " +
            "COALESCE(SUM(b.rental_cost), 0) AS total_fees " +
            "FROM renter r " +
            "LEFT JOIN booking b " +
            "ON r.renter_id = b.renter_id " +
            "AND YEAR(b.rental_start_date) = ? " +
            "AND MONTH(b.rental_start_date) = ? " +
            "GROUP BY r.renter_id, r.renter_name " +
            "ORDER BY total_fees DESC, r.renter_name ASC";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, year);
            s.setInt(2, month);

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[] {
                        rs.getInt("renter_id"),
                        rs.getString("renter_name"),
                        rs.getInt("total_bookings"),
                        rs.getBigDecimal("total_fees")
                    });
                }
            }
        }
        return rows;
    }

    public List<Object[]> getMonthlySalesReport(int month, int year) throws SQLException {
        List<Object[]> rows = new ArrayList<>();

        String query =
            "SELECT " +
            "    SUM(m.monthly_revenue) AS gross_revenue, " +
            "    COUNT(CASE WHEN t.total_bookings = 1 THEN 1 END) AS new_renters, " +
            "    COUNT(CASE WHEN t.total_bookings > 1 THEN 1 END) AS old_renters " +
            "FROM ( " +
            "    SELECT renter_id, SUM(rental_cost) AS monthly_revenue " +
            "    FROM booking " +
            "    WHERE MONTH(rental_start_date) = ? " +
            "      AND YEAR(rental_start_date) = ? " +
            "    GROUP BY renter_id " +
            ") m " +
            "JOIN ( " +
            "    SELECT renter_id, COUNT(booking_id) AS total_bookings " +
            "    FROM booking " +
            "    GROUP BY renter_id " +
            ") t ON m.renter_id = t.renter_id";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, month);
            s.setInt(2, year);

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    BigDecimal gross = rs.getBigDecimal("gross_revenue");
                    rows.add(new Object[] {
                        gross != null ? gross : BigDecimal.ZERO,
                        rs.getInt("new_renters"),
                        rs.getInt("old_renters")
                    });
                }
            }
        }
        return rows;
    }


    public List<Object[]> getMonthlyVehicleDemandReport(int month, int year) throws SQLException {
        List<Object[]> rows = new ArrayList<>();
        String query =
            "SELECT v.vehicle_type, " +
            "       COUNT(b.booking_id) AS total_bookings, " +
            "       RANK() OVER (ORDER BY COUNT(b.booking_id) DESC) AS demand_rank " +
            "FROM booking b " +
            "JOIN vehicle v ON b.vehicle_id = v.vehicle_id " +
            "WHERE YEAR(b.rental_start_date) = ? " +
            "  AND MONTH(b.rental_start_date) = ? " +
            "GROUP BY v.vehicle_type " +
            "ORDER BY total_bookings DESC";

        try (
            Connection c = getConnection();
            PreparedStatement s = c.prepareStatement(query)
        ) {
            s.setInt(1, year);
            s.setInt(2, month);

            try (ResultSet rs = s.executeQuery()) {
                while (rs.next()) {
                    rows.add(new Object[] {
                        rs.getString("vehicle_type"),
                        rs.getInt("total_bookings"),
                        rs.getInt("demand_rank")
                    });
                }
            }
        }

        return rows;
    }

}
