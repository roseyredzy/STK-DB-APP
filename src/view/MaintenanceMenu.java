package view;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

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


    public LocalDate prompDate(String prompt) {
        return super.promptDate(prompt);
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

    
}