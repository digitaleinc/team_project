package com.kpilabs.project.controller;

import org.springframework.ui.Model;
import com.kpilabs.project.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.kpilabs.project.Models.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.Optional;

@Controller
public class BookingController {
    BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/bookings")
        public String booking(Model model) {
            model.addAttribute("bookings", bookingService.getAllBookings());
            return "bookings";
        }

        @RequestMapping(value="/booking/{id}", method = RequestMethod.GET)
        public String booking(@PathVariable int id, Model model) {
            Optional<Booking> gotBooking = bookingService.getBookingById(id);
            model.addAttribute("booking", gotBooking);
            String type = null;
            if(gotBooking.isPresent())
            {
                if(gotBooking.get() instanceof DefaultBooking)
                {
                    type = "default";

                }
            }
            model.addAttribute("typeOfBooking", type);
            return "bookingInfo";
        }


}
