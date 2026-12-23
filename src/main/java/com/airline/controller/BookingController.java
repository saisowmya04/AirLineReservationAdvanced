
package com.airline.controller;

import com.airline.entity.Booking;
import com.airline.entity.Flight;
import com.airline.entity.User;
import com.airline.service.BookingService;
import com.airline.service.FlightService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final FlightService flightService;

    public BookingController(
            BookingService bookingService,
            FlightService flightService) {

        this.bookingService = bookingService;
        this.flightService = flightService;
    }

    @GetMapping("/booking/{flightId}")
    public String bookingPage(
            @PathVariable Long flightId,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        try {
            Flight flight = flightService.getFlightById(flightId);

            if (flight.getAvailableSeats() <= 0) {
                model.addAttribute(
                    "error", "No seats available for this flight."
                );
                return "flight-results";
            }

            model.addAttribute("flight", flight);

            return "booking";

        } catch (RuntimeException e) {
            return "redirect:/search-flights";
        }
    }

    @PostMapping("/booking/confirm")
    public String confirmBooking(
            @RequestParam Long flightId,
            @RequestParam String passengerName,
            @RequestParam int passengerAge,
            @RequestParam String passengerGender,
            @RequestParam int numberOfSeats,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        try {
            Booking booking = bookingService.bookFlight(
                user.getId(),
                flightId,
                passengerName,
                passengerAge,
                passengerGender,
                numberOfSeats
            );

            model.addAttribute("booking", booking);

            return "booking-success";

        } catch (RuntimeException e) {

            try {
                model.addAttribute(
                    "flight",
                    flightService.getFlightById(flightId)
                );
            } catch (RuntimeException ignored) {
                return "redirect:/search-flights";
            }

            model.addAttribute("error", e.getMessage());

            return "booking";
        }
    }

    @GetMapping("/my-bookings")
    public String myBookings(
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute(
            "bookings",
            bookingService.getUserBookings(user.getId())
        );

        return "my-bookings";
    }

    @PostMapping("/booking/cancel/{bookingId}")
    public String cancelBooking(
            @PathVariable Long bookingId,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/login";
        }

        try {
            bookingService.cancelBooking(
                bookingId,
                user.getId()
            );

            return "redirect:/my-bookings";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            model.addAttribute(
                "bookings",
                bookingService.getUserBookings(user.getId())
            );

            return "my-bookings";
        }
    }
}
