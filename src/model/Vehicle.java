package model;

public class Vehicle {
    private int vehicle_id;
    private String vehicle_type;
    private int capacity;
    private String license_plate;
    private String vehicle_status;
    private float rate;

    public Vehicle(int id, String type, int capacity, String plate, String status, float rate) {
        this.vehicle_id = id;
        this.vehicle_type = type;
        this.capacity = capacity;
        this.license_plate = plate;
        this.vehicle_status = status;
        this.rate = rate;
   }

    public int get_id() { return this.vehicle_id; }
    public String get_type { return this.vehicle_type; }
    public int get_capacity() { return this.capacity; }
    public String get_license_plate() { return this.license_plate; }
    public String get_status() { return this.status; }
    public float get_rate() { return this.rate; }
}