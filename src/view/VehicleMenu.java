package view;

import java.math.BigDecimal;
import java.util.List;

import model.Vehicle;

public class VehicleMenu extends BaseView {

    public int show_menu() {
        showHeader("VEHICLE RECORD MANAGEMENT");
        System.out.println("[1] Add New Vehicle");
        System.out.println("[2] View All Vehicles");
        System.out.println("[3] Find Vehicle by ID");
        System.out.println("[4] View Vehicle by Status");
        System.out.println("[5] Update Vehicle");
        System.out.println("[6] Delete Vehicle");
        System.out.println("[0] Back / Exit");
        return promptInt("Select an option: ");
    }

    public int promptUpdateChoices() {
        System.out.println("\nField List:");
        System.out.println("[1] Type");
        System.out.println("[2] Capacity");
        System.out.println("[3] License Plate");
        System.out.println("[4] Status");
        System.out.println("[5] Rate");
        System.out.println("[0] Cancel");
        return promptInt("Choose an attribute (0-5): ");
    }

    public int promptID(String action) {
        return promptInt("Enter vehicle ID to " + action + ": ");
    }

    public String promptType() {
        while (true) {
            System.out.println("Select type:");
            System.out.println("1. Four-Seater  2. Six-Seater  3. Van");
            String choice = promptString("Choice (1-3): ");
            switch (choice) {
                case "1": return "Four-Seater";
                case "2": return "Six-Seater";
                case "3": return "Van";
                default: showMsg(
                    "ERROR",
                    "Invalid choice. Please enter 1, 2, or 3."
                );
            }
        }
    }

    public int promptCapacity() {
        return promptInt("Enter vehicle capacity: ");
    }

    public String promptLicensePlate() {
        return promptString("Enter vehicle license plate: ");
    }

    public String promptStatus() {
        while (true) {
            System.out.println("Select status:"); 
            System.out.println("1. Booked  2. Available  3. Decommissioned  4. Under Maintenance");
            String choice = promptString("Choice (1-4): ");
            switch (choice) {
                case "1": return "Booked";
                case "2": return "Available";
                case "3": return "Decommissioned";
                case "4": return "Under Maintenance";
                default: showMsg(
                    "ERROR",
                    "Invalid choice. Please enter 1, 2, 3, or 4."
                );
            }
        }
    }

    public BigDecimal promptRate() {
        return promptDecimal("Enter vehicle daily rate (PHP): ");
    }

    public void displayVehicle(Vehicle v) {
        System.out.println("\n--- Vehicle Details ---");
        System.out.println("ID       : " + v.get_id());
        System.out.println("Type     : " + v.get_type());
        System.out.println("Capacity : " + v.get_capacity() + " pax");
        System.out.println("Plate    : " + v.get_license_plate());
        System.out.println("Status   : " + v.get_status());
        System.out.printf("Rate     : PHP %,.2f per day%n", v.get_rate());
    }

    public void displayAllVehicles(List<Vehicle> vehicles) {
        System.out.println("\n--- Vehicle Directory ---");
        if (vehicles == null || vehicles.isEmpty()) {
            showMsg("No vehicles found in the database.");
            return;
        }

        String divider = "+------+--------------+----------+--------------+-------------------+--------------+";
        System.out.println(divider);
        System.out.printf(
            "| %-4s | %-12s | %-8s | %-12s | %-17s | %-12s |%n",
            "ID", "Type", "Capacity", "Plate", "Status", "Rate (PHP)"
        );
        System.out.println(divider);

        for (Vehicle v : vehicles) {
            System.out.printf(
                "| %-4d | %-12s | %-8d | %-12s | %-17s | %,12.2f |%n",
                v.get_id(), v.get_type(), v.get_capacity(),
                v.get_license_plate(), v.get_status(), v.get_rate()
            );
        }

        System.out.println(divider);
    }

}