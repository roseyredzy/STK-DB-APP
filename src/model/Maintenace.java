package model;

import java.math.BigDecimal;
import java.sql.Date;

public class Maintenace {

    private int log_id;
    private int vehicle_id;
    private Date maintenance_date;
    private Date next_maintenance;
    private String maintenance_type;
    private BigDecimal service_cost;

    // w/o
    public Maintenace(
        int vehicle_id,
        Date maintenanceDate, 
        Date nextMaintenanceSched,
        String maintenance_type, 
        BigDecimal service_cost
    ) {
        this.vehicle_id = vehicle_id;
        this.maintenance_date = maintenanceDate;
        this.next_maintenance = nextMaintenanceSched;
        this.maintenance_type = maintenance_type;
        this.service_cost = service_cost;
    }

    // w/
    public Maintenace(
        int maintenance_id, 
        int vehicle_id,
        Date maintenanceDate, 
        Date nextMaintenanceSched,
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


    public int getLog_id() {
        return log_id;
    }


    public void setLog_id(int log_id) {
        this.log_id = log_id;
    }


    public int getVehicle_id() {
        return vehicle_id;
    }


    public void setVehicle_id(int vehicle_id) {
        this.vehicle_id = vehicle_id;
    }


    public Date getMaintenance_date() {
        return maintenance_date;
    }


    public void setMaintenance_date(Date maintenance_date) {
        this.maintenance_date = maintenance_date;
    }


    public Date getNext_maintenance() {
        return next_maintenance;
    }


    public void setNext_maintenance(Date next_maintenance) {
        this.next_maintenance = next_maintenance;
    }


    public String getMaintenance_type() {
        return maintenance_type;
    }


    public void setMaintenance_type(String maintenance_type) {
        this.maintenance_type = maintenance_type;
    }


    public BigDecimal getService_cost() {
        return service_cost;
    }


    public void setService_cost(BigDecimal service_cost) {
        this.service_cost = service_cost;
    }
    
}
