package view;

import java.util.List;

import model.Renter;

public class RenterMenu extends BaseView {

//menus
  public int show_menu() {
        showHeader("RENTER RECORD MANAGEMENT");
        System.out.println("[1] Add New Renter");
        System.out.println("[2] View All Renters");
        System.out.println("[3] Find Renter by ID");
        System.out.println("[4] Update Renter");
        System.out.println("[5] Delete Renter");
        System.out.println("[6] View Renters by Payment Type");
        System.out.println("[0] Back / Exit");
        return promptInt("Select an option: ");
    }

    public int promptUpdateChoices() {
        System.out.println("\nField List:");
        System.out.println("[1] Name");
        System.out.println("[2] E-mail");
        System.out.println("[3] Contact Number");
        System.out.println("[4] Payment Type");
        System.out.println("[5] License Number");
        System.out.println("[6] License Type");
        System.out.println("[0] Cancel");
        return promptInt("Choose an attribute (0-6): ");
    }


    // ============================================================
    // PROMPTS
    // ============================================================
    public int promptID(String action) {
        return promptInt("Enter renter ID to " + action + ": ");
    }

    public String promptName() {
        return promptString("Enter renter name: ");
    }

    public String promptEmail() {
        return promptString("Enter renter e-mail: ");
    }

    public String promptContact() {
        return promptString("Enter contact number (09XXXXXXXXX): ");
    }

    public String promptLicenseNumber() {
        return promptString("Enter license number: ");
    }

    public String promptPaymentType() {
        while (true) {
            System.out.println("Select payment type:");
            System.out.println("1. Cash  2. Credit Card  3. Debit Card  4. GCash  5. Bank Transfer");
            String choice = promptString("Choice (1-5): ");

            switch (choice) {
                case "1": return "Cash";
                case "2": return "Credit Card";
                case "3": return "Debit Card";
                case "4": return "GCash";
                case "5": return "Bank Transfer";
                default:
                    showMsg("ERROR", "Invalid choice. Please enter a number from 1 to 5.");
            }
        }
    }

    public String promptLicenseType() {
        while (true) {
            System.out.println("Select license type:");
            System.out.println("1. Student Permit  2. Non-Professional  3. Professional");
            String choice = promptString("Choice (1-3): ");

            switch (choice) {
                case "1": return "Student Permit";
                case "2": return "Non-Professional";
                case "3": return "Professional";
                default:
                    showMsg("ERROR", "Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }


//display
  public void displayRenter(Renter r) {
        System.out.println("\n--- Renter Details ---");
        System.out.println("ID             : " + r.get_id());
        System.out.println("Name           : " + r.get_name());
        System.out.println("E-mail         : " + r.get_email());
        System.out.println("Contact        : " + r.get_contact());
        System.out.println("Payment Type   : " + r.get_payment_type());
        System.out.println("License Number : " + r.get_license_number());
        System.out.println("License Type   : " + r.get_license_type());
    }

    public void displayAllRenters(List<Renter> renters) {
        System.out.println("\n--- Renter Directory ---");

        if (renters == null || renters.isEmpty()) {
            showMsg("No renters found.");
            return;
        }

        String divider = "+------+----------------------+--------------------------+--------------+---------------+----------------+------------------+";

        System.out.println(divider);
        System.out.printf(
            "| %-4s | %-20s | %-24s | %-12s | %-13s | %-14s | %-16s |%n",
            "ID", "Name", "E-mail", "Contact", "Payment", "License No.", "License Type"
        );
        System.out.println(divider);

        for (Renter r : renters) {
            System.out.printf(
                "| %-4d | %-20s | %-24s | %-12s | %-13s | %-14s | %-16s |%n",
                r.get_id(), r.get_name(), r.get_email(), r.get_contact(),
                r.get_payment_type(), r.get_license_number(), r.get_license_type()
            );
        }

        System.out.println(divider);
    }
}
