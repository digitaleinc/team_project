package com.kpilabs.project.controller.restful;

import com.kpilabs.project.Models.Booking;
import com.kpilabs.project.Service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Tag(name = "Bookings", description = "Controller to provide the user with interaction with bookings")
public class BookingRestController {

    BookingService bookingService;

    @Autowired
    public BookingRestController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/rest/bookings")
    @Operation(summary = "Show all bookings", description = "Method which provides access to see all the bookings available")
    public List<Booking> getBookings() {
        return bookingService.getAllBookings();
    }


    @GetMapping("/rest/bookings/{id}")
    @Operation(summary = "Show the instance", description = "Method which returns the booking found by the given id")
    public Booking getBooking(@PathVariable int id) {
        return bookingService.getBookingById(id).orElse(null);
    }
}
