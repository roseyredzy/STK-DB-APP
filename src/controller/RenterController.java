package controller;

import java.sql.SQLException;
import java.util.List;

import model.Renter;
import model.RenterQueries;
import view.RenterMenu;

public class RenterController {

    private RenterQueries rQuery;
    private RenterMenu rMenu;

    public RenterController(RenterQueries rQuery, RenterMenu rMenu) {
        this.rQuery = rQuery;
        this.rMenu = rMenu;
    }


    public void run() {
        boolean running = true;

        while (running) {
            int choice = rMenu.show_menu();

            switch (choice) {
                case 1: addRenter(); break;
                case 2: showAllRenters(); break;
                case 3: showRenter(); break;
                case 4: updateRenter(); break;
                case 5: deleteRenter(); break;
                case 6: showRentersByPaymentType(); break;
                case 0:
                    running = false;
                    rMenu.showMsg("Exiting Renter Record Management.");
                    break;
                default:
                    rMenu.showMsg("ERROR", "Invalid menu option.");
            }
        }
    }


    // return true if the input is okay, false if not
    private boolean isValidEmail(String email) {
        if (!email.contains("@") || !email.contains(".")) {
            rMenu.showMsg("ERROR", "E-mail should look like name@email.com.");
            return false;
        }
        if (email.length() > 100) {
            rMenu.showMsg("ERROR", "E-mail should not exceed 100 characters.");
            return false;
        }
        return true;
    }

    private boolean isValidContact(String contact) {
        if (!contact.matches("^09[0-9]{9}$")) {
            rMenu.showMsg("ERROR", "Contact number should be 11 digits and start with 09.");
            return false;
        }
        return true;
    }

    private boolean isValidLicenseNumber(String licenseNumber) {
        if (licenseNumber.length() > 20) {
            rMenu.showMsg("ERROR", "License number should not exceed 20 characters.");
            return false;
        }
        return true;
    }


//add
  private void addRenter() {
        String name = rMenu.promptName();
        String email = rMenu.promptEmail();
        String contact = rMenu.promptContact();
        String paymentType = rMenu.promptPaymentType();
        String licenseNumber = rMenu.promptLicenseNumber();
        String licenseType = rMenu.promptLicenseType();

        if (!isValidEmail(email)) return;
        if (!isValidContact(contact)) return;
        if (!isValidLicenseNumber(licenseNumber)) return;

        Renter newRenter = new Renter(
            name, email, contact, paymentType, licenseNumber, licenseType
        );

        try {
            int pk = rQuery.insert(newRenter);
            rMenu.showMsg("Successfully created renter! (ID: " + pk + ")");
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }


//view one
  private void showRenter() {
        int id = rMenu.promptID("view");

        try {
            Renter renter = rQuery.select(id);

            if (renter != null) {
                rMenu.displayRenter(renter);
            } else {
                rMenu.showMsg("ERROR", "No renter found with ID: " + id + ".");
            }
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }


//view all
    private void showAllRenters() {
        try {
            List<Renter> renters = rQuery.select_all();
            rMenu.displayAllRenters(renters);
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }


//view w filter , by payment type
  private void showRentersByPaymentType() {
        String paymentType = rMenu.promptPaymentType();

        try {
            List<Renter> renters = rQuery.select_by_payment_type(paymentType);
            rMenu.displayAllRenters(renters);
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }


//update
  private void updateRenter() {
        int id = rMenu.promptID("update");

        try {
            // get the current record first
            Renter renter = rQuery.select(id);

            if (renter == null) {
                rMenu.showMsg("ERROR", "No renter found with ID: " + id + ".");
                return;
            }

            rMenu.displayRenter(renter);
            int choice = rMenu.promptUpdateChoices();

            switch (choice) {
                case 1:
                    renter.set_name(rMenu.promptName());
                    break;

                case 2:
                    String email = rMenu.promptEmail();
                    if (!isValidEmail(email)) return;
                    renter.set_email(email);
                    break;

                case 3:
                    String contact = rMenu.promptContact();
                    if (!isValidContact(contact)) return;
                    renter.set_contact(contact);
                    break;

                case 4:
                    renter.set_payment_type(rMenu.promptPaymentType());
                    break;

                case 5:
                    String licenseNumber = rMenu.promptLicenseNumber();
                    if (!isValidLicenseNumber(licenseNumber)) return;
                    renter.set_license_number(licenseNumber);
                    break;

                case 6:
                    renter.set_license_type(rMenu.promptLicenseType());
                    break;

                case 0:
                    rMenu.showMsg("Update cancelled, returning to menu.");
                    return;

                default:
                    rMenu.showMsg("Invalid option, returning to menu.");
                    return;
            }

            // save the changed record
            if (rQuery.update(renter)) {
                rMenu.showMsg("Renter ID " + id + " updated successfully.");
            }
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }


//delete
  private void deleteRenter() {
        int id = rMenu.promptID("delete");

        try {
            Renter renter = rQuery.select(id);

            if (renter == null) {
                rMenu.showMsg("ERROR", "No renter found with ID: " + id + ".");
                return;
            }

            rMenu.displayRenter(renter);

            if (rMenu.promptConfirmation("Are you sure you want to delete this renter?")) {
                if (rQuery.delete(id)) {
                    rMenu.showMsg("Renter ID " + id + " deleted.");
                }
            } else {
                rMenu.showMsg("Delete cancelled.");
            }
        }
        catch (SQLException e) {
            // also happens if the renter already has bookings (foreign key)
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }
}
