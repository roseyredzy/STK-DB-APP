package view;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import model.Maintenace;

public class MaintenanceMenu extends BaseView {

    public int show_menu() {

        showHeader("VEHICLE MAINTENACE RECORD MANAGEMENT");

        System.out.println(
            "\n" +
            "[1] Add New Maintenace Log\n" +
            "[2] View all Maintenace Logs\n" +
            "[3] Find Maintenace Log by ID\n" +
            "[4] Update Maintenace Log\n" +
            "[5] Delete Maintenace Log\n" +
            "[0] Back / Exit\n"
        );

        return promptInt("Select an option: ");

    }
    

    public int promptID() {
        return promptInt("Enter vehicle ID: ");
    }

    public int promptID(String action) {
        return promptInt("Enter maintenance log ID to " + action + ": ");
    }
    
    public String promptType() {

        while (true) {
            System.out.println("Select type:");
            System.out.println("1. Preventative  2. Corrective  3. Predictive");
            String choice = promptString("Choice (1-3): ");
            switch (choice) {
                case "1": return "Preventative";
                case "2": return "Corrective";
                case "3": return "Predictive";
                default: showMsg("ERROR", "Invalid choice. Please enter 1, 2, or 3.");
            }
        }

    }


    public Date prompDate(String prompt) {
        return Date.valueOf(super.promptDate(prompt));
    }


    public BigDecimal promptCost() {
        while (true) {
            BigDecimal cost = promptDecimal("Enter maintenance cost (PHP): ");

            if (cost.compareTo(BigDecimal.ZERO) <= 0) {
                showMsg("ERROR", "Cost should be greater than zero.");
                continue;
            }

            return cost;
        }
    }


    // public void displayAllMaintenance() {
    public void displayAllMaintenance(List<Maintenace> maintenaces) {
        System.out.println("\n--- Maintenance Log Directory ---");
        if (maintenaces == null || maintenaces.isEmpty()) {
            showMsg("No maintenance logs found in the database.");
            return;
        }

        String divider = "+--------+------------+------------------+-----------------------+--------------+--------------+";
        System.out.println(divider);
        System.out.printf(
            "| Log ID | Vehicle ID | Maintenance Date | Next Maintenance Date | Type         | Cost         |\n",
            "Log ID", "", "", "", "Type", ""
        );
        System.out.println(divider);

        for (Maintenace m : maintenaces) {
            System.out.printf(
                "| %5s | %10s | %17s | %21s | %-12s | %12.2f |\n",
                m.getLog_id(), m.getVehicle_id(), m.getMaintenance_date(), m.getNext_maintenance(), m.getMaintenance_type(), m.getService_cost().doubleValue()
            );
        }

        System.out.println(divider);
    }


    public void displayMaintenance(Maintenace maintenace) {
        System.out.println(
            "\n--- Maintenance Log Details ---" +
            "\nLog ID                : " + maintenace.getLog_id() +
            "\nVehicle ID            : " + maintenace.getVehicle_id() +
            "\nMaintenance Date      : " + maintenace.getMaintenance_date() +
            "\nNext Maintenance Date : " + maintenace.getNext_maintenance() +
            "\nType                  : " + maintenace.getMaintenance_type() +
            "\nCost                  : " + maintenace.getService_cost()
        );

    }


    public int promptUpdateChoices() {
        System.out.println("\nField List:");
        System.out.println("[1] Vehicle ID");
        System.out.println("[2] Maintenance Date");
        System.out.println("[3] Next Maintenance Date");
        System.out.println("[4] Type");
        System.out.println("[5] Cost");
        System.out.println("[0] Cancel");
        return promptInt("Choose an attribute (0-5): ");
    }

    
}