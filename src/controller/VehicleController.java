package controller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import model.Vehicle;
import model.VehicleQueries;

import view.VehicleMenu;

public class VehicleController {
    private VehicleQueries vQuerier;
    private VehicleMenu vMenu;

    public VehicleController(VehicleQueries vQuerier, VehicleMenu vMenu) {
        this.vQuerier = vQuerier;
        this.vMenu = vMenu;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = vMenu.show_menu();
            switch (choice) {
                case 1: addVehicle(); break;
                case 2: showAllVehicles(); break;
                case 3: showVehicle(); break;
                case 4: showByStatus(); break;
                case 5: updateVehicle(); break;
                case 6: deleteVehicle(); break;
                case 0:
                    running = false;
                    vMenu.showMsg("Exiting Vehicle Record Management.");
                    break;
                default:
                    vMenu.showMsg("ERROR", "Invalid menu option.");
            }
        }
    }

    private void addVehicle() {
        String type = vMenu.promptType();
        int capacity = vMenu.promptCapacity();
        String raw_plate = vMenu.promptLicensePlate();
        String status = vMenu.promptStatus();
        BigDecimal rate = vMenu.promptRate();

        if (capacity <= 0) {
            vMenu.showMsg("ERROR", "Capacity should be greater than zero.");
            return;
        }

        String regex = "^[A-Z]{3}[- ]?[0-9]{3,4}$";
        if (raw_plate.length() > 8) {
            vMenu.showMsg("ERROR", "License plate should not exceed 7 characters.");
            return;
        }
        else if (!raw_plate.matches(regex)) {
            vMenu.showMsg("ERROR", "License plate should follow proper format. (XXX ### or XXX ####)");
            return;
        }
        String plate = raw_plate.replaceAll("[- ]", "");

        if (rate.compareTo(BigDecimal.ZERO) <= 0) {
            vMenu.showMsg("ERROR", "Rate should be greater than zero.");
            return;
        }

        Vehicle new_vehicle = new Vehicle(type, capacity, plate, status, rate);

        try {
            int pk = vQuerier.insert(new_vehicle);
            vMenu.showMsg("Successfully created vehicle! (ID: " + pk + ")");
        }
        catch (SQLException e) {
            vMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showVehicle() {
        int id = vMenu.promptID("view");
        try {
            Vehicle vehicle = vQuerier.select(id);
            if (vehicle != null) {
                vMenu.displayVehicle(vehicle);
            } else {
                vMenu.showMsg("ERROR", "No vehicle found with ID: " + id + ".");
            }
        }
        catch (SQLException e) {
            vMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showAllVehicles() {
        try {
            List<Vehicle> vehicles = vQuerier.select_all();
            vMenu.displayAllVehicles(vehicles);
        }
        catch (SQLException e) {
            vMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void updateVehicle() {
        int id = vMenu.promptID("view");
        try {
            Vehicle vOld = vQuerier.select(id);
            if (vOld == null) {
                vMenu.showMsg("ERROR", "No vehicle found with ID: " + id + ".");
                return;
            }

            vMenu.displayVehicle(vOld);
            int choice = vMenu.promptUpdateChoices();
            switch (choice) {
                case 1:
                    vOld.set_type(vMenu.promptType());
                    break;
                case 2:
                    int capacity = vMenu.promptCapacity();
                    if (capacity <= 0) {
                        vMenu.showMsg("ERROR", "Capacity should be greater than zero.");
                        return;
                    }
                    vOld.set_capacity(capacity);
                    break;
                case 3:
                    String raw_plate = vMenu.promptLicensePlate();
                    String regex = "^[A-Z]{3}[- ]?[0-9]{3,4}$";
                    if (raw_plate.length() > 8) {
                        vMenu.showMsg("ERROR", "License plate should not exceed 7 characters.");
                        return;
                    }
                    else if (!raw_plate.matches(regex)) {
                        vMenu.showMsg("ERROR", "License plate should follow proper format. (XXX ### or XXX ####)");
                        return;
                    }
                    String plate = raw_plate.replaceAll("[- ]", "");
                    vOld.set_license_plate(plate);
                    break;
                case 4:
                    vOld.set_status(vMenu.promptStatus());
                    break;
                case 5:
                    BigDecimal rate = vMenu.promptRate();
                    if (rate.compareTo(BigDecimal.ZERO) <= 0) {
                        vMenu.showMsg("ERROR", "Rate should be greater than zero.");
                        return;
                    }
                    vOld.set_rate(rate);
                    break;
                case 0:
                    vMenu.showMsg("Update cancelled, returning to menu.");
                    return;
                default:
                    vMenu.showMsg("Invalid option, returning to menu.");
                    return;
            }

            if (vQuerier.update(vOld)) {
                vMenu.showMsg("Vehicle ID " + id + " updated successfully.");
            }
        }
        catch (SQLException e) {
            vMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void deleteVehicle() {
        int id = vMenu.promptID("delete");
        try {
            Vehicle vehicle = vQuerier.select(id);
            if (vehicle == null) {
                vMenu.showMsg("ERROR", "No vehicle found with ID: " + id);
                return;
            }
            
            vMenu.displayVehicle(vehicle);
            if (vMenu.promptConfirmation("Are you sure you want to delete this vehicle?")) {
                if (vQuerier.delete(id)) {
                    vMenu.showMsg("Vehicle ID " + id + " deleted.");
                }
            } else {
                vMenu.showMsg("Delete cancelled.");
            }
        }
        catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                vMenu.showMsg("ERROR", "Cannot delete: This record is still referenced by existing bookings or maintenance logs.");
            }
            else {
                vMenu.showMsg("ERROR", e.getMessage());
            }
        }
    }

    private void showByStatus() {
        String status = vMenu.promptStatus();
        try {
            List<Vehicle> filteredVehicles = vQuerier.getByStatus(status);
            if (filteredVehicles.isEmpty()) {
                vMenu.showMsg("ERROR", "No vehicles found with status: " + status);
            } else {
                vMenu.displayAllVehicles(filteredVehicles);
            }
        }
        catch (SQLException e) {
            vMenu.showMsg("ERROR", e.getMessage());
        }
    }

}