package com.kpilabs.project.Models;

import java.time.LocalDateTime;

public class DefaultBooking extends Booking {

    public DefaultBooking(){

    }

    public DefaultBooking(final int id, final String bookingName, final LocalDateTime bookingDate, final User bookingOwner) {
        super(id, bookingName, bookingDate, bookingOwner);
    }


}
