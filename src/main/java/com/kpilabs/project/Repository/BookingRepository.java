package com.kpilabs.project.Repository;

import org.springframework.stereotype.Repository;
import com.kpilabs.project.Models.*;

import java.time.LocalDateTime;
import java.util.*;

@Repository
public class BookingRepository {
    List<Booking> bookings = new ArrayList<>();

    User newUser = new DefaultUser(3, "Bogdan", "Roberts", "bogdan225", "afwawfa");

    public BookingRepository() {
        bookings.add(new DefaultBooking(1, "Book1", LocalDateTime.now(), newUser));
        bookings.add(new DefaultBooking(2, "Book2", LocalDateTime.now(), newUser));
        bookings.add(new DefaultBooking(3, "Book3", LocalDateTime.now(), newUser));
    }

    public List<Booking> findAll()
    {
        return new ArrayList<>(bookings);
    }

    public void save(Booking booking)
    {
        bookings.add(booking);
        System.out.println("new booking was added");
    }

    public void delete(int id)
    {
        bookings.removeIf(booking -> booking.getId() == id);
    }

    public Optional<Booking> findById(final int id)
    {
        return bookings.stream()
                .filter(Booking -> Booking.getId() == id)
                .findFirst();
    }
}
