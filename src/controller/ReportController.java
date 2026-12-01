package controller;

import java.sql.SQLException;
import java.util.List;
import model.ReportQueries;
import view.ReportView;

public class ReportController {
    private ReportQueries rQuerier;
    private ReportView rMenu;

    public ReportController(ReportQueries rQuerier, ReportView rMenu) {
        this.rQuerier = rQuerier;
        this.rMenu = rMenu;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = rMenu.show_menu();
            switch (choice) {
<<<<<<< HEAD
                case 1: maintenanceReport(); break; 
                case 2: monthlyVehicleDemandReport(); break;
                case 3: 
=======
                case 1: maintenanceReport(); break;
                case 2: monthlyVehicleDemandReport(); break;
                case 3: break;
>>>>>>> 6dad1642fe59d5dd49c8dbfe7c259c6458284117
                case 4: renterActivityReport(); break; 
                case 0:
                    running = false;
                    rMenu.showMsg("Exiting Report Generation.");
                    break;
                default:
                    rMenu.showMsg("ERROR", "Invalid menu option.");
            }
        }
    }

    private void maintenanceReport() {
        try {
            List<Object[]> report_rows = rQuerier.getUpcomingMaintenanceReport();
            rMenu.upcomingMaintenanceReport(report_rows);
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }
    
    private void renterActivityReport() {

        int year = rMenu.promptYear();
        int month = rMenu.promptMonth();

        try {
            List<Object[]> rows = rQuerier.getRenterActivityReport(year, month);
            rMenu.renterActivityReport(rows, year, month);
        }
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void monthlySalesReport() {
        int year = rMenu.promptYear();
        int month = rMenu.promptMonth();

        try {
            List<Object[]> report_rows = rQuerier.getMonthlySalesReport(month, year);
            rMenu.monthlySalesReport(report_rows, year, month);
        } catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }
    }

    private void monthlyVehicleDemandReport() {

        int year = rMenu.promptYear();
        int month = rMenu.promptYear();

        try {
            List<Object[]> report_rows = rQuerier.getMonthlyVehicleDemandReport();
            rMenu.monthlyVehicleDemandReport(report_rows, year, month);
        } 
        catch (SQLException e) {
            rMenu.showMsg("ERROR", e.getMessage());
        }

    }
}
