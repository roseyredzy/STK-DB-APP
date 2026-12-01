package view;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import model.Booking;

public class BookingMenu extends BaseView {
    public int show_menu() {
        showHeader("BOOKING RECORD MANAGEMENT");
        System.out.println("[1] Add New Booking");
        System.out.println("[2] View All Bookings");
        System.out.println("[3] View Bookings by Purpose");
        System.out.println("[4] Find Booking by ID");
        System.out.println("[5] Update Booking");
        System.out.println("[6] Delete Booking");
        System.out.println("[0] Back / Exit");
        return promptInt("Select an option: ");
    }

    public int promptUpdateChoices() {
        System.out.println("\n Field List:");
        System.out.println("[1] Vehicle ID");
        System.out.println("[2] Renter ID");
        System.out.println("[3] Start Date");
        System.out.println("[4] End Date");
        System.out.println("[5] Purpose");
        System.out.println("[6] Rental Fee");
        System.out.println("[0] Cancel");
        return promptInt("Choose an attribute (0-5): ");
    }

    public int promptID(String action) {
        return promptInt("Enter booking ID to " + action + ": ");
    }

    public String promptPurpose() {
        while (true) {
            System.out.println("Select purpose:");
            System.out.println("[1] Business");
            System.out.println("[2] Travel");
            System.out.println("[3] Moving");
            System.out.println("[4] Chauffering");
            System.err.println("[5] Learning");

            String choice = promptString("Choice (1-5): ");

            switch (choice) {
                case "1": return "Business";
                case "2": return "Travel";
                case "3": return "Moving";
                case "4": return "Chauffering";
                case "5": return "Learning";
                default: showMsg(
                    "ERROR",
                    "Invalid choice. Please enter a number from 1-5."
                );
            }
        }
    }

    public int promptVehicle() {
        return promptInt("Enter vehicle ID: ");
    }

    public int promptRenter() {
        return promptInt("Enter renter ID: ");
    }

    public Date promptStart() {
        int year = promptInt("Enter booking start year: ");
        int month = promptInt("Enter booking start month: ");
        int day = promptInt("Enter booking start day: ");
        LocalDate date = LocalDate.of(year, month, day);
        return Date.valueOf(date);
    }

    public Date promptEnd() {
        int year = promptInt("Enter booking end year: ");
        int month = promptInt("Enter booking end month: ");
        int day = promptInt("Enter booking end day: ");
        LocalDate date = LocalDate.of(year, month, day);
        return Date.valueOf(date);
    }

    public BigDecimal promptCost() {
        return promptDecimal("Enter rental cost: ");
    }

    public void displayBooking(Booking b) {
        System.out.println("ID       : " + b.get_id());
        System.out.println("Vehicle ID       : " + b.get_vehicle());
        System.out.println("Rental ID       : " + b.get_renter());
        System.out.println("Start Date       : " + b.get_start());
        System.out.println("End Date       : " + b.get_end());
        System.out.println("Purpose       : " + b.get_purpose());
        System.out.printf("Rental Fee       : PHP %,.2f", b.get_cost());
    }

    public void displayAllBookings(List<Booking> bookings) {
        System.out.println("\n--- Booking Directory ---");
        if (bookings == null || bookings.isEmpty()) {
            showMsg("No bookings found in the database.");
            return;
        }

        String divider = "+------+--------------+--------------+--------------+--------------+--------------+----------------------";
        System.out.println(divider);
        System.out.printf(
            "| %-4s | %-12s | %-12s | %-12s | %-12s | %-12s | %-20s |%n",
            "ID", "Vehicle ID", "Renter ID", "Start Date", "End Date", "Purpose", "Rental Cost (PHP)"
        );
        System.out.println(divider);

        for (Booking b : bookings) {
            System.out.printf(
            "| %-4s | %-12s | %-12s | %-12s | %-12s | %-12s | %-20s |%n",
            b.get_id(), b.get_vehicle(), b.get_renter(), b.get_start(), b.get_end(), b.get_purpose(), b.get_cost()
        );
        }

        System.out.println(divider);
    }
}