
package com.airline.controller;

import com.airline.entity.Flight;
import com.airline.entity.User;
import com.airline.service.FlightService;
import com.airline.service.BookingService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final FlightService flightService;
    private final BookingService bookingService;

    public AdminController(
            FlightService flightService,
            BookingService bookingService) {

        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    private boolean isAdmin(HttpSession session) {

        User user = (User) session.getAttribute("loggedInUser");

        return user != null &&
            "ADMIN".equalsIgnoreCase(user.getRole());
    }

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute(
            "flights", flightService.getAllFlights()
        );

        model.addAttribute(
            "bookings", bookingService.getAllBookings()
        );

        return "admin-dashboard";
    }

    @GetMapping("/flights/add")
    public String addFlightPage(HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        return "add-flight";
    }

    @PostMapping("/flights/add")
    public String addFlight(
            @ModelAttribute Flight flight,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        try {
            flightService.addFlight(flight);
            return "redirect:/admin/dashboard";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("flight", flight);
            return "add-flight";
        }
    }

    @GetMapping("/flights/edit/{id}")
    public String editFlightPage(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute(
            "flight", flightService.getFlightById(id)
        );

        return "add-flight";
    }

    @PostMapping("/flights/update/{id}")
    public String updateFlight(
            @PathVariable Long id,
            @ModelAttribute Flight flight,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        try {
            flightService.updateFlight(id, flight);
            return "redirect:/admin/dashboard";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("flight", flight);
            return "add-flight";
        }
    }

    @PostMapping("/flights/delete/{id}")
    public String deleteFlight(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        try {
            flightService.deleteFlight(id);
            return "redirect:/admin/dashboard";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute(
                "flights", flightService.getAllFlights()
            );
            model.addAttribute(
                "bookings", bookingService.getAllBookings()
            );
            return "admin-dashboard";
        }
    }
}
