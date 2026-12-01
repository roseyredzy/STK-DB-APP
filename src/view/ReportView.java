package view;

import java.math.BigDecimal;
import java.util.List;

public class ReportView extends BaseView {
    public int show_menu() {
        showHeader("GENERATE REPORTS");
        System.out.println("[1] Upcoming Maintenance Report");
        System.out.println("[2] Monthly Vehicle Demand Report");
        System.out.println("[3] Monthly Sales Report");
        System.out.println("[4] Renter Activity Report");
        System.out.println("[0] Back / Exit");
        return promptInt("Select an option: ");
    }

    public void upcomingMaintenanceReport(List<Object[]> rows) {
        showHeader("Upcoming Maintenance Report (Next 6 Months)");
        if (rows == null || rows.isEmpty()) {
            showMsg("No vehicles have scheduled maintenance within the next 6 months.");
            return;
        }

        String divider = "+------+--------------+------------+-----------------+----------------------+------------+------------+--------------+";
        System.out.println(divider);
        System.out.printf(
            "| %-4s | %-12s | %-10s | %-15s | %-20s | %-10s | %-10s | %-12s |%n",
            "ID", "Type", "Plate", "Status", "Last Service", "Last Date", "Next Due", "Est. Cost"
        );
        System.out.println(divider);

        for (Object[] r : rows) {
            System.out.printf(
                "| %-4d | %-12s | %-10s | %-15s | %-20s | %-10s | %-10s | %,12.2f |%n",
                (int) r[0],
                (String) r[1],
                (String) r[2],
                (String) r[3],
                (String) r[4],
                r[5],
                r[6],
                (BigDecimal) r[7]
            );
        }
        System.out.println(divider);
    }

    public int promptYear() {
        while (true) {
            int year = promptInt("Enter year (example: 2026): ");

            if (year < 2000 || year > 2100) {
                showMsg("ERROR", "Year should be between 2000 and 2100.");
            } else {
                return year;
            }
        }
    }

    public int promptMonth() {
        while (true) {
            int month = promptInt("Enter month (1-12): ");

            if (month < 1 || month > 12) {
                showMsg("ERROR", "Month should be a number from 1 to 12.");
            } else {
                return month;
            }
        }
    }

    public void renterActivityReport(List<Object[]> rows, int year, int month) {
        showHeader("Renter Activity Report");
        System.out.println("Year: " + year + "   Month: " + month);

        if (rows == null || rows.isEmpty()) {
            showMsg("No renters found.");
            return;
        }

        String divider = "+------+----------------------+----------------+------------------+";

        System.out.println(divider);
        System.out.printf(
            "| %-4s | %-20s | %-14s | %-16s |%n",
            "ID", "Name", "Total Bookings", "Total Fees (PHP)"
        );
        System.out.println(divider);

        for (Object[] r : rows) {
            System.out.printf(
                "| %-4d | %-20s | %-14d | %,16.2f |%n",
                (int) r[0],
                (String) r[1],
                (int) r[2],
                (BigDecimal) r[3]
            );
        }

        System.out.println(divider);
    }

    public void monthlySalesReport(List<Object[]> rows, int year, int month) {
        showHeader("Monthly Sales Report");
        System.out.println("Year: " + year + "   Month: " + month);

        if (rows == null || rows.isEmpty()) {
            showMsg("No bookings found in the specified month and year.");
            return;
        }

        String divider = "+----------------+-------------+-------------+";

        System.out.println(divider);
        System.out.printf("| %-14s | %-11s | %-11s |%n", "Gross Earnings", "Old Renters", "New Renters");
        System.out.println(divider);

        for (Object[] r : rows) {
            System.out.printf(
                "| %,14.2f | %-11d | %-11d |%n",
                (BigDecimal) r[0],
                (int) r[1], // old_renters
                (int) r[2]  // new_renters
            );
        }

        System.out.println(divider);
    }

    public void monthlyVehicleDemandReport(List<Object[]> rows, int year, int month) {
        showHeader("Monthly Vehicle Demand Report");
        System.out.println("Year: " + year + "   Month: " + month);

        if (rows == null || rows.isEmpty()) {
            showMsg("No vehicles found in the specified month and year.");
            return;
        }

        String divider = "+--------------+----------------+------+";
        
        System.out.println(divider);
        System.out.printf("| %-12s | %-14s | %-4s |%n", "Vehicle Type", "Total Bookings", "Rank");
        System.out.println(divider);

        for (Object[] r : rows) {
            System.out.printf(
                "| %-12s | %-14d | %-4d |%n",
                (String) r[0],
                (int) r[1],
                (int) r[2]
            );
        }

        System.out.println(divider);
    }

}
