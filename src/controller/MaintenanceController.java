package controller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;

import model.Maintenace;
import model.MaintenanceQueries;
import view.MaintenanceMenu;

public class MaintenanceController {

    private MaintenanceQueries mQueries;
    private MaintenanceMenu mMenu;

    public MaintenanceController(MaintenanceQueries mQueries, MaintenanceMenu mMenu) {
        this.mQueries = mQueries;
        this.mMenu = mMenu;
    }

    public void run() {

        boolean isRunning = true;
        while (isRunning) {
            int choice = mMenu.show_menu();
            switch (choice) {
                case 0 -> {
                    isRunning = false;
                    mMenu.showMsg("Exiting Vehicle Maintenance Record Management.");
                }
                case 1 -> addMaintenance();
                case 2 -> throw new UnsupportedOperationException("Unimplemented method");
                case 3 -> throw new UnsupportedOperationException("Unimplemented method");
                case 4 -> throw new UnsupportedOperationException("Unimplemented method");
                case 5 -> throw new UnsupportedOperationException("Unimplemented method");
                default -> mMenu.showMsg("ERROR", "Invalid menu option.");
            }    
        }

    }

    private void addMaintenance() {

        System.out.println();
        
        int vehicleID = mMenu.promptID();

        System.out.println();
        LocalDate maintenanceDate = mMenu.prompDate("maintenance date");

        System.out.println();
        LocalDate nextMaintenanceSched = mMenu.prompDate("next maintenace schedule");

        System.out.println();
        String type = mMenu.promptType();

        System.out.println();
        BigDecimal cost = mMenu.promptCost();

        Maintenace new_maintenace = new Maintenace(
            vehicleID, 
            maintenanceDate, 
            nextMaintenanceSched, 
            type, 
            cost
        );

        try {
            int pk = mQueries.insert(new_maintenace);
            mMenu.showMsg("Successfully created vehicle! (ID: " + pk + ")");
        }
        catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
        
    }

}