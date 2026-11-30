package model;

import java.math.BigDecimal;
import java.sql.Date;

/**
 * Booking is a class representation of a Booking record in the
 * DBRental database. This just stores attribute data as a model for
 * the MVC framework, no SQL queries processed. 
 */
public class Booking {
    private int booking_id;
    private int vehicle_id;
    private int renter_id;
    private Date rental_start_date;
    private Date rental_end_date;
    private String purpose;
    private BigDecimal rental_cost;

    // constructor
    public Booking(int id, int vehicle, int renter, Date start, Date end, String purpose, BigDecimal cost) {
        this.booking_id = id;
        this.vehicle_id = vehicle;
        this.renter_id = renter;
        this.rental_start_date = start;
        this.rental_end_date = end;
        this.purpose = purpose;
        this.rental_cost = cost;
    }

    

    public void set_id(int id) {
        this.booking_id = id;
    }
    
    // getters
    public int get_id() {
        return this.booking_id;
    }
    public int get_vehicle() {
        return this.vehicle_id;
    }
    public int get_renter() {
        return this.renter_id;
    }
    public Date get_start() {
        return this.rental_start_date;
    }
    public Date get_end() {
        return this.rental_end_date;
    }
    public String get_purpose() {
        return this.purpose;
    }
    public BigDecimal get_cost() {
        return this.rental_cost;
    }
}