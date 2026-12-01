package controller;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import model.Booking;
import model.BookingQueries;
import view.BookingMenu;

public class BookingController {
    private BookingQueries bQuery;
    private BookingMenu bMenu;

    public BookingController(BookingQueries bQuery, BookingMenu bMenu) {
        this.bQuery = bQuery;
        this.bMenu = bMenu;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = bMenu.show_menu();
            switch (choice) {
                case 1: addBooking(); break;
                case 2: showAllBookings(); break;
                case 3: showBookingsStatus(); break;
                case 4: showBooking(); break;
                case 5: updateBooking(); break;
                case 6: deleteBooking(); break;
                case 0:
                    running = false;
                    bMenu.showMsg("Exiting Booking Record Management.");
                    break;
                default:
                    bMenu.showMsg("ERROR", "Invalid menu option.");
            }
        }
    }

    public void addBooking() {
        int vehicle = bMenu.promptVehicle();
        int renter = bMenu.promptRenter();
        Date start = bMenu.promptStart();
        Date end = bMenu.promptEnd();
        String purpose = bMenu.promptPurpose();
        BigDecimal cost = bMenu.promptCost();

        if (end.toLocalDate().isBefore(start.toLocalDate())) {
            bMenu.showMsg("ERROR", "Start date should be before end date.");
            return;
        }
        if (cost.compareTo(BigDecimal.ZERO) <= 0) {
            bMenu.showMsg("ERROR", "Cost should be greater than zero.");
            return;
        }

        Booking new_booking = new Booking(vehicle, renter, start, end, purpose, cost);

        try {
            int pk = bQuery.insert(new_booking);
            bMenu.showMsg("Successfully created booking! (ID: " + pk + ")");
        } catch (SQLException e) {
            bMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showBooking() {
        int id = bMenu.promptID("view");
        try {
            Booking booking = bQuery.select(id);
            if (booking != null) {
                bMenu.displayBooking(booking);
            } else {
                bMenu.showMsg("ERROR", "No booking found with ID: " + id + ".");
            }
        } catch (SQLException e) {
            bMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showBookingsStatus() {
        String purpose = bMenu.promptPurpose();
        try {
            List<Booking> filteredBookings = bQuery.select_by_purpose(purpose);
            if (filteredBookings.isEmpty()) {
                bMenu.showMsg("ERROR", "No vehicles found with status: " + purpose);
            } else {
                bMenu.displayAllBookings(filteredBookings);
            }
        }
        catch (SQLException e) {
            bMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void showAllBookings() {
        try {
            List<Booking> bookings = bQuery.select_all();
            bMenu.displayAllBookings(bookings);
        } catch (SQLException e) {
            bMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void updateBooking() {
        int id = bMenu.promptID("view");
        try {
            Booking bOld = bQuery.select(id);
            if (bOld == null) {
                bMenu.showMsg("ERROR", "No booking found with ID: " + id + ".");
                return;
            }

            bMenu.displayBooking(bOld);
            int choice = bMenu.promptUpdateChoices();
            switch (choice) {
                case 1:
                    int vehicle_id = bMenu.promptVehicle();
                    if (!bQuery.check_vehicle(vehicle_id)) {
                        bMenu.showMsg("ERROR", "Vehicle ID does not exist.");
                        return;
                    }
                    bOld.set_vehicle(vehicle_id);
                    break;
                case 2:
                    int renter_id = bMenu.promptRenter();
                    if (!bQuery.check_renter(renter_id)) {
                        bMenu.showMsg("ERROR", "Renter ID does not exist.");
                        return;
                    }
                    bOld.set_renter(renter_id);
                    break;
                case 3:
                    Date start = bMenu.promptStart();
                    if (bOld.get_end().toLocalDate().isBefore(start.toLocalDate())) {
                        bMenu.showMsg("ERROR", "Start date should be before end date.");
                        return;
                    }
                    bOld.set_start(start);
                    break;
                case 4:
                    Date end = bMenu.promptEnd();
                    if (end.toLocalDate().isBefore(bOld.get_start().toLocalDate())) {
                        bMenu.showMsg("ERROR", "Start date should be before end date.");
                        return;
                    }
                    bOld.set_end(end);
                    break;
                case 5:
                    bOld.set_purpose(bMenu.promptPurpose());
                    break;
                case 6:
                    BigDecimal cost = bMenu.promptCost();
                    if (cost.compareTo(BigDecimal.ZERO) <= 0) {
                        bMenu.showMsg("ERROR", "Cost should be greater than zero.");
                        return;
                    }
                    bOld.set_cost(cost);
                    break;
                case 0:
                    bMenu.showMsg("Update cancelled, returning to menu.");
                    return;
                default:
                    bMenu.showMsg("Invalid option, returning to menu.");
                    return;
            }

            if (bQuery.update(bOld)) {
                bMenu.showMsg("Booking ID " + id + " updated successfully.");
            }
        } catch (SQLException e) {
            bMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void deleteBooking() {
        int id = bMenu.promptID("delete");
        try {
            Booking booking = bQuery.select(id);
            if (booking == null) {
                bMenu.showMsg("ERROR", "No booking found with ID: " + booking);
                return;
            }

            bMenu.displayBooking(booking);
            if (bMenu.promptConfirmation("Are you sure you want to delete this booking?")) {
                if (bQuery.delete(id)) {
                    bMenu.showMsg("Booking ID " + id + " deleted.");
                }
            } else {
                bMenu.showMsg("Delete cancelled.");
            }
        } catch (SQLException e) {
           if (e.getErrorCode() == 1451) {
                bMenu.showMsg("ERROR", "Cannot delete: This record is still referenced by existing bookings or maintenance logs.");
            }
            else {
                bMenu.showMsg("ERROR", e.getMessage());
            }
        }
    }
}