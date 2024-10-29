package com.kpilabs.project.Service;

import com.kpilabs.project.Models.Booking;
import com.kpilabs.project.Repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(final int id) {
        return bookingRepository.findById(id);
    }

    public void addBooking(final Booking booking) {
        bookingRepository.save(booking);
    }

    public void updateBooking(final int id,final Booking booking) {
        bookingRepository.update(id, booking);
    }

    public void deleteBooking(final int id) {
        bookingRepository.delete(id);
    }

}
