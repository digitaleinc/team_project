package com.kpilabs.project.Models;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public abstract class Booking {

    private int id;
    private String bookingName;
    private LocalDateTime bookingDate;
    private User bookingOwner;

    public Booking() {

    }

    public Booking(final int id, final String bookingName, final LocalDateTime bookingDate, final User bookingOwner) {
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

    public String getBookingDateString() {
        int year = bookingDate.getYear();
        int month = bookingDate.getMonthValue();
        int day = bookingDate.getDayOfMonth();
        int hour = bookingDate.getHour();
        int minute = bookingDate.getMinute();
        return year + "-" + month + "-" + day + " " + hour + ":" + minute;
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

    public String getBookingOwnerName() {
        return bookingOwner.getName();
    }

    public String getBookingOwnerLogin() {
        return bookingOwner.getLogin();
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
