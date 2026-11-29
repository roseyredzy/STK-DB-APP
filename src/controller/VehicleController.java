package controller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Vehicle;
import model.VehicleQueries;

import view.VehicleMenu;

public class VehicleController {
    private VehicleQueries vQuerier;
    private VehicleMenu vMenu;

    public VehicleController(VehicleQueries vQuerier, VehicleMenu vMenu) {
        this.vQuerier = vQuerier;
        this.vMenu = vMenu;
    }

    public void addVehicle(
        int id, String type, int capacity, 
        String plate, String status, BigDecimal rate
    ) {
        Vehicle new_vehicle = new Vehicle(id, type, capacity, plate, status, rate);
        try {
            vQuerier.insert(new_vehicle);
        }
        catch (SQLException e) {
            // insert view call here to show exception message
        }
    }
}
