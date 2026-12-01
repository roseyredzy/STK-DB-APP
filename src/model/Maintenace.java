package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Maintenace {

    private int log_id;
    private int vehicle_id;
    private LocalDate maintenance_date;
    private LocalDate next_maintenance;
    private String maintenance_type;
    private BigDecimal service_cost;


    public Maintenace(
        int maintenance_id, 
        LocalDate maintenanceDate, 
        LocalDate nextMaintenanceSched,
        String maintenance_type, 
        BigDecimal service_cost
    ) {
        this.log_id = maintenance_id;
        this.vehicle_id = vehicle_id;
        this.maintenance_date = maintenanceDate;
        this.next_maintenance = nextMaintenanceSched;
        this.maintenance_type = maintenance_type;
        this.service_cost = service_cost;
    }
    
}
