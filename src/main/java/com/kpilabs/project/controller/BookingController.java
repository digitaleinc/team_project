package com.kpilabs.project.controller;

import com.kpilabs.project.Service.UserService;
import org.springframework.ui.Model;
import com.kpilabs.project.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.kpilabs.project.Models.*;

import java.util.Optional;

@Controller
@RequestMapping("/bookings")
public class BookingController {
    BookingService bookingService;
    UserService userService;

    @Autowired
    public BookingController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }

    @GetMapping("/all")
    public String booking(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "bookings";
    }

    @RequestMapping(value="/{id}", method = RequestMethod.GET)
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

    @GetMapping("/new")
    public String newBooking(Model model) {
        model.addAttribute("booking", new DefaultBooking());
        model.addAttribute("userForBook", new DefaultUser());
        model.addAttribute("users", userService.getAllUsers());
        return "newBooking";
    }

    @PostMapping("/")
    public String postNewBooking(@ModelAttribute("booking") DefaultBooking newBooking, @ModelAttribute("userForBook") DefaultUser user) {
        newBooking.setBookingOwner(user);
        bookingService.addBooking(newBooking);
        return "redirect:/bookings/all";
    }

    @GetMapping("/edit/{id}")
    public String editBooking(@PathVariable int id, Model model)
    {
        model.addAttribute("booking", bookingService.getBookingById(id));
        model.addAttribute("userForBook", new DefaultUser());
        model.addAttribute("users", userService.getAllUsers());
        return "booking_edit";
    }

    @PatchMapping("/{id}")
    public String updateBooking(@PathVariable int id, @ModelAttribute("booking") DefaultBooking booking)
    {
        this.bookingService.updateBooking(id, booking);
        return "redirect:/bookings/" + id;
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable int id){
        this.bookingService.deleteBooking(id);
        return "redirect:/bookings/all";
    }

}
