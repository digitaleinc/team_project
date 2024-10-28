package com.kpilabs.project.controller;

import com.kpilabs.project.Service.UserService;
import com.kpilabs.project.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@Controller
public class IndexController {
    private final UserService userService;
    private final BookingService bookingService;

    @Autowired
    public IndexController(UserService userService, BookingService bookingService) {
        this.userService = userService;
        this.bookingService = bookingService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "index";
    }


}
