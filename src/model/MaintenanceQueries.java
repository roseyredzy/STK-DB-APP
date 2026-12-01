package model;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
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

    
    public int insert(Maintenace new_maintenance) throws SQLException {

        String query =
        "INSERT INTO maintenance (vehicle_id, maintenance_date, " +
            "next_maintenance, maintenance_type, cost)" + 
            " VALUES (?, ?, ?, ?, ?)";

        // try {
        //     Connection c = getConnection();

        // }

        return 0;
    }
    
}
