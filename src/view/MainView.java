package view;

public class MainView extends BaseView {
    public int show_menu() {
        showHeader("APPLESON RENTALS - DATA MANAGEMENT");
        System.out.println("[1] Vehicle Record Management");
        System.out.println("[2] Vehicle Maintenance Record Management");
        System.out.println("[3] Booking Record Management");
        System.out.println("[4] Renter Record Management");
        System.out.println("[5] Generate Reports");
        System.out.println("[0] Back / Exit");
        return promptInt("Select an option: ");
    }
}
