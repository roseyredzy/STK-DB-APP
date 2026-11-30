package model;

import java.math.BigDecimal; // NEEDED FOR DECIMAL(10,2)

/**
 * Vehicle is a class representation of a Vehicle record in the
 * DBRental database. This just stores attribute data as a model for
 * the MVC framework, no SQL queries processed. 
 */
public class Vehicle {
    private int vehicle_id;
    private String vehicle_type;
    private int capacity;
    private String license_plate;
    private String vehicle_status;
    private BigDecimal rate;

    // constructor w/o ID
    public Vehicle(
        String type, int capacity, String plate, 
        String status, BigDecimal rate
    ) {
        this.vehicle_type = type;
        this.capacity = capacity;
        this.license_plate = plate;
        this.vehicle_status = status;
        this.rate = rate;
    }

    // constructor for existing vehicles in DB
    public Vehicle(
        int id, String type, int capacity, 
        String plate, String status, BigDecimal rate
    ) {
        this(type, capacity, plate, status, rate);
        this.vehicle_id = id;
    }
    
    // getters
    public int get_id() { return this.vehicle_id; }
    public String get_type() { return this.vehicle_type; }
    public int get_capacity() { return this.capacity; }
    public String get_license_plate() { return this.license_plate; }
    public String get_status() { return this.vehicle_status; }
    public BigDecimal get_rate() { return this.rate; }

    // setters
    public void set_id(int id) { this.vehicle_id = id; }
    public void set_type(String type) { this.vehicle_type = type; }
    public void set_capacity(int capacity) { this.capacity = capacity; }
    public void set_license_plate(String plate) { this.license_plate = plate; }
    public void set_status(String status) { this.vehicle_status = status; }
    public void set_rate(BigDecimal rate) { this.rate = rate; }
    
}