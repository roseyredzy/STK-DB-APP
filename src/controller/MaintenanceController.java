package controller;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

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
                case 2 -> showAllMaintenance();
                case 3 -> showMaintenance();
                case 4 -> updateMaintenance();
                case 5 -> deleteMaintenance();
                default -> mMenu.showMsg("ERROR", "Invalid menu option.");
            }    
        }

    }

    private void deleteMaintenance() {
        int id = mMenu.promptID("delete");
        try {
            Maintenace m = mQueries.select(id);
            if (m == null) {
                mMenu.showMsg("ERROR", "No maintenance log found with ID: " + m);
                return;
            }

            mMenu.displayMaintenance(m);
            if (mMenu.promptConfirmation("Are you sure you want to delete this maintenance log?")) {
                if (mQueries.delete(id)) {
                    mMenu.showMsg("Maintenance Log ID " + id + " deleted.");
                }
            } else {
                mMenu.showMsg("Delete cancelled.");
            }
        } catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void updateMaintenance() {
        int id = mMenu.promptID("view");
        try {
            Maintenace mOld = mQueries.select(id);
            if (mOld == null) {
                mMenu.showMsg("ERROR", "No vehicle found with ID: " + id + ".");
                return;
            }

            mMenu.displayMaintenance(mOld);
            int choice = mMenu.promptUpdateChoices();
            switch (choice) {
                case 1:
                    int vehicle_id = mMenu.promptID("update");
                    if(!mQueries.check_vehicle(vehicle_id)) {
                        mMenu.showMsg("ERROR", "Vehicle ID does not exist.");
                        return ;
                    }
                    mOld.setVehicle_id(vehicle_id);
                    break;
                case 2:
                    mOld.setMaintenance_date(mMenu.prompDate("maintenance date"));
                    break;
                case 3:
                    Date mNextDate = mMenu.prompDate("next maintenance schedule");
                    if(mNextDate.toLocalDate().isBefore(mOld.getMaintenance_date().toLocalDate())) {
                        mMenu.showMsg("ERROR", "Next maintenance date should be after the current maintenance date.");
                        return;
                    }
                    mOld.setNext_maintenance(mNextDate);
                    break;
                case 4:
                    mOld.setMaintenance_type(mMenu.promptType());
                    break;
                case 5:
                    mOld.setService_cost(mMenu.promptCost());
                case 0:
                    mMenu.showMsg("Update cancelled, returning to menu.");
                    return;
                default:
                    mMenu.showMsg("Invalid option, returning to menu.");
                    return;
            }

            if (mQueries.update(mOld)) {
                mMenu.showMsg("Maintenance Log ID " + id + " updated successfully.");
            }
        }
        catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
        
    }

    private void showMaintenance() {
        int id = mMenu.promptID("view");
        try {
            Maintenace vehicle = mQueries.select(id);
            if (vehicle != null) {
                mMenu.displayMaintenance(vehicle);
            } else {
                mMenu.showMsg("ERROR", "No maintenance found with ID: " + id + ".");
            }
        }
        catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showAllMaintenance() {
        try {
            List<Maintenace> vehicles = mQueries.select_all();
            mMenu.displayAllMaintenance(vehicles);
        }
        catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void addMaintenance() {

        System.out.println();
        
        int vehicleID = mMenu.promptID();
        try {
            if(!mQueries.check_vehicle(vehicleID)) {
                mMenu.showMsg("ERROR", "Vehicle ID does not exist.");
                return;
            }
        } catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }

        System.out.println();
        Date maintenanceDate = mMenu.prompDate("maintenance date");

        System.out.println();
        Date nextMaintenanceSched = mMenu.prompDate("next maintenace schedule");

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
            mMenu.showMsg("Successfully created maintenance! (ID: " + pk + ")");
        }
        catch (SQLException e) {
            mMenu.showMsg("ERROR", e.getMessage());
        }
        
    }

}