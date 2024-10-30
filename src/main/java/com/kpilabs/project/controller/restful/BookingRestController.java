package com.kpilabs.project.controller.restful;

import com.kpilabs.project.Models.Booking;
import com.kpilabs.project.Models.DefaultBooking;
import com.kpilabs.project.Service.BookingService;
import com.kpilabs.project.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@Tag(name = "Bookings", description = "Controller to provide the user with interaction with bookings")
public class BookingRestController {

    BookingService bookingService;
    UserService userService;

    @Autowired
    public BookingRestController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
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

    @PostMapping("/rest/bookings/")
    @Operation(summary = "Create new booking", description = "Method provides functionality to create new booking in the system")
    public Booking createBooking(
            @Parameter(description = "Name of booking", required = true)
            @RequestParam @RequestBody
            String name,
            @Parameter(description = "Date of booking", required = true)
            @RequestParam @RequestBody
            String date,
            @Parameter(description = "Id of user who books", required = true)
            @RequestParam @RequestBody
            int idUser
    ) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DefaultBooking booking = new DefaultBooking();
        booking.setBookingName(name);
        booking.setBookingDate(LocalDateTime.parse(date, formatter));
        booking.setBookingOwner(
                this.userService.getUserById(idUser).get()
        );

        this.bookingService.addBooking(booking);
        return booking;
    }


    @PatchMapping("/rest/bookings/edit/{id}")
    @Operation(summary = "Editing existing boooking", description = "Method provides editing of existing booking according to new occured conditions")
    public Booking patchBookings(
            @Parameter(description = "Id of booking to change", required = false)
            @PathVariable int id,
            @Parameter(description = "New name of bookings", required = false)
            @RequestParam @RequestBody
            String newName,
            @Parameter(description = "New date of booking", required = false)
            @RequestParam @RequestBody
            String newDate,
            @Parameter(description = "Id of new user", required = false)
            @RequestParam @RequestBody
            int newId
    ){
        Booking bookingToChange = bookingService.getBookingById(id).orElse(null);
        if((!newName.isEmpty())||(!newName.equals(bookingToChange.getBookingName()))) {
            bookingToChange.setBookingName(newName);
        }
        if((!newDate.isEmpty())||(!newDate.equals(bookingToChange.getBookingDate()))) {
            bookingToChange.setBookingDate(LocalDateTime.parse(newDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }
        if(newId != bookingToChange.getBookingOwner().getId()) {
            bookingToChange.setBookingOwner(userService.getUserById(newId).get());
        }
        bookingService.updateBooking(id, bookingToChange);
        return bookingToChange;
    }
}
