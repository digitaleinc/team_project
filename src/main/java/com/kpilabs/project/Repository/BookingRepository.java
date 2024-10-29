package com.kpilabs.project.Repository;

import org.springframework.stereotype.Repository;
import com.kpilabs.project.Models.*;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class BookingRepository {

    static int amountBookings = 0;

    List<Booking> bookings = new ArrayList<>();
    User newUser = new DefaultUser(3, "Bogdan", "Roberts", "bogdan225", "afwawfa");

    public BookingRepository() {
        bookings.add(new DefaultBooking(amountBookings + 1, "Book1", LocalDateTime.now(), newUser));
        amountBookings++;
        bookings.add(new DefaultBooking(amountBookings + 1, "Book2", LocalDateTime.now(), newUser));
        amountBookings++;
        bookings.add(new DefaultBooking(amountBookings + 1, "Book3", LocalDateTime.now(), newUser));
        amountBookings++;
    }

    public List<Booking> findAll()
    {
        return new ArrayList<>(bookings);
    }

    public void save(Booking booking)
    {
        amountBookings++;
        booking.setId(amountBookings);
        bookings.add(booking);
        System.out.println("new booking was added");
    }

    public void delete(int id)
    {
        if (bookings.removeIf(booking -> booking.getId() == id)) {
            amountBookings--;
        }
    }

    public void update(final int id, Booking booking){
        Booking updateBooking = this.findById(id).get();
        updateBooking.setBookingName(booking.getBookingName());
        updateBooking.setBookingDate(booking.getBookingDate());
        updateBooking.setBookingOwner(booking.getBookingOwner());
    }

    public Optional<Booking> findById(final int id)
    {
        return bookings.stream()
                .filter(Booking -> Booking.getId() == id)
                .findFirst();
    }
}
