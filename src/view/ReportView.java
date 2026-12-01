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
}
