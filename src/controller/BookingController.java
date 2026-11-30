package controller;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import model.Booking;
import model.BookingQueries;

import view.BookingMenu;

public class BookingController {
    private BookingQueries bQuery;
    private BookingMenu bMenu;

    public BookingController(BookingQueries bQuery, BookingMenu bMenu) {
        this.bQuery = bQuery;
        this.bMenu = bMenu;
    }

    public void addBooking(int id, int vehicle, int renter, Date start, Date end, String purpose, BigDecimal cost) {
        Booking new_booking = new Booking(id, vehicle, renter, start, end, purpose, cost);
        try {
            bQuery.insert(new_booking);
        } catch (SQLException e) {
            // view call hiiiiiii
        }
    }
}