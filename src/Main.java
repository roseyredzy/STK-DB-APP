import model.*;
import view.*;
import controller.*;

public class Main {
    public static void main(String[] args) {

        // Queriers
        VehicleQueries vQuery = new VehicleQueries();
        BookingQueries bQuery = new BookingQueries();
        MaintenanceQueries mQuery = new MaintenanceQueries();
        RenterQueries rQuery = new RenterQueries();
        ReportQueries repQuery = new ReportQueries();

        // Views
        MainView mainMenu = new MainView();
        VehicleMenu vView = new VehicleMenu();
        MaintenanceMenu mView = new MaintenanceMenu();
        BookingMenu bView = new BookingMenu();
        RenterMenu rView = new RenterMenu();
        ReportView reportView = new ReportView();

        // Controllers
        VehicleController vc = new VehicleController(vQuery, vView);
        MaintenanceController mc = new MaintenanceController(mQuery, mView);
        BookingController bc = new BookingController(bQuery, bView);
        RenterController rc = new RenterController(rQuery, rView);
        ReportController repc = new ReportController(repQuery, reportView);

        boolean running = true;
        while (running) {
            int choice = mainMenu.show_menu();
            switch (choice) {
                case 1:
                    vc.run();
                    break;
                case 2:
                    mc.run();
                    break;
                case 3:
                    bc.run();
                    break;
                case 4:               
                    rc.run();
                    break;
                case 5:
                    repc.run();
                    break;
                case 0:
                    running = false;
                    mainMenu.showMsg("Goodbye!");
                    break;
                default:
                    mainMenu.showMsg("ERROR", "Invalid module selection. Try again.");
            }
        }
    }
}
