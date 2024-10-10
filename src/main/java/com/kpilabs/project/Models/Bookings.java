package com.kpilabs.project.Models;

import java.time.LocalDateTime;

public abstract class Bookings {

    private int id;
    private String bookingName;
    private LocalDateTime bookingDate;
    private User bookingOwner;

    public Bookings() {

    }

    public Bookings(final int id, final String bookingName, final LocalDateTime bookingDate, final User bookingOwner) {
        this.id = id;
        this.bookingName = bookingName;
        this.bookingDate = bookingDate;
        this.bookingOwner = bookingOwner;
    }

    public int getId() {
        return id;
    }

    public boolean setId(final int id) {
        this.id = id;
        return true;
    }

    public String getBookingName() {
        return bookingName;
    }

    public boolean setBookingName(final String bookingName) {
        if(bookingName == null)
        {
            return false;
        }

        this.bookingName = bookingName;
        return true;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public boolean setBookingDate(final LocalDateTime bookingDate) {
        if(bookingDate == null)
        {
            return false;
        }

        this.bookingDate = bookingDate;
        return true;
    }

    public User getBookingOwner() {
        return bookingOwner;
    }

    public boolean setBookingOwner(final User bookingOwner) {
        if(bookingOwner == null)
        {
            return false;
        }

        this.bookingOwner = bookingOwner;
        return true;
    }
}
